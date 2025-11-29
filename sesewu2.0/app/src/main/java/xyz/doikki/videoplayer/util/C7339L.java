package xyz.doikki.videoplayer.util;

import android.util.Log;
import xyz.doikki.videoplayer.player.VideoViewManager;

/* renamed from: xyz.doikki.videoplayer.util.L */
/* loaded from: classes.dex */
public final class C7339L {
    private static final String TAG = "DKPlayer";
    private static boolean isDebug = VideoViewManager.getConfig().mIsEnableLog;

    private C7339L() {
    }

    /* renamed from: d */
    public static void m3d(String str) {
        if (isDebug) {
            Log.d(TAG, str);
        }
    }

    /* renamed from: e */
    public static void m2e(String str) {
        if (isDebug) {
            Log.e(TAG, str);
        }
    }

    /* renamed from: i */
    public static void m1i(String str) {
        if (isDebug) {
            Log.i(TAG, str);
        }
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    /* renamed from: w */
    public static void m0w(String str) {
        if (isDebug) {
            Log.w(TAG, str);
        }
    }
}
