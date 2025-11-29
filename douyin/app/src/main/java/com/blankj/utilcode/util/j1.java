package com.blankj.utilcode.util;

import android.os.Vibrator;
import androidx.annotation.RequiresPermission;

/* compiled from: VibrateUtils.java */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a  reason: collision with root package name */
    private static Vibrator f3595a;

    private j1() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.VIBRATE")
    public static void a(long j) {
        Vibrator b2 = b();
        if (b2 != null) {
            b2.vibrate(j);
        }
    }

    private static Vibrator b() {
        if (f3595a == null) {
            f3595a = (Vibrator) g1.a().getSystemService("vibrator");
        }
        return f3595a;
    }

    @RequiresPermission("android.permission.VIBRATE")
    public static void a(long[] jArr, int i) {
        Vibrator b2 = b();
        if (b2 != null) {
            b2.vibrate(jArr, i);
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    public static void a() {
        Vibrator b2 = b();
        if (b2 != null) {
            b2.cancel();
        }
    }
}
