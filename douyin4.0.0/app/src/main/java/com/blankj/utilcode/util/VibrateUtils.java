package com.blankj.utilcode.util;

import android.os.Vibrator;
import androidx.annotation.RequiresPermission;

/* renamed from: com.blankj.utilcode.util.bj */
/* loaded from: classes.dex */
public final class VibrateUtils {

    /* renamed from: a */
    private static Vibrator f12806a;

    private VibrateUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.VIBRATE")
    /* renamed from: a */
    public static void m29844a(long j) {
        Vibrator b = m29842b();
        if (b != null) {
            b.vibrate(j);
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    /* renamed from: a */
    public static void m29843a(long[] jArr, int i) {
        Vibrator b = m29842b();
        if (b != null) {
            b.vibrate(jArr, i);
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    /* renamed from: a */
    public static void m29845a() {
        Vibrator b = m29842b();
        if (b != null) {
            b.cancel();
        }
    }

    /* renamed from: b */
    private static Vibrator m29842b() {
        if (f12806a == null) {
            f12806a = (Vibrator) C1973bg.m29992a().getSystemService("vibrator");
        }
        return f12806a;
    }
}
