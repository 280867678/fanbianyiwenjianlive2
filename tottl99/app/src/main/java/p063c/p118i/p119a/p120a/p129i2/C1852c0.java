package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.c0 */
/* loaded from: classes.dex */
public final class C1852c0 {

    /* renamed from: a */
    private final byte[] f7995a;

    /* renamed from: b */
    private final int f7996b;

    /* renamed from: c */
    private int f7997c;

    /* renamed from: d */
    private int f7998d;

    public C1852c0(byte[] bArr) {
        this.f7995a = bArr;
        this.f7996b = bArr.length;
    }

    /* renamed from: a */
    private void m8886a() {
        int i;
        int i2 = this.f7997c;
        C2427f.m11767f(i2 >= 0 && (i2 < (i = this.f7996b) || (i2 == i && this.f7998d == 0)));
    }

    /* renamed from: b */
    public int mo7630b() {
        return (this.f7997c * 8) + this.f7998d;
    }

    /* renamed from: c */
    public boolean mo7631c() {
        boolean z = (((this.f7995a[this.f7997c] & 255) >> this.f7998d) & 1) == 1;
        mo7633e(1);
        return z;
    }

    /* renamed from: d */
    public int mo7632d(int i) {
        int i2 = this.f7997c;
        int min = Math.min(i, 8 - this.f7998d);
        int i3 = i2 + 1;
        int i4 = ((this.f7995a[i2] & 255) >> this.f7998d) & (255 >> (8 - min));
        while (min < i) {
            i4 |= (this.f7995a[i3] & 255) << min;
            min += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        mo7633e(i);
        return i5;
    }

    /* renamed from: e */
    public void mo7633e(int i) {
        int i2 = i / 8;
        int i3 = this.f7997c + i2;
        this.f7997c = i3;
        int i4 = this.f7998d + (i - (i2 * 8));
        this.f7998d = i4;
        if (i4 > 7) {
            this.f7997c = i3 + 1;
            this.f7998d = i4 - 8;
        }
        m8886a();
    }
}
