# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# ================================================================================================
# OPTIMIZATION SETTINGS
# ================================================================================================

# Enable aggressive optimization
-optimizationpasses 5
-optimizations !code/simplification/arithmetic,!code/simplification/cast,!field/*,!class/merging/*

# Allow R8 to optimize method parameters
-allowaccessmodification

# Repackage classes into a single package for better optimization
-repackageclasses ''

# Remove logging in release builds for better performance
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int i(...);
    public static int w(...);
    public static int d(...);
    public static int e(...);
}

# ================================================================================================
# KEEP RULES FOR ANDROID COMPONENTS
# ================================================================================================

# Keep Android framework classes
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver
-keep public class * extends android.content.ContentProvider
-keep public class * extends android.view.View

# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep view constructors (used by XML inflation)
-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
}

-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet, int);
}

# Keep methods in Activity that could be used in XML onClick
-keepclassmembers class * extends android.app.Activity {
    public void *(android.view.View);
}

# Keep Parcelable implementations
-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Keep Serializable implementations
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# ================================================================================================
# KOTLIN SPECIFIC (if used)
# ================================================================================================

# Keep Kotlin metadata for reflection
-keep class kotlin.Metadata { *; }

# Keep Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# ================================================================================================
# DEBUGGING SUPPORT
# ================================================================================================

# Preserve line number information for debugging stack traces
-keepattributes SourceFile,LineNumberTable

# Keep custom exceptions for better crash reports
-keep public class * extends java.lang.Exception

# Rename source file for obfuscation
-renamesourcefileattribute SourceFile

# ================================================================================================
# ANNOTATIONS
# ================================================================================================

# Keep annotations
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# ================================================================================================
# ANDROIDX AND SUPPORT LIBRARY
# ================================================================================================

# AndroidX specific rules
-keep class androidx.** { *; }
-keep interface androidx.** { *; }
-dontwarn androidx.**

# Material Design components
-keep class com.google.android.material.** { *; }
-dontwarn com.google.android.material.**

# ================================================================================================
# OPTIMIZATION FLAGS
# ================================================================================================

# Don't warn about missing classes from other libraries
-dontwarn javax.annotation.**
-dontwarn javax.inject.**
-dontwarn sun.misc.**

# Optimize resources
-keepclassmembers class **.R$* {
    public static <fields>;
}

# Remove unused resources at runtime
-assumenosideeffects class android.content.res.Resources {
    public int getIdentifier(...);
}

# ================================================================================================
# WEBVIEW SUPPORT (uncomment if using WebView)
# ================================================================================================

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# ================================================================================================
# PERFORMANCE OPTIMIZATIONS
# ================================================================================================

# Optimize string concatenation
-optimizations code/removal/simple,code/removal/advanced

# Merge classes and interfaces aggressively
-mergeinterfacesaggressively

# Overload obfuscation for smaller file sizes
-overloadaggressively

# Allow attributes removal that are not needed at runtime
-allowaccessmodification