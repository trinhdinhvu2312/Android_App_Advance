package com.example.cuahangtienloi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * MainViewModel optimized for performance:
 * - Uses background thread for heavy operations
 * - Efficient memory management
 * - Proper lifecycle handling
 */
public class MainViewModel extends ViewModel {
    
    private final MutableLiveData<String> welcomeMessage = new MutableLiveData<>();
    private final ExecutorService backgroundExecutor = Executors.newSingleThreadExecutor();
    
    public MainViewModel() {
        // Initialize with default message
        welcomeMessage.setValue("Welcome to CuaHangTienLoi!");
    }
    
    public LiveData<String> getWelcomeMessage() {
        return welcomeMessage;
    }
    
    public void updateMessage(String newMessage) {
        // Use background thread for any processing
        backgroundExecutor.execute(() -> {
            // Simulate some processing
            String processedMessage = processMessage(newMessage);
            welcomeMessage.postValue(processedMessage);
        });
    }
    
    private String processMessage(String message) {
        // Simulate processing that might take time
        try {
            Thread.sleep(100); // Simulate work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return message + " (Processed)";
    }
    
    @Override
    protected void onCleared() {
        super.onCleared();
        // Clean up executor to prevent memory leaks
        backgroundExecutor.shutdown();
    }
}