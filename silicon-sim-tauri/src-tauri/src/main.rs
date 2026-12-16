#![cfg_attr(not(debug_assertions), windows_subsystem = "windows")]
use std::{fs, path::PathBuf};
use tauri::{AppHandle, Manager};

fn data_file(app: &AppHandle) -> Result<PathBuf, String> {
    let dir = app.path().document_dir().or_else(|_| app.path().app_data_dir()).map_err(|e| e.to_string())?;
    fs::create_dir_all(&dir).map_err(|e| e.to_string())?;
    Ok(dir.join("silicon-sim.json"))
}

#[tauri::command]
fn load(app: AppHandle) -> Option<String> {
    fs::read_to_string(data_file(&app).ok()?).ok()
}

#[tauri::command]
fn save(app: AppHandle, text: String) -> Result<(), String> {
    let file = data_file(&app)?;
    let tmp = file.with_extension("tmp");
    fs::write(&tmp, text).map_err(|e| e.to_string())?;
    fs::rename(&tmp, &file).map_err(|e| e.to_string())
}

#[tauri::command]
fn export_file(app: AppHandle, name: String, data: String) -> Result<String, String> {
    let dir = app.path().download_dir().map_err(|e| e.to_string())?;
    let stem = name.trim_end_matches(".json").replace(['/', '\\'], "_");
    let mut file = dir.join(format!("{stem}.json"));
    let mut n = 2;
    while file.exists() {
        file = dir.join(format!("{stem} ({n}).json"));
        n += 1;
    }
    fs::write(&file, data).map_err(|e| e.to_string())?;
    Ok(file.display().to_string())
}

fn main() {
    tauri::Builder::default()
        .plugin(tauri_plugin_opener::init())
        .invoke_handler(tauri::generate_handler![load, save, export_file])
        .run(tauri::generate_context!())
        .expect("failed to start");
}
