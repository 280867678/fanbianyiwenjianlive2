package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.integration.AppManager;

/* loaded from: classes10.dex */
public class DisplayUtil {
    public static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int px2dp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean isFullScreen(Activity activity) {
        if (ImmersionBar.hasNavigationBar(activity)) {
            return false;
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        return ((float) (displayMetrics.heightPixels / displayMetrics.widthPixels)) >= 1.97f;
    }

    public static float sp2px(int i, Context context) {
        return TypedValue.applyDimension(2, i, context.getResources().getDisplayMetrics());
    }

    public static float sp2px(int i) {
        return TypedValue.applyDimension(2, i, AppManager.getAppManager().getApp().getResources().getDisplayMetrics());
    }

    public static float dp2px(int i, Context context) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static float dp2px(int i) {
        return TypedValue.applyDimension(1, i, AppManager.getAppManager().getApp().getResources().getDisplayMetrics());
    }
}
