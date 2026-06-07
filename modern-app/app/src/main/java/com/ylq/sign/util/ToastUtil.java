package com.ylq.sign.util;

import android.content.Context;
import android.widget.Toast;

/**
 * Toast utility to prevent memory leaks from long-running toasts
 */
public class ToastUtil {
    
    private static Toast currentToast = null;
    
    /**
     * Show short toast, cancels previous if exists
     */
    public static void showShort(Context context, String message) {
        cancelCurrent();
        currentToast = Toast.makeText(context.getApplicationContext(), message, Toast.LENGTH_SHORT);
        currentToast.show();
    }
    
    /**
     * Show long toast, cancels previous if exists
     */
    public static void showLong(Context context, String message) {
        cancelCurrent();
        currentToast = Toast.makeText(context.getApplicationContext(), message, Toast.LENGTH_LONG);
        currentToast.show();
    }
    
    /**
     * Cancel current toast if showing
     */
    public static void cancelCurrent() {
        if (currentToast != null) {
            currentToast.cancel();
            currentToast = null;
        }
    }
}
