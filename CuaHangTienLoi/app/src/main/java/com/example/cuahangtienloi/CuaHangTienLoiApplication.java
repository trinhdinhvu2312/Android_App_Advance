package com.example.cuahangtienloi;

import android.app.Application;
import androidx.startup.AppInitializer;
import androidx.work.Configuration;
import androidx.work.WorkManager;

/**
 * Application class optimized for performance:
 * - Lazy initialization of components
 * - Proper WorkManager configuration
 * - Memory optimization
 */
public class CuaHangTienLoiApplication extends Application implements Configuration.Provider {
    
    private static CuaHangTienLoiApplication instance;
    
    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        
        // Initialize components lazily
        initializeComponents();
    }
    
    private void initializeComponents() {
        // Initialize WorkManager with custom configuration
        WorkManager.initialize(this, getWorkManagerConfiguration());
        
        // Initialize other components as needed
        // Use AppInitializer for startup components
        AppInitializer.getInstance(this).initializeComponent(StartupInitializer.class);
    }
    
    @Override
    public Configuration getWorkManagerConfiguration() {
        return new Configuration.Builder()
                .setMinimumLoggingLevel(android.util.Log.INFO)
                .build();
    }
    
    public static CuaHangTienLoiApplication getInstance() {
        return instance;
    }
    
    @Override
    public void onLowMemory() {
        super.onLowMemory();
        // Handle low memory situations
        // Clear caches, release resources, etc.
    }
    
    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        // Handle memory trimming based on level
        switch (level) {
            case TRIM_MEMORY_RUNNING_MODERATE:
            case TRIM_MEMORY_RUNNING_LOW:
            case TRIM_MEMORY_RUNNING_CRITICAL:
                // Release non-essential resources
                break;
            case TRIM_MEMORY_UI_HIDDEN:
                // Release UI resources
                break;
        }
    }
}