package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.ds */
/* loaded from: classes.dex */
public class EarClippingTriangulator {

    /* renamed from: b */
    private short[] f9358b;

    /* renamed from: c */
    private double[] f9359c;

    /* renamed from: d */
    private int f9360d;

    /* renamed from: a */
    private final ShortArray f9357a = new ShortArray();

    /* renamed from: e */
    private final IntArray f9361e = new IntArray();

    /* renamed from: f */
    private final ShortArray f9362f = new ShortArray();

    /* renamed from: a */
    public ShortArray m15560a(double[] dArr) {
        return m15559a(dArr, 0, dArr.length);
    }

    /* renamed from: a */
    public ShortArray m15559a(double[] dArr, int i, int i2) {
        this.f9359c = dArr;
        int i3 = i2 / 2;
        this.f9360d = i3;
        int i4 = i / 2;
        ShortArray ejVar = this.f9357a;
        ejVar.m15460a();
        ejVar.m15456c(i3);
        ejVar.f9439b = i3;
        short[] sArr = ejVar.f9438a;
        this.f9358b = sArr;
        int i5 = i3 - 1;
        for (int i6 = 0; i6 < i3; i6++) {
            sArr[i6] = (short) ((i4 + i5) - i6);
        }
        IntArray dyVar = this.f9361e;
        dyVar.m15530a();
        dyVar.m15527c(i3);
        for (int i7 = 0; i7 < i3; i7++) {
            dyVar.m15529a(m15561a(i7));
        }
        ShortArray ejVar2 = this.f9362f;
        ejVar2.m15460a();
        ejVar2.m15456c(Math.max(0, i3 - 2) * 3);
        m15563a();
        return ejVar2;
    }

    /* renamed from: a */
    private void m15563a() {
        int i;
        int[] iArr = this.f9361e.f9381a;
        while (true) {
            i = this.f9360d;
            if (i <= 3) {
                break;
            }
            int b = m15558b();
            m15556c(b);
            int d = m15555d(b);
            if (b == this.f9360d) {
                b = 0;
            }
            iArr[d] = m15561a(d);
            iArr[b] = m15561a(b);
        }
        if (i == 3) {
            ShortArray ejVar = this.f9362f;
            short[] sArr = this.f9358b;
            ejVar.m15458a(sArr[0]);
            ejVar.m15458a(sArr[1]);
            ejVar.m15458a(sArr[2]);
        }
    }

    /* renamed from: a */
    private int m15561a(int i) {
        short[] sArr = this.f9358b;
        int i2 = sArr[m15555d(i)] * 2;
        int i3 = sArr[i] * 2;
        int i4 = sArr[m15554e(i)] * 2;
        double[] dArr = this.f9359c;
        return m15562a(dArr[i2], dArr[i2 + 1], dArr[i3], dArr[i3 + 1], dArr[i4], dArr[i4 + 1]);
    }

    /* renamed from: b */
    private int m15558b() {
        int i = this.f9360d;
        for (int i2 = 0; i2 < i; i2++) {
            if (m15557b(i2)) {
                return i2;
            }
        }
        int[] iArr = this.f9361e.f9381a;
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] != -1) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: b */
    private boolean m15557b(int i) {
        int[] iArr = this.f9361e.f9381a;
        if (iArr[i] == -1) {
            return false;
        }
        int d = m15555d(i);
        int e = m15554e(i);
        short[] sArr = this.f9358b;
        int i2 = sArr[d] * 2;
        int i3 = sArr[i] * 2;
        int i4 = sArr[e] * 2;
        double[] dArr = this.f9359c;
        double d2 = dArr[i2];
        int i5 = 1;
        double d3 = dArr[i2 + 1];
        double d4 = dArr[i3];
        double d5 = dArr[i3 + 1];
        double d6 = dArr[i4];
        double d7 = dArr[i4 + 1];
        int e2 = m15554e(e);
        while (e2 != d) {
            if (iArr[e2] != i5) {
                int i6 = sArr[e2] * 2;
                double d8 = dArr[i6];
                double d9 = dArr[i6 + i5];
                if (m15562a(d6, d7, d2, d3, d8, d9) >= 0 && m15562a(d2, d3, d4, d5, d8, d9) >= 0 && m15562a(d4, d5, d6, d7, d8, d9) >= 0) {
                    return false;
                }
            }
            e2 = m15554e(e2);
            i5 = 1;
        }
        return true;
    }

    /* renamed from: c */
    private void m15556c(int i) {
        short[] sArr = this.f9358b;
        ShortArray ejVar = this.f9362f;
        ejVar.m15458a(sArr[m15555d(i)]);
        ejVar.m15458a(sArr[i]);
        ejVar.m15458a(sArr[m15554e(i)]);
        this.f9357a.m15457b(i);
        this.f9361e.m15528b(i);
        this.f9360d--;
    }

    /* renamed from: d */
    private int m15555d(int i) {
        if (i == 0) {
            i = this.f9360d;
        }
        return i - 1;
    }

    /* renamed from: e */
    private int m15554e(int i) {
        return (i + 1) % this.f9360d;
    }

    /* renamed from: a */
    private static int m15562a(double d, double d2, double d3, double d4, double d5, double d6) {
        return (int) Math.signum((d * (d6 - d4)) + (d3 * (d2 - d6)) + (d5 * (d4 - d2)));
    }
}
