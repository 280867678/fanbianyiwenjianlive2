package p063c.p120j.p184b.p188d;

import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.d.d */
/* loaded from: classes.dex */
public final class C2790d {
    /* renamed from: a */
    public static int m17104a(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m17103b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: c */
    public static long m17102c(long... jArr) {
        C2669g.m17398d(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            if (jArr[i] > j) {
                j = jArr[i];
            }
        }
        return j;
    }
}
