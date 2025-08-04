#!/bin/bash

# Claude Fixed Plugin Build Script
# Builds the plugin and prepares it for installation

echo "🚀 Building Claude Fixed Plugin..."
echo "=================================="

# Set Java Path for macOS (Homebrew)
if [[ -d "/opt/homebrew/opt/openjdk@17/bin" ]]; then
    export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
    echo "✅ Found Java 17 (Homebrew ARM64)"
elif [[ -d "/usr/local/opt/openjdk@17/bin" ]]; then
    export PATH="/usr/local/opt/openjdk@17/bin:$PATH"
    echo "✅ Found Java 17 (Homebrew Intel)"
elif [[ -d "/opt/homebrew/opt/openjdk/bin" ]]; then
    export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
    echo "✅ Found Java (Homebrew default)"
fi

# Check Java availability
if ! command -v java &> /dev/null; then
    echo "❌ Java not found!"
    echo "Please install Java 17 or higher:"
    echo "  brew install openjdk@17"
    exit 1
fi

echo "🔍 Java version:"
java -version
echo ""

# Change to plugin directory
cd "$(dirname "$0")" || exit 1

# Check if gradlew exists and gradle wrapper jar
if [ ! -f "./gradlew" ] || [ ! -f "./gradle/wrapper/gradle-wrapper.jar" ]; then
    echo "❌ Gradle wrapper not found or incomplete!"
    echo "Creating gradle wrapper..."
    gradle wrapper --project-dir .
fi

# Make gradlew executable
chmod +x ./gradlew

# Clean previous builds
echo "🧹 Cleaning previous builds..."
./gradlew clean

# Build the plugin
echo "🔨 Building plugin..."
./gradlew buildPlugin

# Check if build was successful
if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Build successful!"
    echo "📦 Plugin ZIP location:"
    echo "   $(pwd)/build/distributions/claude-fixed-plugin-1.0.0.zip"
    echo ""
    echo "📥 Installation steps:"
    echo "1. Open PHPStorm"
    echo "2. Settings → Plugins → ⚙️ → Install Plugin from Disk"
    echo "3. Select: build/distributions/claude-fixed-plugin-1.0.0.zip"
    echo "4. Restart PHPStorm"
    echo "5. Use Ctrl+Q to send to Claude (@ symbol works! 🎉)"
    echo ""
    echo "🎯 Available shortcuts after installation:"
    echo "   Ctrl+Q      - Send to Claude (quick)"
    echo "   Ctrl+Shift+Q - Open Claude Fixed chat window"
else
    echo ""
    echo "❌ Build failed!"
    echo "Check the error messages above."
    echo ""
    echo "💡 Possible solutions:"
    echo "1. Make sure Java 17+ is installed: java -version"
    echo "2. Install Gradle if needed: brew install gradle"
    echo "3. Check network connection for dependency downloads"
    exit 1
fi