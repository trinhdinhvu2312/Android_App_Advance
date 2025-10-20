package com.example.cuahangtienloi;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

/**
 * Main Activity with performance optimizations
 */
public class MainActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Handle splash screen for better perceived performance
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        
        super.onCreate(savedInstanceState);
        
        // Optimize layout inflation
        setContentView(R.layout.activity_main);
        
        // Keep splash screen on screen for demonstration
        splashScreen.setKeepOnScreenCondition(() -> false);
        
        // Initialize UI components
        initializeUI();
        
        // Load data asynchronously to avoid blocking UI
        loadDataAsync();
    }
    
    private void initializeUI() {
        // Initialize UI components here
        // Use ViewBinding for better performance
        // Avoid findViewById calls in loops
    }
    
    private void loadDataAsync() {
        // Load data in background thread
        // Use AsyncTask, ExecutorService, or Coroutines
        // Update UI on main thread when data is ready
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Resume heavy operations
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        // Pause heavy operations to save battery
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up resources to prevent memory leaks
    }
}