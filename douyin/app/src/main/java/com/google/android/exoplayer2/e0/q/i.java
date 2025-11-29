package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.util.a;

/* compiled from: VorbisBitArray.java */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f4670a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4671b;

    /* renamed from: c  reason: collision with root package name */
    private int f4672c;

    /* renamed from: d  reason: collision with root package name */
    private int f4673d;

    public i(byte[] bArr) {
        this.f4670a = bArr;
        this.f4671b = bArr.length;
    }

    private void e() {
        int i;
        int i2 = this.f4672c;
        a.b(i2 >= 0 && (i2 < (i = this.f4671b) || (i2 == i && this.f4673d == 0)));
    }

    public int a(int i) {
        int i2 = this.f4672c;
        int min = Math.min(i, 8 - this.f4673d);
        int i3 = i2 + 1;
        int i4 = ((this.f4670a[i2] & 255) >> this.f4673d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f4670a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        c(i);
        return i5;
    }

    public int b() {
        return (this.f4672c * 8) + this.f4673d;
    }

    public boolean c() {
        boolean z = (((this.f4670a[this.f4672c] & 255) >> this.f4673d) & 1) == 1;
        c(1);
        return z;
    }

    public void d() {
        this.f4672c = 0;
        this.f4673d = 0;
    }

    public void b(int i) {
        this.f4672c = i / 8;
        this.f4673d = i - (this.f4672c * 8);
        e();
    }

    public void c(int i) {
        int i2 = i / 8;
        this.f4672c += i2;
        this.f4673d += i - (i2 * 8);
        int i3 = this.f4673d;
        if (i3 > 7) {
            this.f4672c++;
            this.f4673d = i3 - 8;
        }
        e();
    }

    public int a() {
        return ((this.f4671b - this.f4672c) * 8) - this.f4673d;
    }
}
