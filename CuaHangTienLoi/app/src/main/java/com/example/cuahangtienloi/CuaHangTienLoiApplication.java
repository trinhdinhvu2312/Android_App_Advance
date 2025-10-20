package com.example.cuahangtienloi;

import android.app.Application;
import android.os.StrictMode;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.multidex.MultiDexApplication;

/**
 * Custom Application class for performance optimizations and initialization
 */
public class CuaHangTienLoiApplication extends MultiDexApplication implements LifecycleObserver {
    
    private static CuaHangTienLoiApplication instance;
    
    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        
        // Enable StrictMode for performance monitoring in debug builds
        if (BuildConfig.DEBUG) {
            enableStrictMode();
        }
        
        // Register for app lifecycle events
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        
        // Initialize performance-critical components
        initializeComponents();
    }
    
    public static CuaHangTienLoiApplication getInstance() {
        return instance;
    }
    
    /**
     * Enable StrictMode for detecting performance issues in debug builds
     */
    private void enableStrictMode() {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder()
                .detectDiskReads()
                .detectDiskWrites()
                .detectNetwork()
                .detectCustomSlowCalls()
                .penaltyLog()
                .build());
                
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder()
                .detectLeakedSqlLiteObjects()
                .detectLeakedClosableObjects()
                .detectLeakedRegistrationObjects()
                .detectActivityLeaks()
                .detectServiceLeaks()
                .penaltyLog()
                .build());
    }
    
    /**
     * Initialize components that should be loaded at app startup
     */
    private void initializeComponents() {
        // Pre-load critical resources
        // Initialize image loading library
        // Setup crash reporting
        // Initialize analytics (if needed)
    }
    
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppForegrounded() {
        // App moved to foreground
        // Resume heavy operations if needed
    }
    
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackgrounded() {
        // App moved to background
        // Pause heavy operations to save battery
        // Clear unnecessary caches
        System.gc(); // Suggest garbage collection
    }
    
    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        
        // Handle memory pressure
        switch (level) {
            case TRIM_MEMORY_UI_HIDDEN:
                // App UI is hidden, free UI-related resources
                break;
            case TRIM_MEMORY_RUNNING_MODERATE:
            case TRIM_MEMORY_RUNNING_LOW:
            case TRIM_MEMORY_RUNNING_CRITICAL:
                // App is running but system is low on memory
                // Free non-critical caches
                clearNonCriticalCaches();
                break;
            case TRIM_MEMORY_BACKGROUND:
            case TRIM_MEMORY_MODERATE:
            case TRIM_MEMORY_COMPLETE:
                // App is in background and system needs memory
                // Free all possible caches
                clearAllCaches();
                break;
        }
    }
    
    private void clearNonCriticalCaches() {
        // Clear image caches, temporary data, etc.
        // Glide.get(this).clearMemory(); // If using Glide
    }
    
    private void clearAllCaches() {
        clearNonCriticalCaches();
        // Clear all possible caches and free memory
        System.gc();
    }
}