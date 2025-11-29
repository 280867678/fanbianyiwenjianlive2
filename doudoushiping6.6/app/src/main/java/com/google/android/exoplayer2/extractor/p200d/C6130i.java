package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.extractor.d.i */
/* loaded from: classes4.dex */
final class C6130i {

    /* renamed from: a */
    private final byte[] f18408a;

    /* renamed from: b */
    private final int f18409b;

    /* renamed from: c */
    private int f18410c;

    /* renamed from: d */
    private int f18411d;

    public C6130i(byte[] bArr) {
        this.f18408a = bArr;
        this.f18409b = bArr.length;
    }

    /* renamed from: a */
    public void m50479a() {
        this.f18410c = 0;
        this.f18411d = 0;
    }

    /* renamed from: b */
    public boolean m50477b() {
        boolean z = (((this.f18408a[this.f18410c] & 255) >> this.f18411d) & 1) == 1;
        m50476b(1);
        return z;
    }

    /* renamed from: a */
    public int m50478a(int i) {
        int i2 = this.f18410c;
        int min = Math.min(i, 8 - this.f18411d);
        int i3 = i2 + 1;
        int i4 = ((this.f18408a[i2] & 255) >> this.f18411d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f18408a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m50476b(i);
        return i5;
    }

    /* renamed from: b */
    public void m50476b(int i) {
        int i2 = i / 8;
        this.f18410c += i2;
        this.f18411d += i - (i2 * 8);
        int i3 = this.f18411d;
        if (i3 > 7) {
            this.f18410c++;
            this.f18411d = i3 - 8;
        }
        m50472e();
    }

    /* renamed from: c */
    public int m50475c() {
        return (this.f18410c * 8) + this.f18411d;
    }

    /* renamed from: c */
    public void m50474c(int i) {
        this.f18410c = i / 8;
        this.f18411d = i - (this.f18410c * 8);
        m50472e();
    }

    /* renamed from: d */
    public int m50473d() {
        return ((this.f18409b - this.f18410c) * 8) - this.f18411d;
    }

    /* renamed from: e */
    private void m50472e() {
        int i;
        int i2 = this.f18410c;
        C6808a.m47822b(i2 >= 0 && (i2 < (i = this.f18409b) || (i2 == i && this.f18411d == 0)));
    }
}
