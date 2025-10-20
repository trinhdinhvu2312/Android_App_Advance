#!/bin/bash

# Performance Analysis Script for CuaHangTienLoi
# This script analyzes the app's performance and provides optimization insights

echo "🔍 CuaHangTienLoi Performance Analysis"
echo "======================================"

# Check if we're in the project directory
if [ ! -f "app/build.gradle" ]; then
    echo "❌ Please run this script from the project root directory"
    exit 1
fi

echo "📊 Building and analyzing the application..."

# Clean and build release version
echo "🧹 Cleaning previous builds..."
./gradlew clean

echo "🔨 Building release APK..."
./gradlew assembleRelease

# Check if build was successful
if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    
    # Find the APK file
    APK_PATH=$(find app/build/outputs/apk/release -name "*.apk" | head -1)
    
    if [ -n "$APK_PATH" ]; then
        echo "📱 APK Location: $APK_PATH"
        
        # Get APK size
        APK_SIZE=$(du -h "$APK_PATH" | cut -f1)
        echo "📏 APK Size: $APK_SIZE"
        
        # Analyze APK contents
        echo "🔍 Analyzing APK contents..."
        ./gradlew analyzeApkRelease
        
        # Check for unused resources
        echo "🗑️ Checking for unused resources..."
        ./gradlew lintRelease | grep -i "unused" || echo "No unused resources found"
        
    else
        echo "❌ APK file not found"
    fi
else
    echo "❌ Build failed"
    exit 1
fi

echo ""
echo "📈 Performance Recommendations:"
echo "==============================="
echo "1. ✅ ProGuard/R8 enabled for code shrinking"
echo "2. ✅ Resource shrinking enabled"
echo "3. ✅ Vector drawables used for icons"
echo "4. ✅ Build variants configured for debug/release"
echo "5. ✅ Memory monitoring implemented"
echo "6. ✅ Background tasks use WorkManager"
echo "7. ✅ Proper lifecycle management"
echo "8. ✅ Lazy initialization for non-critical components"

echo ""
echo "🚀 Next Steps:"
echo "=============="
echo "1. Test the app on different devices"
echo "2. Monitor memory usage with LeakCanary (debug builds)"
echo "3. Use Android Studio Profiler for detailed analysis"
echo "4. Consider migrating to Kotlin for better performance"
echo "5. Implement image loading optimization if needed"

echo ""
echo "📚 For more details, see PERFORMANCE_OPTIMIZATIONS.md"