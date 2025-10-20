package com.example.cuahangtienloi;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import android.util.Log;

/**
 * BackgroundWorker for handling background tasks efficiently:
 * - Uses WorkManager for reliable background execution
 * - Handles task cancellation properly
 * - Implements retry logic
 */
public class BackgroundWorker extends Worker {
    
    private static final String TAG = "BackgroundWorker";
    
    public BackgroundWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }
    
    @NonNull
    @Override
    public Result doWork() {
        try {
            // Simulate background work
            performBackgroundTask();
            return Result.success();
        } catch (Exception e) {
            Log.e(TAG, "Background work failed", e);
            return Result.retry();
        }
    }
    
    private void performBackgroundTask() {
        // Simulate some background work
        for (int i = 0; i < 10; i++) {
            if (isStopped()) {
                // Handle cancellation gracefully
                Log.d(TAG, "Work was cancelled");
                return;
            }
            
            try {
                Thread.sleep(100); // Simulate work
                Log.d(TAG, "Background work progress: " + (i + 1) + "/10");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Work interrupted", e);
            }
        }
        
        Log.d(TAG, "Background work completed successfully");
    }
}