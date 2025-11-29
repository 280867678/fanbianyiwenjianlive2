package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.c0 */
/* loaded from: classes.dex */
public final class C1894c0 {

    /* renamed from: a */
    private final byte[] f8029a;

    /* renamed from: b */
    private final int f8030b;

    /* renamed from: c */
    private int f8031c;

    /* renamed from: d */
    private int f8032d;

    public C1894c0(byte[] bArr) {
        this.f8029a = bArr;
        this.f8030b = bArr.length;
    }

    /* renamed from: a */
    private void m20552a() {
        int i;
        int i2 = this.f8031c;
        C2469f.m18566f(i2 >= 0 && (i2 < (i = this.f8030b) || (i2 == i && this.f8032d == 0)));
    }

    /* renamed from: b */
    public int m20551b() {
        return (this.f8031c * 8) + this.f8032d;
    }

    /* renamed from: c */
    public boolean m20550c() {
        boolean z = (((this.f8029a[this.f8031c] & 255) >> this.f8032d) & 1) == 1;
        m20548e(1);
        return z;
    }

    /* renamed from: d */
    public int m20549d(int i) {
        int i2 = this.f8031c;
        int min = Math.min(i, 8 - this.f8032d);
        int i3 = i2 + 1;
        int i4 = ((this.f8029a[i2] & 255) >> this.f8032d) & (255 >> (8 - min));
        while (min < i) {
            i4 |= (this.f8029a[i3] & 255) << min;
            min += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m20548e(i);
        return i5;
    }

    /* renamed from: e */
    public void m20548e(int i) {
        int i2 = i / 8;
        int i3 = this.f8031c + i2;
        this.f8031c = i3;
        int i4 = this.f8032d + (i - (i2 * 8));
        this.f8032d = i4;
        if (i4 > 7) {
            this.f8031c = i3 + 1;
            this.f8032d = i4 - 8;
        }
        m20552a();
    }
}
