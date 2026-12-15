# Silicon Simulator 3D
 
A 3D sandbox for learning chip layout at the transistor level. Version 1.0.1, by **ZenPy101**.
 
Many simulators either ask you to configure voltage, current and power, or ignore power lines entirely. This one sits in between: you must wire VDD and GND, but transistors act as simple switches, so there are no resistors or power supplies to tune.
 
New to transistors? Watch [this explanation video](https://www.youtube.com/watch?v=_Pqfjer8-O4).

## Features
 
- Drag placed cells to move them, undo and redo, and keyboard shortcuts (listed in the tutorial)
- 3D layout with silicon, gate and up to 8 metal layers, on an unbounded grid
- Instant, Propagation and Clocked simulation modes
- Reusable cells with a cell library and version history
- Separate projects, with autosave, duplicate, export and import
- Built-in tutorial, and a Lite graphics option for slow devices

## How to use it

### Build

Pick a layer, then a tool. Only the active layer is edited.

| Layer | What goes there |
|---|---|
| Silicon | N and P strips |
| Gate | Gates, drawn across silicon to make transistors |
| Metal 1 and up | Wires, VDD, GND, Input, Output, Clock |

- An **N transistor** turns on with 1. A **P transistor** turns on with 0.
- Neighbors on the same layer connect (N and P silicon do not).
- To connect layers, place a wire on metal, then add **Via down**.
- Use **Toggle input** to switch an input between 0 and 1.

**First exercise:** build an inverter. Put a P transistor between VDD and the output, an N transistor between the output and GND, and drive both gates from one input.

### Move around

With **Select / rotate**, drag to turn and tilt, and tap a part to trace its wire. Pinch or scroll to zoom. Pan with two fingers, Shift-drag or middle-drag. **Find circuit** recenters the view.

### Read the signals

- **Yellow dot:** 1
- **Dark dot:** 0
- **No filled dot:** floating (not driven)
- **Red:** short circuit
- **Purple:** unstable, usually a feedback loop

### Simulation modes

| Mode | Behavior |
|---|---|
| Instant (default) | Shows the final result at once |
| Propagation | Each transistor stage takes 0.2 s; wires have no delay |
| Clocked | Propagation delays, plus Clock parts running at 0.1 to 5 Hz |

### Cells

1. Tap **New cell** (or use what is on the sheet), build the circuit, and include its pins.
2. Type a name and tap **Save cell**.
3. Place it from the **Cell library**.
 
A placed cell shows its insides. Its pins become terminals: **orange** for VDD, **black** for GND, **gold** for the rest. Its transistors stay off until its VDD and GND are connected.
 
Saving a changed cell creates a new version. Placed copies update automatically if the new version fits; otherwise they are marked **outdated**. Make room, then tap the copy with Select to update it. You can restore earlier versions still in the history.

## Your data

Projects are stored on your device, not inside the program. Cells belong to one project.

- Use **Export file** to back up a project or move it to another device.
- In a browser or PWA, clearing site data erases your projects.
- The Windows and Linux apps also save to `silicon-sim.json` in your Documents folder.

## Installing

### Web app (PWA)

Go to [the GitHub page](https://zenhub101.github.io/silicon-simulator-3d/), open the browser menu (top-right or bottom-right, looks like three dots), then choose **Install app** or **Add to Home Screen**. Don't choose **Add Shortcut** or **Add to Home Screen**, because that only gives a browser shortcut, not the app.

### Windows and Linux

These are built from the Tauri project. Install Node.js, Rust and the [Tauri prerequisites](https://tauri.app/start/prerequisites/), then run this in the project folder:

```sh
npm install
npm run tauri build
```

The results are in `src-tauri/target/release/`. Build Windows on Windows and Linux on Linux, or use the included GitHub Actions workflow.

## Limitations

This is a teaching model, not an electrical simulator. It does not model voltage levels, current, power, transistor sizing or wire delay. Do not use it to verify real chip designs.
