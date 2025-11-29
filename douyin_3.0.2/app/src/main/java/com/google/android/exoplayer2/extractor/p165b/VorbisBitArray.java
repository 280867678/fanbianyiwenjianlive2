package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.extractor.b.i */
/* loaded from: classes.dex */
final class VorbisBitArray {

    /* renamed from: a */
    private final byte[] f13936a;

    /* renamed from: b */
    private final int f13937b;

    /* renamed from: c */
    private int f13938c;

    /* renamed from: d */
    private int f13939d;

    public VorbisBitArray(byte[] bArr) {
        this.f13936a = bArr;
        this.f13937b = bArr.length;
    }

    /* renamed from: a */
    public void m23188a() {
        this.f13938c = 0;
        this.f13939d = 0;
    }

    /* renamed from: b */
    public boolean m23186b() {
        boolean z = (((this.f13936a[this.f13938c] & 255) >> this.f13939d) & 1) == 1;
        m23185b(1);
        return z;
    }

    /* renamed from: a */
    public int m23187a(int i) {
        int i2 = this.f13938c;
        int min = Math.min(i, 8 - this.f13939d);
        int i3 = i2 + 1;
        int i4 = ((this.f13936a[i2] & 255) >> this.f13939d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f13936a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m23185b(i);
        return i5;
    }

    /* renamed from: b */
    public void m23185b(int i) {
        int i2 = i / 8;
        this.f13938c += i2;
        this.f13939d += i - (i2 * 8);
        int i3 = this.f13939d;
        if (i3 > 7) {
            this.f13938c++;
            this.f13939d = i3 - 8;
        }
        m23181e();
    }

    /* renamed from: c */
    public int m23184c() {
        return (this.f13938c * 8) + this.f13939d;
    }

    /* renamed from: c */
    public void m23183c(int i) {
        this.f13938c = i / 8;
        this.f13939d = i - (this.f13938c * 8);
        m23181e();
    }

    /* renamed from: d */
    public int m23182d() {
        return ((this.f13937b - this.f13938c) * 8) - this.f13939d;
    }

    /* renamed from: e */
    private void m23181e() {
        int i;
        int i2 = this.f13938c;
        Assertions.m20400b(i2 >= 0 && (i2 < (i = this.f13937b) || (i2 == i && this.f13939d == 0)));
    }
}
