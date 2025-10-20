package com.example.cuahangtienloi;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;

/**
 * StartupInitializer for lazy initialization of non-critical components:
 * - Improves app startup time
 * - Only initializes components when needed
 */
public class StartupInitializer implements Initializer<Void> {
    
    @Override
    public Void create(Context context) {
        // Initialize non-critical components here
        // This runs after the app starts, not during startup
        initializeNonCriticalComponents(context);
        return null;
    }
    
    @Override
    public List<Class<? extends Initializer<?>>> dependencies() {
        // Return empty list if no dependencies
        return Collections.emptyList();
    }
    
    private void initializeNonCriticalComponents(Context context) {
        // Initialize analytics, crash reporting, etc.
        // These don't need to be available immediately at startup
    }
}