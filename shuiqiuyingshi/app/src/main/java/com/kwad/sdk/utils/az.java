package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* loaded from: classes6.dex */
public final class az {

    /* renamed from: a  reason: collision with root package name */
    private static long f3732a = 400;

    /* renamed from: b  reason: collision with root package name */
    private static final Handler f3733b = new Handler(Looper.getMainLooper());

    public static void a(Context context, Vibrator vibrator) {
        if (vibrator == null || ag.a(context, "android.permission.VIBRATE") != 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createOneShot(f3732a, -1));
        } else {
            vibrator.vibrate(f3732a);
        }
    }

    public static void a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            f3733b.post(runnable);
        }
    }

    public static void a(Runnable runnable, long j) {
        f3733b.postDelayed(runnable, j);
    }

    public static void a(Runnable runnable, Object obj, long j) {
        Handler handler = f3733b;
        Message obtain = Message.obtain(handler, runnable);
        obtain.obj = null;
        handler.sendMessageDelayed(obtain, j);
    }

    public static void b(Context context, Vibrator vibrator) {
        if (vibrator == null || ag.a(context, "android.permission.VIBRATE") != 0) {
            return;
        }
        vibrator.cancel();
    }

    public static void b(Runnable runnable) {
        f3733b.removeCallbacks(runnable);
    }
}
