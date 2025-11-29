package com.blankj.utilcode.util;

import android.os.Vibrator;
import androidx.annotation.RequiresPermission;

/* renamed from: com.blankj.utilcode.util.ba */
/* loaded from: classes.dex */
public final class VibrateUtils {

    /* renamed from: a */
    private static Vibrator f11078a;

    private VibrateUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.VIBRATE")
    /* renamed from: a */
    public static void m26547a(long j) {
        Vibrator b = m26545b();
        if (b != null) {
            b.vibrate(j);
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    /* renamed from: a */
    public static void m26546a(long[] jArr, int i) {
        Vibrator b = m26545b();
        if (b != null) {
            b.vibrate(jArr, i);
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    /* renamed from: a */
    public static void m26548a() {
        Vibrator b = m26545b();
        if (b != null) {
            b.cancel();
        }
    }

    /* renamed from: b */
    private static Vibrator m26545b() {
        if (f11078a == null) {
            f11078a = (Vibrator) Utils.m27424a().getSystemService("vibrator");
        }
        return f11078a;
    }
}
