# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Claude Fixed is a JetBrains IntelliJ Platform plugin that wraps the official Claude Code plugin to solve the "Use Option as Meta key" terminal issue on macOS. It provides a direct communication interface with Claude that bypasses the terminal entirely, making it especially valuable for users with German keyboards and other international layouts where the @ symbol is broken by the Meta key setting.

## Build and Development Commands

### Building the Plugin
```bash
# Clean and build the plugin
./gradlew clean buildPlugin

# Or use the convenience script (macOS/Linux)
./build.sh
```

### Testing and Development
```bash
# Run the plugin in a sandbox environment
./gradlew runIde

# Verify plugin structure
./gradlew verifyPlugin

# Build and prepare for distribution
./gradlew buildPlugin
```

### Installation
After building, the plugin ZIP will be located at:
`build/distributions/claude-fixed-plugin-1.0.0.zip`

Install via: PHPStorm → Settings → Plugins → ⚙️ → Install Plugin from Disk

## Code Architecture

### Core Components

**Plugin Entry Point:**
- `plugin.xml`: Declares dependencies on Claude Code plugin (`com.anthropic.code.plugin`), defines actions and tool window
- Main keyboard shortcuts: `Ctrl+Q` (quick send) and `Ctrl+Shift+Q` (open chat window)

**Service Layer:**
- `ClaudeFixedService`: Project-level service that handles Claude communication by intercepting before terminal
- Located at: `src/main/kotlin/com/robin/claudefixed/services/ClaudeFixedService.kt:16`
- Key method: `sendToClaude()` at `ClaudeFixedService.kt:22`

**Actions:**
- `SendToClaudeFixedAction`: Handles Ctrl+Q shortcut, sends selected text or opens input dialog
- `OpenChatAction`: Handles Ctrl+Shift+Q shortcut, opens/focuses the chat tool window

**UI Components:**
- `ClaudeFixedToolWindow`: Main chat interface with text area and input field
- `ClaudeFixedToolWindowFactory`: Creates the tool window instance

### Plugin Dependencies

This plugin requires:
- Claude Code plugin (`com.anthropic.code.plugin`) - currently referenced but not enforced in build
- IntelliJ Platform 2025.1+ (PHPStorm specifically)
- Java 17+

### Integration Strategy

The plugin uses a two-tier approach for Claude integration:
1. **Direct API access** (planned): Direct calls to Claude Code's service layer
2. **Action-based fallback** (current): Triggers Claude Code actions programmatically

Current implementation attempts to locate Claude Code's send action at:
`com.anthropic.code.plugin.actions.SendToClaudeAction`

### Build Configuration

**Gradle Setup:**
- Uses IntelliJ Platform Gradle Plugin 2.7.0
- Kotlin 2.0.21
- Target: PHPStorm 2025.1 (platformType = PS)
- Java 17 source/target compatibility
- Plugin signing and publishing configured via environment variables

**Key Files:**
- `build.gradle.kts`: Main build configuration
- `gradle.properties`: Plugin metadata and platform settings
- `build.sh`: Convenience build script with Java path detection for macOS

### Development Notes

- Plugin is designed as a defensive wrapper - it doesn't modify Claude Code's functionality
- Focus on keyboard layout compatibility, especially German keyboards
- All UI components avoid terminal dependency to prevent Meta key conflicts
- Service layer includes fallback error handling for missing Claude Code plugin