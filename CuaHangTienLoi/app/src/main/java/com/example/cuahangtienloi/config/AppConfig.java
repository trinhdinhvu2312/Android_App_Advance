package com.example.cuahangtienloi.config;

/**
 * Application configuration constants for performance optimization
 */
public class AppConfig {
    
    // Network configuration
    public static final int NETWORK_TIMEOUT_SECONDS = 30;
    public static final int NETWORK_READ_TIMEOUT_SECONDS = 30;
    public static final int NETWORK_WRITE_TIMEOUT_SECONDS = 30;
    public static final int MAX_NETWORK_RETRIES = 3;
    
    // Image loading configuration
    public static final int IMAGE_CACHE_SIZE_MB = 50;
    public static final int IMAGE_MEMORY_CACHE_SIZE_MB = 20;
    public static final int IMAGE_DISK_CACHE_SIZE_MB = 100;
    
    // Database configuration
    public static final int DATABASE_VERSION = 1;
    public static final String DATABASE_NAME = "cuahang_database";
    
    // RecyclerView configuration
    public static final int RECYCLER_VIEW_CACHE_SIZE = 20;
    public static final int RECYCLER_VIEW_PREFETCH_COUNT = 4;
    
    // Performance thresholds
    public static final long SLOW_QUERY_THRESHOLD_MS = 100;
    public static final long SLOW_RENDER_THRESHOLD_MS = 16; // 60 FPS
    public static final int LOW_MEMORY_THRESHOLD_MB = 50;
    
    // Feature flags for performance testing
    public static final boolean ENABLE_PERFORMANCE_LOGGING = BuildConfig.DEBUG;
    public static final boolean ENABLE_MEMORY_MONITORING = BuildConfig.DEBUG;
    public static final boolean ENABLE_NETWORK_LOGGING = BuildConfig.DEBUG;
    
    // UI Configuration
    public static final int ANIMATION_DURATION_MS = 200;
    public static final int SPLASH_SCREEN_DURATION_MS = 1000;
    
    private AppConfig() {
        // Prevent instantiation
    }
}