package com.ms.app.base;

import android.app.Application;
import android.content.Context;

public class BaseApplication extends Application {
    private static Application instance;
    private static Context mContext;

    @Override
    public void onCreate() {
        super.onCreate();

        instance = this;
        mContext = this;
    }

    public static Application getInstance() {
        return instance;
    }

    public static Context getContext() {
        return mContext;
    }
}
