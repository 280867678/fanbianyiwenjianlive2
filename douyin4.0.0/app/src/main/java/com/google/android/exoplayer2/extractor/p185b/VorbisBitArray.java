package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.extractor.b.i */
/* loaded from: classes.dex */
final class VorbisBitArray {

    /* renamed from: a */
    private final byte[] f15962a;

    /* renamed from: b */
    private final int f15963b;

    /* renamed from: c */
    private int f15964c;

    /* renamed from: d */
    private int f15965d;

    public VorbisBitArray(byte[] bArr) {
        this.f15962a = bArr;
        this.f15963b = bArr.length;
    }

    /* renamed from: a */
    public void m25773a() {
        this.f15964c = 0;
        this.f15965d = 0;
    }

    /* renamed from: b */
    public boolean m25771b() {
        boolean z = (((this.f15962a[this.f15964c] & 255) >> this.f15965d) & 1) == 1;
        m25770b(1);
        return z;
    }

    /* renamed from: a */
    public int m25772a(int i) {
        int i2 = this.f15964c;
        int min = Math.min(i, 8 - this.f15965d);
        int i3 = i2 + 1;
        int i4 = ((this.f15962a[i2] & 255) >> this.f15965d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f15962a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m25770b(i);
        return i5;
    }

    /* renamed from: b */
    public void m25770b(int i) {
        int i2 = i / 8;
        this.f15964c += i2;
        this.f15965d += i - (i2 * 8);
        int i3 = this.f15965d;
        if (i3 > 7) {
            this.f15964c++;
            this.f15965d = i3 - 8;
        }
        m25766e();
    }

    /* renamed from: c */
    public int m25769c() {
        return (this.f15964c * 8) + this.f15965d;
    }

    /* renamed from: c */
    public void m25768c(int i) {
        this.f15964c = i / 8;
        this.f15965d = i - (this.f15964c * 8);
        m25766e();
    }

    /* renamed from: d */
    public int m25767d() {
        return ((this.f15963b - this.f15964c) * 8) - this.f15965d;
    }

    /* renamed from: e */
    private void m25766e() {
        int i;
        int i2 = this.f15964c;
        Assertions.m22985b(i2 >= 0 && (i2 < (i = this.f15963b) || (i2 == i && this.f15965d == 0)));
    }
}
