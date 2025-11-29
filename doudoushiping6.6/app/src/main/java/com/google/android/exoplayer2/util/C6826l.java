package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.l */
/* loaded from: classes4.dex */
public final class C6826l {

    /* renamed from: a */
    private static final int f22531a = 32;

    /* renamed from: b */
    private int f22532b;

    /* renamed from: c */
    private long[] f22533c;

    public C6826l() {
        this(32);
    }

    public C6826l(int i) {
        this.f22533c = new long[i];
    }

    /* renamed from: a */
    public void m47659a(long j) {
        int i = this.f22532b;
        long[] jArr = this.f22533c;
        if (i == jArr.length) {
            this.f22533c = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f22533c;
        int i2 = this.f22532b;
        this.f22532b = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: a */
    public long m47660a(int i) {
        if (i >= 0 && i < this.f22532b) {
            return this.f22533c[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f22532b);
    }

    /* renamed from: a */
    public int m47661a() {
        return this.f22532b;
    }

    /* renamed from: b */
    public long[] m47658b() {
        return Arrays.copyOf(this.f22533c, this.f22532b);
    }
}
