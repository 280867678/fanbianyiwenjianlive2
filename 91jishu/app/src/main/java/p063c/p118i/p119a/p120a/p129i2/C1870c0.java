package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.c0 */
/* loaded from: classes.dex */
public final class C1870c0 {

    /* renamed from: a */
    private final byte[] f8001a;

    /* renamed from: b */
    private final int f8002b;

    /* renamed from: c */
    private int f8003c;

    /* renamed from: d */
    private int f8004d;

    public C1870c0(byte[] bArr) {
        this.f8001a = bArr;
        this.f8002b = bArr.length;
    }

    /* renamed from: a */
    private void m19545a() {
        int i;
        int i2 = this.f8003c;
        C2445f.m17559f(i2 >= 0 && (i2 < (i = this.f8002b) || (i2 == i && this.f8004d == 0)));
    }

    /* renamed from: b */
    public int m19544b() {
        return (this.f8003c * 8) + this.f8004d;
    }

    /* renamed from: c */
    public boolean m19543c() {
        boolean z = (((this.f8001a[this.f8003c] & 255) >> this.f8004d) & 1) == 1;
        m19541e(1);
        return z;
    }

    /* renamed from: d */
    public int m19542d(int i) {
        int i2 = this.f8003c;
        int min = Math.min(i, 8 - this.f8004d);
        int i3 = i2 + 1;
        int i4 = ((this.f8001a[i2] & 255) >> this.f8004d) & (255 >> (8 - min));
        while (min < i) {
            i4 |= (this.f8001a[i3] & 255) << min;
            min += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m19541e(i);
        return i5;
    }

    /* renamed from: e */
    public void m19541e(int i) {
        int i2 = i / 8;
        int i3 = this.f8003c + i2;
        this.f8003c = i3;
        int i4 = this.f8004d + (i - (i2 * 8));
        this.f8004d = i4;
        if (i4 > 7) {
            this.f8003c = i3 + 1;
            this.f8004d = i4 - 8;
        }
        m19545a();
    }
}
