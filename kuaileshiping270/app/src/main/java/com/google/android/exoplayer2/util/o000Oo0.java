package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.view.Window;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes3.dex */
public class o000Oo0 {
    public static int OooO00o;

    public static void OooO(Context context, Object obj, long j) {
        if (o000O00.SAVE_PROGRESS) {
            String str = "saveProgress: " + j;
            if (j < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                j = 0;
            }
            context.getSharedPreferences("JZVD_PROGRESS", 0).edit().putLong("newVersion:" + obj.toString(), j).apply();
        }
    }

    public static int OooO00o(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static long OooO0O0(Context context, Object obj) {
        if (!o000O00.SAVE_PROGRESS) {
            return 0L;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("JZVD_PROGRESS", 0);
        return sharedPreferences.getLong("newVersion:" + obj.toString(), 0L);
    }

    public static int OooO0OO(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int OooO0Oo(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME));
    }

    @SuppressLint({"RestrictedApi"})
    public static void OooO0o(Context context) {
        if (o000O00.TOOL_BAR_EXIST) {
            OooO0o0(context).setFlags(1024, 1024);
        }
    }

    public static Window OooO0o0(Context context) {
        if (OooOO0(context) != null) {
            return OooOO0(context).getWindow();
        }
        return OooOO0(context).getWindow();
    }

    @SuppressLint({"NewApi"})
    public static void OooO0oO(Context context) {
        int i = Build.VERSION.SDK_INT >= 19 ? 5638 : 1542;
        OooO00o = OooO0o0(context).getDecorView().getSystemUiVisibility();
        OooO0o0(context).getDecorView().setSystemUiVisibility(i);
    }

    public static boolean OooO0oo(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    public static Activity OooOO0(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return OooOO0(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void OooOO0O(Context context, int i) {
        if (OooOO0(context) != null) {
            OooOO0(context).setRequestedOrientation(i);
        } else {
            OooOO0(context).setRequestedOrientation(i);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static void OooOO0o(Context context) {
        if (o000O00.TOOL_BAR_EXIST) {
            OooO0o0(context).clearFlags(1024);
        }
    }

    public static String OooOOO(long j) {
        if (j <= 0 || j >= 86400000) {
            return "00:00";
        }
        long j2 = j / 1000;
        int i = (int) (j2 % 60);
        int i2 = (int) ((j2 / 60) % 60);
        int i3 = (int) (j2 / 3600);
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return i3 > 0 ? formatter.format("%d:%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(i)).toString() : formatter.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i)).toString();
    }

    @SuppressLint({"NewApi"})
    public static void OooOOO0(Context context) {
        OooO0o0(context).getDecorView().setSystemUiVisibility(OooO00o);
    }
}
