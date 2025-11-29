package com.mh.webappStart.util;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings.SettingNotFoundException;
import android.provider.Settings.System;
import android.view.WindowManager.LayoutParams;

public class GlobalMagicJavaUtil {
    private static Context mContext;

    public static void init(Context context) {
        mContext = context;
    }

    public static int getSystemBrightness() {
        try {
            return System.getInt(mContext.getContentResolver(), "screen_brightness");
        } catch (SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static void setWindowBrightnessForWx(Activity activity, float f) {
        LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f;
        activity.getWindow().setAttributes(attributes);
    }

    public static float getWindowBrightnessForWx(Activity activity) {
        activity = activity.getWindow().getAttributes().screenBrightness;
        return activity <= -1.0f ? ((float) getSystemBrightness()) / 255.0f : activity;
    }
}
