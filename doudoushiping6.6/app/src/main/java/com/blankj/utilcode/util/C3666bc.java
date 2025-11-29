package com.blankj.utilcode.util;

import android.os.Vibrator;
import android.support.annotation.AbstractC0215am;

/* renamed from: com.blankj.utilcode.util.bc */
/* loaded from: classes2.dex */
public final class C3666bc {

    /* renamed from: a */
    private static Vibrator f11016a;

    private C3666bc() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @AbstractC0215am(m72225a = "android.permission.VIBRATE")
    /* renamed from: a */
    public static void m58815a(long j) {
        Vibrator b = m58813b();
        if (b != null) {
            b.vibrate(j);
        }
    }

    @AbstractC0215am(m72225a = "android.permission.VIBRATE")
    /* renamed from: a */
    public static void m58814a(long[] jArr, int i) {
        Vibrator b = m58813b();
        if (b != null) {
            b.vibrate(jArr, i);
        }
    }

    @AbstractC0215am(m72225a = "android.permission.VIBRATE")
    /* renamed from: a */
    public static void m58816a() {
        Vibrator b = m58813b();
        if (b != null) {
            b.cancel();
        }
    }

    /* renamed from: b */
    private static Vibrator m58813b() {
        if (f11016a == null) {
            f11016a = (Vibrator) Utils.m59791a().getSystemService("vibrator");
        }
        return f11016a;
    }
}
