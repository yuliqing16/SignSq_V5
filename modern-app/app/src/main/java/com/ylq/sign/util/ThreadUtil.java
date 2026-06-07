package com.ylq.sign.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Thread utility class for background operations
 * Replaces direct Thread creation and Handler usage
 */
public class ThreadUtil {
    
    private static final String TAG = "ThreadUtil";
    private static final ExecutorService executor = Executors.newFixedThreadPool(4);
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    
    /**
     * Run task on background thread
     */
    public static void runOnBackground(Runnable task) {
        executor.execute(() -> {
            try {
                task.run();
            } catch (Exception e) {
                Log.e(TAG, "Background task error", e);
            }
        });
    }
    
    /**
     * Run task on main thread
     */
    public static void runOnMain(Runnable task) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            task.run();
        } else {
            mainHandler.post(task);
        }
    }
    
    /**
     * Run task on background then post result to main thread
     */
    public static void runAsync(Runnable backgroundTask, Runnable mainTask) {
        executor.execute(() -> {
            try {
                backgroundTask.run();
                runOnMain(mainTask);
            } catch (Exception e) {
                Log.e(TAG, "Async task error", e);
                runOnMain(() -> Log.e(TAG, "Error: " + e.getMessage()));
            }
        });
    }
    
    /**
     * Delayed execution on main thread
     */
    public static void postDelayed(Runnable task, long delayMillis) {
        mainHandler.postDelayed(task, delayMillis);
    }
    
    /**
     * Remove pending callbacks
     */
    public static void removeCallbacks(Runnable task) {
        mainHandler.removeCallbacks(task);
    }
    
    /**
     * Shutdown executor (call on app termination)
     */
    public static void shutdown() {
        executor.shutdown();
    }
}
