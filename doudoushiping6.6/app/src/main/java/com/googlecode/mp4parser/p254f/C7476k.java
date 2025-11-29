package com.googlecode.mp4parser.p254f;

/* renamed from: com.googlecode.mp4parser.f.k */
/* loaded from: classes4.dex */
public class C7476k {
    /* renamed from: a */
    public static long m45112a(long j, long j2) {
        while (true) {
            long j3 = j;
            j = j2;
            if (j <= 0) {
                return j3;
            }
            j2 = j3 % j;
        }
    }

    /* renamed from: a */
    public static int m45113a(int i, int i2) {
        while (true) {
            int i3 = i2;
            int i4 = i;
            i = i3;
            if (i <= 0) {
                return i4;
            }
            i2 = i4 % i;
        }
    }

    /* renamed from: b */
    public static long m45110b(long j, long j2) {
        return j * (j2 / m45112a(j, j2));
    }

    /* renamed from: b */
    public static int m45111b(int i, int i2) {
        return i * (i2 / m45113a(i, i2));
    }
}
