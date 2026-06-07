package com.ylq.sign;

import android.app.Application;
import android.content.Context;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;

/**
 * Application class for TiebaSign
 * Initializes global components and configurations
 */
public class SignApplication extends Application {

    private static SignApplication instance;
    
    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        
        // Initialize image loading with proper configuration
        initializeGlide();
    }
    
    private void initializeGlide() {
        RequestOptions requestOptions = new RequestOptions()
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .error(android.R.drawable.ic_dialog_alert)
                .placeholder(android.R.drawable.ic_menu_gallery);
                
        Glide.get(this).setRequestOptions(requestOptions);
    }
    
    public static SignApplication getInstance() {
        return instance;
    }
    
    public Context getAppContext() {
        return getApplicationContext();
    }
}
