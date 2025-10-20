package com.example.cuahangtienloi.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Utility class for performance monitoring and optimization
 */
public class PerformanceUtils {
    private static final String TAG = "PerformanceUtils";
    private static ExecutorService backgroundExecutor;
    
    /**
     * Get shared background executor for non-UI tasks
     */
    public static ExecutorService getBackgroundExecutor() {
        if (backgroundExecutor == null) {
            backgroundExecutor = Executors.newFixedThreadPool(
                Math.max(2, Runtime.getRuntime().availableProcessors() - 1)
            );
        }
        return backgroundExecutor;
    }
    
    /**
     * Log memory usage for debugging
     */
    public static void logMemoryUsage(String tag) {
        if (BuildConfig.DEBUG) {
            Runtime runtime = Runtime.getRuntime();
            long usedMemory = runtime.totalMemory() - runtime.freeMemory();
            long maxMemory = runtime.maxMemory();
            
            Log.d(TAG, String.format("%s - Memory Usage: %.2f MB / %.2f MB (%.1f%%)",
                tag,
                usedMemory / (1024.0 * 1024.0),
                maxMemory / (1024.0 * 1024.0),
                (usedMemory * 100.0) / maxMemory));
        }
    }
    
    /**
     * Check if device is low on memory
     */
    public static boolean isLowMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }
    
    /**
     * Get available memory in MB
     */
    public static long getAvailableMemoryMB(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / (1024 * 1024);
    }
    
    /**
     * Measure execution time of a task
     */
    public static void measureExecutionTime(String taskName, Runnable task) {
        if (BuildConfig.DEBUG) {
            long startTime = System.currentTimeMillis();
            task.run();
            long endTime = System.currentTimeMillis();
            Log.d(TAG, taskName + " execution time: " + (endTime - startTime) + "ms");
        } else {
            task.run();
        }
    }
    
    /**
     * Force garbage collection (use sparingly)
     */
    public static void forceGarbageCollection() {
        System.gc();
        System.runFinalization();
        System.gc();
    }
    
    /**
     * Check if app is running on a low-end device
     */
    public static boolean isLowEndDevice(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        return activityManager.isLowRamDevice();
    }
    
    /**
     * Get heap size information
     */
    public static void logHeapSize() {
        if (BuildConfig.DEBUG) {
            long heapSize = Debug.getNativeHeapSize() / (1024 * 1024);
            long heapAllocated = Debug.getNativeHeapAllocatedSize() / (1024 * 1024);
            long heapFree = Debug.getNativeHeapFreeSize() / (1024 * 1024);
            
            Log.d(TAG, String.format("Heap - Size: %d MB, Allocated: %d MB, Free: %d MB",
                heapSize, heapAllocated, heapFree));
        }
    }
    
    /**
     * Clean up resources
     */
    public static void cleanup() {
        if (backgroundExecutor != null && !backgroundExecutor.isShutdown()) {
            backgroundExecutor.shutdown();
            backgroundExecutor = null;
        }
    }
}