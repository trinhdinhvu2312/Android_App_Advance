package com.example.cuahangtienloi;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * PerformanceMonitor for tracking app performance:
 * - Memory usage monitoring
 * - Performance metrics collection
 * - Only active in debug builds
 */
public class PerformanceMonitor {
    
    private static final String TAG = "PerformanceMonitor";
    private static final boolean DEBUG = BuildConfig.DEBUG;
    
    private final Context context;
    private final ScheduledExecutorService scheduler;
    private final ActivityManager activityManager;
    
    public PerformanceMonitor(Context context) {
        this.context = context;
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        this.activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
    }
    
    public void startMonitoring() {
        if (!DEBUG) {
            return; // Only monitor in debug builds
        }
        
        // Monitor memory usage every 30 seconds
        scheduler.scheduleAtFixedRate(this::logMemoryUsage, 0, 30, TimeUnit.SECONDS);
        
        // Monitor performance metrics
        scheduler.scheduleAtFixedRate(this::logPerformanceMetrics, 0, 60, TimeUnit.SECONDS);
    }
    
    public void stopMonitoring() {
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdown();
        }
    }
    
    private void logMemoryUsage() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            
            long usedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
            long maxMemory = Runtime.getRuntime().maxMemory();
            long availableMemory = memoryInfo.availMem;
            
            Log.d(TAG, String.format("Memory Usage - Used: %d MB, Max: %d MB, Available: %d MB",
                    usedMemory / 1024 / 1024,
                    maxMemory / 1024 / 1024,
                    availableMemory / 1024 / 1024));
            
            // Log heap usage
            Debug.MemoryInfo debugMemoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(debugMemoryInfo);
            
            Log.d(TAG, String.format("Heap Usage - PSS: %d KB, Private: %d KB",
                    debugMemoryInfo.getTotalPss(),
                    debugMemoryInfo.getTotalPrivateDirty()));
            
        } catch (Exception e) {
            Log.e(TAG, "Error monitoring memory usage", e);
        }
    }
    
    private void logPerformanceMetrics() {
        try {
            // Log GC information
            long gcCount = Debug.getGlobalGcInvocationCount();
            Log.d(TAG, "GC Invocation Count: " + gcCount);
            
            // Log thread count
            int threadCount = Thread.activeCount();
            Log.d(TAG, "Active Thread Count: " + threadCount);
            
        } catch (Exception e) {
            Log.e(TAG, "Error monitoring performance metrics", e);
        }
    }
    
    /**
     * Check if memory is low and log warning
     */
    public boolean isMemoryLow() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }
    
    /**
     * Get current memory usage percentage
     */
    public float getMemoryUsagePercentage() {
        long usedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long maxMemory = Runtime.getRuntime().maxMemory();
        return (float) usedMemory / maxMemory * 100;
    }
}