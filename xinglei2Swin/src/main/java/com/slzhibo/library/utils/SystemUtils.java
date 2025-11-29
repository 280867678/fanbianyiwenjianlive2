package com.slzhibo.library.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningTaskInfo;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Rect;
import android.os.Build;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.annotation.StringRes;
import com.blankj.utilcode.util.ScreenUtils;
import com.eclipsesource.v8.Platform;
import com.seven.movie.commonres.utils.RomUtils;
import com.slzhibo.library.SLLiveSDK;
import java.util.List;

public class SystemUtils {
    private SystemUtils() {
    }

    public static String getResString(@StringRes int i) {
        Application application = SLLiveSDK.getSingleton().getApplication();
        return application != null ? application.getResources().getString(i) : "";
    }

    public static Bitmap decodeResource(Resources resources, int i) {
        TypedValue typedValue = new TypedValue();
        resources.openRawResource(i, typedValue);
        Options options = new Options();
        options.inTargetDensity = typedValue.density;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    public static boolean isApplicationInBackground(Context context) {
        boolean z = true;
        List runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        if (runningTasks == null || runningTasks.isEmpty()) {
            return false;
        }
        ComponentName componentName = ((RunningTaskInfo) runningTasks.get(0)).topActivity;
        if (componentName == null || componentName.getPackageName().equals(context.getPackageName()) != null) {
            z = false;
        }
        return z;
    }

    public static float dp2px(float f) {
        return (f * Resources.getSystem().getDisplayMetrics().density) + 0.5f;
    }

    public static int px2dp(float f) {
        return Math.round(f / (Resources.getSystem().getDisplayMetrics().xdpi / 160.0f));
    }

    public static float sp2px(float f) {
        return f * Resources.getSystem().getDisplayMetrics().scaledDensity;
    }

    public static int getContentViewInvisibleHeight(int i, Activity activity) {
        activity = activity.findViewById(16908290);
        if (activity == null) {
            return i;
        }
        i = new Rect();
        activity.getWindowVisibleDisplayFrame(i);
        i = Math.abs(activity.getBottom() - i.bottom);
        if (i <= getStatusBarHeight() + getNavBarHeight()) {
            i = 0;
        }
        return i;
    }

    public static int getStatusBarHeight() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", Platform.ANDROID));
    }

    public static int getNavBarHeight() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        return identifier != 0 ? system.getDimensionPixelSize(identifier) : 0;
    }

    public static int getAppScreenHeight(Activity activity) {
        return ScreenUtils.getScreenHeight() - getNavigationBarHeightIfRoom(activity);
    }

    public static int getNavigationBarHeightIfRoom(Activity activity) {
        if (navigationGestureEnabled(activity)) {
            return null;
        }
        return getCurrentNavigationBarHeight(activity);
    }

    public static boolean navigationGestureEnabled(Context context) {
        return Global.getInt(context.getContentResolver(), getDeviceInfo(), 0) != null;
    }

    public static String getDeviceInfo() {
        String str = Build.BRAND;
        String str2 = "navigationbar_is_min";
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("HUAWEI")) {
            return str2;
        }
        if (str.equalsIgnoreCase("XIAOMI")) {
            return "force_fsg_nav_bar";
        }
        String str3 = "navigation_gesture_on";
        return (str.equalsIgnoreCase(RomUtils.ROM_VIVO) || str.equalsIgnoreCase(RomUtils.ROM_OPPO)) ? str3 : str2;
    }

    public static int getCurrentNavigationBarHeight(Activity activity) {
        return isNavigationBarShown(activity) != null ? getNavBarHeight() : null;
    }

    public static boolean isNavigationBarShown(Activity activity) {
        if (VERSION.SDK_INT < 21) {
            return true;
        }
        activity = activity.findViewById(16908336);
        boolean z = false;
        if (activity == null) {
            return false;
        }
        activity = activity.getVisibility();
        if (!(activity == 8 || activity == 4)) {
            z = true;
        }
        return z;
    }
}
