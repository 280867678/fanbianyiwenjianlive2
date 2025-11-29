package p063c.p118i.p182b.p186d;

import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.d.d */
/* loaded from: classes.dex */
public final class C2748d {
    /* renamed from: a */
    public static int m13443a(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m13444b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: c */
    public static long m13445c(long... jArr) {
        C2627g.m13057d(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            if (jArr[i] > j) {
                j = jArr[i];
            }
        }
        return j;
    }
}
