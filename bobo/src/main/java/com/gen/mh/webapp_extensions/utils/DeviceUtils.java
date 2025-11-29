package com.gen.mh.webapp_extensions.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;

@TargetApi(14)
public class DeviceUtils {
    public static boolean GTE_HC = (Build.VERSION.SDK_INT >= 11);
    public static boolean GTE_ICS = (Build.VERSION.SDK_INT >= 14);
    public static boolean PRE_HC;
    private static Boolean _hasBigScreen;
    private static Boolean _hasCamera;
    private static Boolean _isTablet;
    private static Integer _loadFactor;
    public static float displayDensity;

    static {
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 11) {
            z = false;
        }
        PRE_HC = z;
    }

    public static float dpToPixel(Context context, float f) {
        return f * (((float) getDisplayMetrics(context).densityDpi) / 160.0f);
    }

    public static DisplayMetrics getDisplayMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static float getScreenHeight(Context context) {
        return (float) getDisplayMetrics(context).heightPixels;
    }

    public static float getScreenWidth(Context context) {
        return (float) getDisplayMetrics(context).widthPixels;
    }

    public static void setFullScreen(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags |= 1024;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().addFlags(512);
    }

    public static void cancelFullScreen(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags &= -1025;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().clearFlags(512);
    }
}
