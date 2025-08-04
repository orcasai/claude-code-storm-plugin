# Claude Fixed Plugin

A wrapper plugin for Claude Code that fixes the annoying "Use Option as Meta key" terminal issue on macOS.

## The Problem
The Claude Code plugin automatically enables "Use Option as Meta key" in PHPStorm's terminal, which:
- Breaks the @ symbol on German keyboards (and other non-US layouts)
- Interferes with normal Option key usage
- Makes terminal unusable for many international users

## The Solution
Claude Fixed bypasses the terminal entirely and provides:
- ✅ Direct Claude communication without terminal interference
- ✅ Perfect German keyboard support (@ symbol works!)
- ✅ Custom Ctrl+Q shortcut for quick access
- ✅ Clean chat interface
- ✅ No more Meta key problems!

## Features
- **Ctrl+Q**: Send selected text or open input dialog
- **Ctrl+Shift+Q**: Open dedicated Claude chat window
- **Terminal-free**: No interference with PHPStorm's terminal settings
- **International keyboards**: Full support for all keyboard layouts
- **Same Claude functionality**: Uses Claude Code's backend directly

## Installation

### Method 1: Build from Source
1. Clone/download this plugin code
2. Open in IntelliJ IDEA
3. Run `./gradlew buildPlugin`
4. Install the generated ZIP from `build/distributions/`

### Method 2: Manual Installation
1. In PHPStorm: Settings → Plugins → ⚙️ → Install Plugin from Disk
2. Select the plugin ZIP file
3. Restart PHPStorm
4. Enjoy @ symbol freedom! 🎉

## Usage

### Quick Send (Ctrl+Q)
- **With selected text**: Instantly sends to Claude
- **Without selection**: Opens input dialog for custom message

### Chat Window (Ctrl+Shift+Q)  
- Opens dedicated Claude Fixed tool window
- Type messages directly (@ symbol works perfectly!)
- See conversation history
- No terminal interference

## Requirements
- PHPStorm 2025.2+
- Claude Code plugin installed and enabled
- Java 17+

## Troubleshooting

### "Claude Code plugin not found"
1. Make sure Claude Code plugin is installed and enabled
2. Restart PHPStorm after installing Claude Fixed
3. Check that both plugins show as enabled in Settings → Plugins

### Plugin doesn't build
1. Make sure you have Java 17+ installed
2. Run `./gradlew clean` then `./gradlew buildPlugin`
3. Check that all dependencies are downloaded

## Technical Details
This plugin:
- Declares Claude Code as a dependency
- Intercepts Claude communication before it reaches the terminal
- Provides alternative UI for Claude interaction
- Maintains full compatibility with Claude Code features

## Contributing
Feel free to improve this plugin! The main areas for enhancement:
1. Better Claude Code API integration
2. Enhanced chat UI
3. Additional keyboard shortcuts
4. Response formatting

## License
MIT License - Use freely!

---

**Finally fixed the @ symbol problem!** 🎉🇩🇪