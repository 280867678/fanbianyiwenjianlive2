package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class LongArray {

    /* renamed from: a */
    public int f19486a;

    /* renamed from: b */
    public long[] f19487b;

    public LongArray() {
        this(32);
    }

    /* renamed from: a */
    public void m25589a(long j) {
        int i = this.f19486a;
        long[] jArr = this.f19487b;
        if (i == jArr.length) {
            this.f19487b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f19487b;
        int i2 = this.f19486a;
        this.f19486a = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: b */
    public long[] m25588b() {
        return Arrays.copyOf(this.f19487b, this.f19486a);
    }

    public LongArray(int i) {
        this.f19487b = new long[i];
    }

    /* renamed from: a */
    public long m25590a(int i) {
        if (i >= 0 && i < this.f19486a) {
            return this.f19487b[i];
        }
        int i2 = this.f19486a;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Invalid index ");
        sb.append(i);
        sb.append(", size is ");
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* renamed from: a */
    public int m25591a() {
        return this.f19486a;
    }
}
