package com.zenpy101.siliconsimulator3d;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;

import com.getcapacitor.BridgeActivity;
import com.getcapacitor.JSObject;
import com.getcapacitor.PermissionState;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(DownloadExportPlugin.class);
        super.onCreate(savedInstanceState);
    }

    @CapacitorPlugin(
        name = "DownloadExport",
        permissions = {
            @Permission(
                alias = "storage",
                strings = { Manifest.permission.WRITE_EXTERNAL_STORAGE }
            )
        }
    )
    public static class DownloadExportPlugin extends Plugin {
        private static final ExecutorService IO_EXECUTOR = Executors.newSingleThreadExecutor();

        public DownloadExportPlugin() {}

        @PluginMethod
        public void exportFile(PluginCall call) {
            String filename = call.getString("filename");
            String data = call.getString("data");
            if (filename == null || data == null) {
                call.reject("Missing filename or data");
                return;
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q
                    || getPermissionState("storage") == PermissionState.GRANTED) {
                saveInBackground(call, filename, data);
            } else {
                requestPermissionForAlias("storage", call, "storagePermissionCallback");
            }
        }

        @PermissionCallback
        private void storagePermissionCallback(PluginCall call) {
            if (getPermissionState("storage") == PermissionState.GRANTED) {
                String filename = call.getString("filename");
                String data = call.getString("data");
                if (filename != null && data != null) {
                    saveInBackground(call, filename, data);
                } else {
                    call.reject("Missing filename or data");
                }
            } else {
                call.reject("Storage permission denied");
            }
        }

        private void saveInBackground(PluginCall call, String filename, String data) {
            Context context = getContext().getApplicationContext();
            IO_EXECUTOR.execute(() -> {
                try {
                    String savedPath = writeToDownloads(context, filename, data);
                    call.resolve(new JSObject().put("path", savedPath));
                } catch (Exception e) {
                    call.reject("Failed to save export: " + e.getMessage(), e);
                }
            });
        }

        private static String sanitizeStem(String filename) {
            String base = filename.replace('\\', '/');
            int slash = base.lastIndexOf('/');
            if (slash >= 0) base = base.substring(slash + 1);
            if (base.endsWith(".json")) base = base.substring(0, base.length() - 5);
            base = base.replaceAll("[^\\w-]+", "_").replaceAll("^_+|_+$", "");
            return base.isEmpty() ? "project" : base;
        }

        @SuppressWarnings("deprecation")
        private static String writeToDownloads(Context context, String filename, String data) throws IOException {
            String stem = sanitizeStem(filename);
            String safeName = stem + ".json";
            byte[] bytes = data.getBytes(StandardCharsets.UTF_8);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                String mime = MimeTypeMap.getSingleton().getMimeTypeFromExtension("json");
                if (mime == null || mime.isEmpty()) mime = "application/json";

                ContentResolver resolver = context.getContentResolver();
                ContentValues values = new ContentValues();
                values.put(MediaStore.Downloads.DISPLAY_NAME, safeName);
                values.put(MediaStore.Downloads.MIME_TYPE, mime);
                values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                values.put(MediaStore.Downloads.IS_PENDING, 1);

                Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
                if (uri == null) {
                    throw new IOException("Could not create file in Downloads");
                }
                try (OutputStream out = resolver.openOutputStream(uri)) {
                    if (out == null) {
                        throw new IOException("Could not open output stream");
                    }
                    out.write(bytes);
                    out.flush();
                } catch (Exception e) {
                    resolver.delete(uri, null, null);
                    if (e instanceof IOException) throw (IOException) e;
                    throw new IOException(e);
                }

                ContentValues done = new ContentValues();
                done.put(MediaStore.Downloads.IS_PENDING, 0);
                resolver.update(uri, done, null, null);

                String actualName = safeName;
                try (Cursor cursor = resolver.query(
                        uri,
                        new String[] { MediaStore.Downloads.DISPLAY_NAME },
                        null, null, null)) {
                    if (cursor != null && cursor.moveToFirst()) {
                        String queried = cursor.getString(0);
                        if (queried != null && !queried.isEmpty()) actualName = queried;
                    }
                }
                return "Downloads/" + actualName;
            }

            File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!dir.exists() && !dir.mkdirs()) {
                throw new IOException("Could not access Downloads folder");
            }
            File outFile = new File(dir, safeName);
            int n = 2;
            while (outFile.exists()) {
                outFile = new File(dir, stem + " (" + n + ").json");
                n++;
            }
            try (FileOutputStream fos = new FileOutputStream(outFile)) {
                fos.write(bytes);
                fos.flush();
            }
            MediaScannerConnection.scanFile(
                    context,
                    new String[] { outFile.getAbsolutePath() },
                    new String[] { "application/json" },
                    null
            );
            return "Downloads/" + outFile.getName();
        }
    }
}
