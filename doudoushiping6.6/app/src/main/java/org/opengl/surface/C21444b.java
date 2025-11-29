package org.opengl.surface;

import java.math.BigInteger;

/* renamed from: org.opengl.surface.b */
/* loaded from: classes.dex */
public class C21444b {

    /* renamed from: a */
    private static BigInteger f66266a = BigInteger.ZERO.flipBit(64);

    /* renamed from: a */
    public static Object m1507a(short[] sArr) {
        return sArr;
    }

    /* renamed from: a */
    public static Object m1508a(boolean z) {
        return Boolean.valueOf(z);
    }

    /* renamed from: a */
    public static Object m1510a(int i) {
        return Integer.valueOf(i);
    }

    /* renamed from: a */
    public static Object m1509a(long j) {
        return Long.valueOf(j);
    }

    /* renamed from: b */
    public static Object m1506b(long j) {
        BigInteger valueOf = BigInteger.valueOf(j);
        return j < 0 ? valueOf.add(f66266a) : valueOf;
    }

    /* renamed from: a */
    public static Object m1511a(float f) {
        return Float.valueOf(f);
    }
}
