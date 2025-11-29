package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* compiled from: LongArray.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: c  reason: collision with root package name */
    private static final int f5658c = 32;

    /* renamed from: a  reason: collision with root package name */
    private int f5659a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f5660b;

    public l() {
        this(32);
    }

    public void a(long j) {
        int i = this.f5659a;
        long[] jArr = this.f5660b;
        if (i == jArr.length) {
            this.f5660b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f5660b;
        int i2 = this.f5659a;
        this.f5659a = i2 + 1;
        jArr2[i2] = j;
    }

    public long[] b() {
        return Arrays.copyOf(this.f5660b, this.f5659a);
    }

    public l(int i) {
        this.f5660b = new long[i];
    }

    public long a(int i) {
        if (i >= 0 && i < this.f5659a) {
            return this.f5660b[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f5659a);
    }

    public int a() {
        return this.f5659a;
    }
}
