package com.p107b.p108a.p109a;

import java.util.Random;

/* renamed from: com.b.a.a.a */
/* loaded from: classes2.dex */
public final class C3458a {

    /* renamed from: a */
    public static final float f10328a = 1.0E-9f;

    /* renamed from: b */
    public static final float f10329b = 1.0E-6f;

    /* renamed from: c */
    public static final float f10330c = 3.1415927f;

    /* renamed from: d */
    public static final float f10331d = 6.2831855f;

    /* renamed from: e */
    public static final float f10332e = 2.7182817f;

    /* renamed from: f */
    public static final float f10333f = 57.295776f;

    /* renamed from: g */
    public static final float f10334g = 57.295776f;

    /* renamed from: h */
    public static final float f10335h = 0.017453292f;

    /* renamed from: i */
    public static final float f10336i = 0.017453292f;

    /* renamed from: j */
    public static Random f10337j = new Random();

    /* renamed from: k */
    private static final int f10338k = 14;

    /* renamed from: l */
    private static final int f10339l = 16383;

    /* renamed from: m */
    private static final int f10340m = 16384;

    /* renamed from: n */
    private static final float f10341n = 6.2831855f;

    /* renamed from: o */
    private static final float f10342o = 360.0f;

    /* renamed from: p */
    private static final float f10343p = 2607.5945f;

    /* renamed from: q */
    private static final float f10344q = 45.511112f;

    /* renamed from: r */
    private static final int f10345r = 16384;

    /* renamed from: s */
    private static final double f10346s = 16384.0d;

    /* renamed from: t */
    private static final double f10347t = 0.9999999d;

    /* renamed from: u */
    private static final double f10348u = 16384.999999999996d;

    /* renamed from: v */
    private static final double f10349v = 16384.5d;

    /* renamed from: a */
    public static double m60406a(double d, double d2, double d3) {
        return d < d2 ? d2 : d > d3 ? d3 : d;
    }

    /* renamed from: a */
    public static int m60400a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: a */
    public static long m60397a(long j, long j2, long j3) {
        return j < j2 ? j2 : j > j3 ? j3 : j;
    }

    /* renamed from: a */
    public static short m60396a(short s, short s2, short s3) {
        return s < s2 ? s2 : s > s3 ? s3 : s;
    }

