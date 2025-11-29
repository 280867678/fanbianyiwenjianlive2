package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.l */
/* loaded from: classes.dex */
public final class LongArray {

    /* renamed from: a */
    private static final int f18386a = 32;

    /* renamed from: b */
    private int f18387b;

    /* renamed from: c */
    private long[] f18388c;

    public LongArray() {
        this(32);
    }

    public LongArray(int i) {
        this.f18388c = new long[i];
    }

    /* renamed from: a */
    public void m20251a(long j) {
        int i = this.f18387b;
        long[] jArr = this.f18388c;
        if (i == jArr.length) {
            this.f18388c = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f18388c;
        int i2 = this.f18387b;
        this.f18387b = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: a */
    public long m20252a(int i) {
        if (i >= 0 && i < this.f18387b) {
            return this.f18388c[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f18387b);
    }

    /* renamed from: a */
    public int m20253a() {
        return this.f18387b;
    }

    /* renamed from: b */
    public long[] m20250b() {
        return Arrays.copyOf(this.f18388c, this.f18387b);
    }
}
