package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public final class VorbisBitArray {

    /* renamed from: a */
    public final byte[] f15100a;

    /* renamed from: b */
    public final int f15101b;

    /* renamed from: c */
    public int f15102c;

    /* renamed from: d */
    public int f15103d;

    public VorbisBitArray(byte[] bArr) {
        this.f15100a = bArr;
        this.f15101b = bArr.length;
    }

    /* renamed from: a */
    public int m29312a(int i) {
        int i2 = this.f15102c;
        int min = Math.min(i, 8 - this.f15103d);
        int i3 = i2 + 1;
        int i4 = ((this.f15100a[i2] & 255) >> this.f15103d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f15100a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m29310b(i);
        return i5;
    }

    /* renamed from: b */
    public void m29310b(int i) {
        int i2 = i / 8;
        this.f15102c += i2;
        this.f15103d += i - (i2 * 8);
        int i3 = this.f15103d;
        if (i3 > 7) {
            this.f15102c++;
            this.f15103d = i3 - 8;
        }
        m29313a();
    }

    /* renamed from: c */
    public boolean m29309c() {
        boolean z = (((this.f15100a[this.f15102c] & 255) >> this.f15103d) & 1) == 1;
        m29310b(1);
        return z;
    }

    /* renamed from: a */
    public final void m29313a() {
        int i;
        int i2 = this.f15102c;
        Assertions.m25710b(i2 >= 0 && (i2 < (i = this.f15101b) || (i2 == i && this.f15103d == 0)));
    }

    /* renamed from: b */
    public int m29311b() {
        return (this.f15102c * 8) + this.f15103d;
    }
}
