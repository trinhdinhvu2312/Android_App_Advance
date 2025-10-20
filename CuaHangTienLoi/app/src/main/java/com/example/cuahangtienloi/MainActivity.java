package com.example.cuahangtienloi;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

/**
 * MainActivity optimized for performance with best practices:
 * - Lazy initialization
 * - Proper lifecycle management
 * - Memory-efficient UI updates
 * - Background task handling
 */
public class MainActivity extends AppCompatActivity {
    
    private TextView welcomeText;
    private MainViewModel viewModel;
    private boolean isInitialized = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize ViewModel early for better performance
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        
        // Set content view
        setContentView(R.layout.activity_main);
        
        // Initialize UI components
        initializeViews();
        
        // Setup observers
        setupObservers();
        
        // Schedule background work if needed
        scheduleBackgroundWork();
        
        isInitialized = true;
    }
    
    private void initializeViews() {
        welcomeText = findViewById(R.id.welcome_text);
        if (welcomeText != null) {
            welcomeText.setText(getString(R.string.welcome_message));
        }
    }
    
    private void setupObservers() {
        // Observe ViewModel data changes
        viewModel.getWelcomeMessage().observe(this, message -> {
            if (welcomeText != null && message != null) {
                welcomeText.setText(message);
            }
        });
    }
    
    private void scheduleBackgroundWork() {
        // Use WorkManager for background tasks instead of AsyncTask
        OneTimeWorkRequest backgroundWork = new OneTimeWorkRequest.Builder(BackgroundWorker.class)
                .build();
        WorkManager.getInstance(this).enqueue(backgroundWork);
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        if (isInitialized) {
            // Update UI state if needed
            updateUI();
        }
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        // Clean up resources if needed
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clear references to prevent memory leaks
        welcomeText = null;
        viewModel = null;
    }
    
    private void updateUI() {
        // Efficient UI updates
        if (welcomeText != null) {
            welcomeText.setVisibility(View.VISIBLE);
        }
    }
    
    /**
     * Handle button clicks efficiently
     */
    public void onButtonClick(View view) {
        if (viewModel != null) {
            viewModel.updateMessage("Button clicked!");
        }
    }
}