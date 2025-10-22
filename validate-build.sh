#!/bin/bash

echo "🔍 MikasaTweak Build Validation Report"
echo "======================================="

# Check package structure
echo "📦 Package Structure Validation:"
KOTLIN_FILES=$(find app/src/main/java -name "*.kt" | wc -l)
echo "  ✅ Total Kotlin files: $KOTLIN_FILES"

CORRECT_PACKAGE=$(find app/src/main/java -name "*.kt" -exec grep -l "package com.anothernop.mikasatweak" {} \; | wc -l)
echo "  ✅ Files with correct package: $CORRECT_PACKAGE"

OLD_PACKAGE=$(find app/src/main/java -name "*.kt" -exec grep -l "com.anothernop.androidtweaks" {} \; | wc -l)
if [ $OLD_PACKAGE -eq 0 ]; then
    echo "  ✅ No old package references found"
else
    echo "  ❌ Found $OLD_PACKAGE old package references"
fi

# Check build configuration
echo ""
echo "🔧 Build Configuration Validation:"
if grep -q "namespace 'com.anothernop.mikasatweak'" app/build.gradle; then
    echo "  ✅ Build.gradle namespace correct"
else
    echo "  ❌ Build.gradle namespace incorrect"
fi

if grep -q "applicationId \"com.anothernop.mikasatweak\"" app/build.gradle; then
    echo "  ✅ Build.gradle applicationId correct"
else
    echo "  ❌ Build.gradle applicationId incorrect"
fi

# Check manifest
echo ""
echo "📱 AndroidManifest Validation:"
if grep -q "Theme.MikasaTweak" app/src/main/AndroidManifest.xml; then
    echo "  ✅ Theme correctly updated"
else
    echo "  ❌ Theme not updated"
fi

if grep -q "\.TweaksApplication" app/src/main/AndroidManifest.xml; then
    echo "  ✅ Manifest references correct application class"
else
    echo "  ❌ Manifest has incorrect application class"
fi

# Check resources
echo ""
echo "🎨 Resources Validation:"
if grep -q "MikasaTweak" app/src/main/res/values/strings.xml; then
    echo "  ✅ App name updated in strings"
else
    echo "  ❌ App name not updated in strings"
fi

if [ -f "app/src/main/res/mipmap/ic_launcher.png" ]; then
    echo "  ✅ App icon exists"
else
    echo "  ❌ App icon missing"
fi

# Check dependencies
echo ""
echo "📚 Dependencies Validation:"
IMPLEMENTATION_COUNT=$(grep -c "implementation" app/build.gradle)
echo "  ✅ Total dependencies: $IMPLEMENTATION_COUNT"

if grep -q "libsu" app/build.gradle; then
    echo "  ✅ Root access library included"
else
    echo "  ❌ Root access library missing"
fi

if grep -q "compose" app/build.gradle; then
    echo "  ✅ Compose dependencies included"
else
    echo "  ❌ Compose dependencies missing"
fi

# Check gradle wrapper
echo ""
echo "🔨 Gradle Wrapper Validation:"
if [ -f "gradle/wrapper/gradle-wrapper.jar" ]; then
    echo "  ✅ Gradle wrapper jar exists"
    JAR_SIZE=$(stat -c%s gradle/wrapper/gradle-wrapper.jar 2>/dev/null || stat -f%z gradle/wrapper/gradle-wrapper.jar 2>/dev/null)
    if [ "$JAR_SIZE" -gt 50000 ]; then
        echo "  ✅ Gradle wrapper jar size: $JAR_SIZE bytes"
    else
        echo "  ❌ Gradle wrapper jar too small: $JAR_SIZE bytes"
    fi
else
    echo "  ❌ Gradle wrapper jar missing"
fi

if [ -f "gradle/wrapper/gradle-wrapper.properties" ]; then
    echo "  ✅ Gradle wrapper properties exists"
else
    echo "  ❌ Gradle wrapper properties missing"
fi

# Check GitHub Actions
echo ""
echo "🚀 GitHub Actions Validation:"
if [ -f ".github/workflows/android-build.yml" ]; then
    echo "  ✅ Android build workflow exists"
    if grep -q "MikasaTweak" .github/workflows/android-build.yml; then
        echo "  ✅ Workflow updated with new app name"
    else
        echo "  ❌ Workflow not updated with new app name"
    fi
else
    echo "  ❌ Android build workflow missing"
fi

# Summary
echo ""
echo "📊 Summary:"
TOTAL_CHECKS=9
PASSED_CHECKS=0

[ $CORRECT_PACKAGE -eq $KOTLIN_FILES ] && ((PASSED_CHECKS++))
[ $OLD_PACKAGE -eq 0 ] && ((PASSED_CHECKS++))
grep -q "namespace 'com.anothernop.mikasatweak'" app/build.gradle && ((PASSED_CHECKS++))
grep -q "Theme.MikasaTweak" app/src/main/AndroidManifest.xml && ((PASSED_CHECKS++))
grep -q "MikasaTweak" app/src/main/res/values/strings.xml && ((PASSED_CHECKS++))
[ -f "app/src/main/res/mipmap/ic_launcher.png" ] && ((PASSED_CHECKS++))
grep -q "libsu" app/build.gradle && ((PASSED_CHECKS++))
[ -f "gradle/wrapper/gradle-wrapper.jar" ] && ((PASSED_CHECKS++))
[ -f ".github/workflows/android-build.yml" ] && ((PASSED_CHECKS++))

echo "  ✅ Passed: $PASSED_CHECKS/$TOTAL_CHECKS checks"

if [ $PASSED_CHECKS -eq $TOTAL_CHECKS ]; then
    echo "🎉 Project is ready for build!"
    echo "💡 To build the project, run: ./gradlew assembleDebug"
    echo "🐛 To run tests, run: ./gradlew testDebugUnitTest"
else
    echo "⚠️  Some issues need to be resolved before building"
fi

echo ""
echo "📝 Note: Java is required to run Gradle commands"
echo "   Install OpenJDK 17 or higher to proceed with actual build"