package com.mh.webappStart.util;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.WindowManager;

public class GlobalMagicJavaUtil {
    private static Context mContext;

    public static void init(Context context) {
        mContext = context;
    }

    public static int getSystemBrightness() {
        try {
            return Settings.System.getInt(mContext.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static void setWindowBrightnessForWx(Activity activity, float f) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f;
        activity.getWindow().setAttributes(attributes);
    }

    public static float getWindowBrightnessForWx(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        if (attributes.screenBrightness <= -1.0f) {
            return ((float) getSystemBrightness()) / 255.0f;
        }
        return attributes.screenBrightness;
    }
}
