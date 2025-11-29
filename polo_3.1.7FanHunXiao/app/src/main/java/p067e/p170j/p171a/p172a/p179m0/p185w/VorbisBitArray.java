package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.flurry.android.Constants;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.m0.w.j */
/* loaded from: classes.dex */
public final class VorbisBitArray {

    /* renamed from: a */
    public final byte[] f14440a;

    /* renamed from: b */
    public final int f14441b;

    /* renamed from: c */
    public int f14442c;

    /* renamed from: d */
    public int f14443d;

    public VorbisBitArray(byte[] bArr) {
        this.f14440a = bArr;
        this.f14441b = bArr.length;
    }

    /* renamed from: a */
    public int m8003a(int i) {
        int i2 = this.f14442c;
        int min = Math.min(i, 8 - this.f14443d);
        int i3 = i2 + 1;
        int i4 = ((this.f14440a[i2] & Constants.UNKNOWN) >> this.f14443d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f14440a[i3] & Constants.UNKNOWN) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m8001b(i);
        return i5;
    }

    /* renamed from: b */
    public void m8001b(int i) {
        int i2 = i / 8;
        this.f14442c += i2;
        this.f14443d += i - (i2 * 8);
        int i3 = this.f14443d;
        if (i3 > 7) {
            this.f14442c++;
            this.f14443d = i3 - 8;
        }
        m8004a();
    }

    /* renamed from: c */
    public boolean m8000c() {
        boolean z = (((this.f14440a[this.f14442c] & Constants.UNKNOWN) >> this.f14443d) & 1) == 1;
        m8001b(1);
        return z;
    }

    /* renamed from: a */
    public final void m8004a() {
        int i;
        int i2 = this.f14442c;
        Assertions.m6341b(i2 >= 0 && (i2 < (i = this.f14441b) || (i2 == i && this.f14443d == 0)));
    }

    /* renamed from: b */
    public int m8002b() {
        return (this.f14442c * 8) + this.f14443d;
    }
}
