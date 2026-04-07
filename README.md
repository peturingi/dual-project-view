# Project Explorer

A JetBrains IDE plugin that adds a second, independent Project tool window.

![Project Explorer](ProjectExplorer.png)

## Why

JetBrains IDEs only allow a single Project view. This plugin adds a "Project Explorer" tool window that mirrors the built-in Project view, letting you browse two different parts of your project tree simultaneously.

## Features

- Full project tree with the same icons, expand/collapse behavior, and file nesting as the stock Project view
- Double-click or Enter to open files in the editor
- Drag-and-drop support
- Shares view settings (compact directories, flatten packages, etc.) with the built-in Project view

## Compatibility

Works with all JetBrains IDEs based on IntelliJ Platform 2026.1+ (IntelliJ IDEA, PyCharm, CLion, GoLand, etc.).

## Build

```bash
./gradlew buildPlugin
```

The plugin zip is written to `build/distributions/`.

## Install

Settings > Plugins > gear icon > Install Plugin from Disk... > select the zip from `build/distributions/`.