    /* renamed from: b */
    public static float m60392b(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    /* renamed from: b */
    public static int m60391b(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = i2 | (i2 >> 1);
        int i4 = i3 | (i3 >> 2);
        int i5 = i4 | (i4 >> 4);
        int i6 = i5 | (i5 >> 8);
        return (i6 | (i6 >> 16)) + 1;
    }

    /* renamed from: c */
    public static float m60387c(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    /* renamed from: c */
    public static boolean m60386c(int i) {
        return i != 0 && (i & (i + (-1))) == 0;
    }

    /* renamed from: d */
    public static float m60382d(float f, float f2, float f3) {
        return ((f + ((((((f2 - f) + 6.2831855f) + 3.1415927f) % 6.2831855f) - 3.1415927f) * f3)) + 6.2831855f) % 6.2831855f;
    }

    /* renamed from: e */
    public static float m60379e(float f, float f2, float f3) {
        return ((f + ((((((f2 - f) + f10342o) + 180.0f) % f10342o) - 180.0f) * f3)) + f10342o) % f10342o;
    }

    /* renamed from: i */
    public static int m60373i(float f) {
        return (int) f;
    }

    /* renamed from: m */
    public static int m60369m(float f) {
        return (int) (f + 0.5f);
    }

    /* renamed from: com.b.a.a.a$a */
    /* loaded from: classes2.dex */
    private static class C3459a {

        /* renamed from: a */
        static final float[] f10350a = new float[16384];

        private C3459a() {
        }

        static {
            float f;
            for (int i = 0; i < 16384; i++) {
                f10350a[i] = (float) Math.sin(((i + 0.5f) / 16384.0f) * 6.2831855f);
            }
            for (int i2 = 0; i2 < 360; i2 += 90) {
                f10350a[((int) (C3458a.f10344q * i2)) & C3458a.f10339l] = (float) Math.sin(f * 0.017453292f);
            }
        }
    }

    /* renamed from: a */
    public static float m60405a(float f) {
        return C3459a.f10350a[((int) (f * f10343p)) & f10339l];
    }

    /* renamed from: b */
    public static float m60394b(float f) {
        return C3459a.f10350a[((int) ((f + 1.5707964f) * f10343p)) & f10339l];
    }

    /* renamed from: c */
    public static float m60389c(float f) {
        return C3459a.f10350a[((int) (f * f10344q)) & f10339l];
    }

    /* renamed from: d */
    public static float m60384d(float f) {
        return C3459a.f10350a[((int) ((f + 90.0f) * f10344q)) & f10339l];
    }

    /* renamed from: a */
    public static float m60404a(float f, float f2) {
        if (f2 != 0.0f) {
            float f3 = f / f2;
            float f4 = 3.1415927f;
            if (Math.abs(f3) < 1.0f) {
                float f5 = f3 / (((0.28f * f3) * f3) + 1.0f);
                if (f2 >= 0.0f) {
                    return f5;
                }
                if (f < 0.0f) {
                    f4 = -3.1415927f;
                }
                return f5 + f4;
            }
            float f6 = 1.5707964f - (f3 / ((f3 * f3) + 0.28f));
            return f < 0.0f ? f6 - 3.1415927f : f6;
        } else if (f > 0.0f) {
            return 1.5707964f;
        } else {
            return f == 0.0f ? 0.0f : -1.5707964f;
        }
    }

    /* renamed from: a */
    public static int m60402a(int i) {
        return f10337j.nextInt(i + 1);
    }

    /* renamed from: a */
    public static int m60401a(int i, int i2) {
        return i + f10337j.nextInt((i2 - i) + 1);
    }

    /* renamed from: a */
    public static long m60399a(long j) {
        double nextDouble = f10337j.nextDouble();
        double d = j;
        Double.isNaN(d);
        return (long) (nextDouble * d);
    }

    /* renamed from: a */
    public static long m60398a(long j, long j2) {
        double nextDouble = f10337j.nextDouble();
        double d = j2 - j;
        Double.isNaN(d);
        return j + ((long) (nextDouble * d));
    }

    /* renamed from: a */
    public static boolean m60407a() {
        return f10337j.nextBoolean();
    }

    /* renamed from: e */
    public static boolean m60381e(float f) {
        return m60395b() < f;
    }

    /* renamed from: b */
    public static float m60395b() {
        return f10337j.nextFloat();
    }

    /* renamed from: f */
    public static float m60378f(float f) {
        return f10337j.nextFloat() * f;
    }

    /* renamed from: b */
    public static float m60393b(float f, float f2) {
        return f + (f10337j.nextFloat() * (f2 - f));
    }

    /* renamed from: c */
    public static int m60390c() {
        return (f10337j.nextInt() >> 31) | 1;
    }

    /* renamed from: d */
    public static float m60385d() {
        return f10337j.nextFloat() - f10337j.nextFloat();
    }

    /* renamed from: g */
    public static float m60375g(float f) {
        return (f10337j.nextFloat() - f10337j.nextFloat()) * f;
    }

    /* renamed from: c */
    public static float m60388c(float f, float f2) {
        return m60403a(f, f2, (f + f2) * 0.5f);
    }

    /* renamed from: a */
    public static float m60403a(float f, float f2, float f3) {
        float nextFloat = f10337j.nextFloat();
        float f4 = f2 - f;
        float f5 = f3 - f;
        if (nextFloat <= f5 / f4) {
            return f + ((float) Math.sqrt(nextFloat * f4 * f5));
        }
        return f2 - ((float) Math.sqrt(((1.0f - nextFloat) * f4) * (f2 - f3)));
    }

    /* renamed from: h */
    public static int m60374h(float f) {
        double d;
        Double.isNaN(f);
        return ((int) (d + f10346s)) - 16384;
    }

    /* renamed from: j */
    public static int m60372j(float f) {
        double d = f;
        Double.isNaN(d);
        return 16384 - ((int) (f10346s - d));
    }

    /* renamed from: k */
    public static int m60371k(float f) {
        double d = f;
        Double.isNaN(d);
        return (int) (d + f10347t);
    }

    /* renamed from: l */
    public static int m60370l(float f) {
        double d;
        Double.isNaN(f);
        return ((int) (d + f10349v)) - 16384;
    }

    /* renamed from: n */
    public static boolean m60368n(float f) {
        return Math.abs(f) <= 1.0E-6f;
    }

    /* renamed from: d */
    public static boolean m60383d(float f, float f2) {
        return Math.abs(f) <= f2;
    }

    /* renamed from: e */
    public static boolean m60380e(float f, float f2) {
        return Math.abs(f - f2) <= 1.0E-6f;
    }

    /* renamed from: f */
    public static boolean m60376f(float f, float f2, float f3) {
        return Math.abs(f - f2) <= f3;
    }

    /* renamed from: f */
    public static float m60377f(float f, float f2) {
        return (float) (Math.log(f2) / Math.log(f));
    }

    /* renamed from: o */
    public static float m60367o(float f) {
        return m60377f(2.0f, f);
    }
}
