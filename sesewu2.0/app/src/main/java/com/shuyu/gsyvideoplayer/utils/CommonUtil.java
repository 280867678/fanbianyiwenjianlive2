package com.shuyu.gsyvideoplayer.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import java.io.File;
import java.util.Formatter;
import java.util.Locale;
import tencent.p302j.ActionBar;
import tencent.p302j.ActivityC2501f;
import tencent.p426n.ContextThemeWrapper;
import tencent.p488p.TintContextWrapper;
import tencent.p583s1.outline;
import tencent.p768y0.ActivityC6903p;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class CommonUtil {
    public static void deleteFile(String str) {
        String[] list;
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        for (String str2 : file.list()) {
            StringBuilder T = outline.m3646T(str);
            T.append(File.separator);
            T.append(str2);
            deleteFile(T.toString());
        }
        file.delete();
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int getActionBarHeight(Activity activity) {
        TypedValue typedValue = new TypedValue();
        if (activity.getTheme().resolveAttribute(16843499, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        return 0;
    }

    public static Activity getActivityContext(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof TintContextWrapper) {
            return scanForActivity(((TintContextWrapper) context).getBaseContext());
        }
        if (context instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static ActivityC2501f getAppCompActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof ActivityC2501f) {
            return (ActivityC2501f) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return getAppCompActivity(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean getCurrentScreenLand(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getRotation() == 1 || activity.getWindowManager().getDefaultDisplay().getRotation() == 3;
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static String getTextSpeed(long j) {
        if (j >= 0 && j < IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            return j + " KB/s";
        } else if (j >= IjkMediaMeta.AV_CH_SIDE_RIGHT && j < 1048576) {
            return Long.toString(j / IjkMediaMeta.AV_CH_SIDE_RIGHT) + " KB/s";
        } else if (j < 1048576 || j >= IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            return "";
        } else {
            return Long.toString(j / 1048576) + " MB/s";
        }
    }

    public static void hideNavKey(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(3074);
        } else {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(2562);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static void hideSupportActionBar(Context context, boolean z, boolean z2) {
        ActivityC2501f appCompActivity;
        ActionBar v;
        if (!(!z || (appCompActivity = getAppCompActivity(context)) == null || (v = appCompActivity.m8056v()) == null)) {
            v.mo7965o(false);
            v.mo7970f();
        }
        if (!z2) {
            return;
        }
        if (context instanceof ActivityC6903p) {
            ((ActivityC6903p) context).getWindow().setFlags(1024, 1024);
        } else if (context instanceof Activity) {
            ((Activity) context).getWindow().setFlags(1024, 1024);
        } else {
            getAppCompActivity(context).getWindow().setFlags(1024, 1024);
        }
    }

    public static boolean isWifiConnected(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
        if (networkInfo == null) {
            return false;
        }
        return networkInfo.isConnected();
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Activity scanForActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof TintContextWrapper) {
            return scanForActivity(((TintContextWrapper) context).getBaseContext());
        }
        if (context instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void showNavKey(Context context, int i) {
        ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(i);
    }

    @SuppressLint({"RestrictedApi"})
    public static void showSupportActionBar(Context context, boolean z, boolean z2) {
        ActivityC2501f appCompActivity;
        ActionBar v;
        if (!(!z || (appCompActivity = getAppCompActivity(context)) == null || (v = appCompActivity.m8056v()) == null)) {
            v.mo7965o(false);
            v.mo7963q();
        }
        if (!z2) {
            return;
        }
        if (context instanceof ActivityC6903p) {
            ((ActivityC6903p) context).getWindow().clearFlags(1024);
        } else if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(1024);
        } else {
            getAppCompActivity(context).getWindow().clearFlags(1024);
        }
    }

    public static String stringForTime(int i) {
        if (i <= 0 || i >= 86400000) {
            return "00:00";
        }
        int i2 = i / IjkMediaCodecInfo.RANK_MAX;
        int i3 = i2 % 60;
        int i4 = (i2 / 60) % 60;
        int i5 = i2 / 3600;
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return i5 > 0 ? formatter.format("%d:%02d:%02d", Integer.valueOf(i5), Integer.valueOf(i4), Integer.valueOf(i3)).toString() : formatter.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3)).toString();
    }
}
