package com.airbnb.lottie;

import android.support.annotation.RestrictTo;
import android.support.p019v4.p021os.TraceCompat;
import android.util.Log;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.e */
/* loaded from: classes2.dex */
public class C2522e {

    /* renamed from: a */
    public static final String f4797a = "LOTTIE";

    /* renamed from: b */
    public static final boolean f4798b = false;

    /* renamed from: c */
    private static final int f4799c = 20;

    /* renamed from: d */
    private static boolean f4800d;

    /* renamed from: e */
    private static String[] f4801e;

    /* renamed from: f */
    private static long[] f4802f;

    /* renamed from: g */
    private static int f4803g;

    /* renamed from: h */
    private static int f4804h;

    /* renamed from: a */
    public static void m67525a(String str) {
        Log.w(f4797a, str);
    }

    /* renamed from: a */
    public static void m67524a(boolean z) {
        if (f4800d != z) {
            f4800d = z;
            if (f4800d) {
                f4801e = new String[20];
                f4802f = new long[20];
            }
        }
    }

    /* renamed from: b */
    public static void m67523b(String str) {
        if (f4800d) {
            int i = f4803g;
            if (i == 20) {
                f4804h++;
                return;
            }
            f4801e[i] = str;
            f4802f[i] = System.nanoTime();
            TraceCompat.beginSection(str);
            f4803g++;
        }
    }

    /* renamed from: c */
    public static float m67522c(String str) {
        int i = f4804h;
        if (i > 0) {
            f4804h = i - 1;
            return 0.0f;
        } else if (!f4800d) {
            return 0.0f;
        } else {
            f4803g--;
            int i2 = f4803g;
            if (i2 == -1) {
                throw new IllegalStateException("Can't end trace section. There are none.");
            } else if (str.equals(f4801e[i2])) {
                TraceCompat.endSection();
                return ((float) (System.nanoTime() - f4802f[f4803g])) / 1000000.0f;
            } else {
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f4801e[f4803g] + ".");
            }
        }
    }
}
