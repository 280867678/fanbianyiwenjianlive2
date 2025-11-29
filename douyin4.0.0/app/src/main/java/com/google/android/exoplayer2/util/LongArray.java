package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.l */
/* loaded from: classes.dex */
public final class LongArray {

    /* renamed from: a */
    private static final int f20412a = 32;

    /* renamed from: b */
    private int f20413b;

    /* renamed from: c */
    private long[] f20414c;

    public LongArray() {
        this(32);
    }

    public LongArray(int i) {
        this.f20414c = new long[i];
    }

    /* renamed from: a */
    public void m22836a(long j) {
        int i = this.f20413b;
        long[] jArr = this.f20414c;
        if (i == jArr.length) {
            this.f20414c = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f20414c;
        int i2 = this.f20413b;
        this.f20413b = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: a */
    public long m22837a(int i) {
        if (i >= 0 && i < this.f20413b) {
            return this.f20414c[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f20413b);
    }

    /* renamed from: a */
    public int m22838a() {
        return this.f20413b;
    }

    /* renamed from: b */
    public long[] m22835b() {
        return Arrays.copyOf(this.f20414c, this.f20413b);
    }
}
