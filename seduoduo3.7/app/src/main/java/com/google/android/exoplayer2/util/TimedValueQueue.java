package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TimedValueQueue<V> {

    /* renamed from: a */
    public long[] f19569a;

    /* renamed from: b */
    public V[] f19570b;

    /* renamed from: c */
    public int f19571c;

    /* renamed from: d */
    public int f19572d;

    public TimedValueQueue() {
        this(10);
    }

    /* renamed from: a */
    public synchronized void m25392a(long j, V v) {
        m25393a(j);
        m25390b();
        m25388b(j, v);
    }

    @Nullable
    /* renamed from: b */
    public synchronized V m25389b(long j) {
        return m25391a(j, false);
    }

    @Nullable
    /* renamed from: c */
    public synchronized V m25387c() {
        return this.f19572d == 0 ? null : m25385d();
    }

    @Nullable
    /* renamed from: d */
    public final V m25385d() {
        Assertions.m25710b(this.f19572d > 0);
        V[] vArr = this.f19570b;
        int i = this.f19571c;
        V v = vArr[i];
        vArr[i] = null;
        this.f19571c = (i + 1) % vArr.length;
        this.f19572d--;
        return v;
    }

    /* renamed from: e */
    public synchronized int m25384e() {
        return this.f19572d;
    }

    public TimedValueQueue(int i) {
        this.f19569a = new long[i];
        this.f19570b = (V[]) m25394a(i);
    }

    /* renamed from: b */
    public final void m25390b() {
        int length = this.f19570b.length;
        if (this.f19572d >= length) {
            int i = length * 2;
            long[] jArr = new long[i];
            V[] vArr = (V[]) m25394a(i);
            int i2 = this.f19571c;
            int i3 = length - i2;
            System.arraycopy(this.f19569a, i2, jArr, 0, i3);
            System.arraycopy(this.f19570b, this.f19571c, vArr, 0, i3);
            int i4 = this.f19571c;
            if (i4 > 0) {
                System.arraycopy(this.f19569a, 0, jArr, i3, i4);
                System.arraycopy(this.f19570b, 0, vArr, i3, this.f19571c);
            }
            this.f19569a = jArr;
            this.f19570b = vArr;
            this.f19571c = 0;
        }
    }

    @Nullable
    /* renamed from: c */
    public synchronized V m25386c(long j) {
        return m25391a(j, true);
    }

    /* renamed from: a */
    public synchronized void m25395a() {
        this.f19571c = 0;
        this.f19572d = 0;
        Arrays.fill(this.f19570b, (Object) null);
    }

    @Nullable
    /* renamed from: a */
    public final V m25391a(long j, boolean z) {
        V v = null;
        long j2 = Long.MAX_VALUE;
        while (this.f19572d > 0) {
            long j3 = j - this.f19569a[this.f19571c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            v = m25385d();
            j2 = j3;
        }
        return v;
    }

    /* renamed from: a */
    public final void m25393a(long j) {
        int i = this.f19572d;
        if (i > 0) {
            if (j <= this.f19569a[((this.f19571c + i) - 1) % this.f19570b.length]) {
                m25395a();
            }
        }
    }

    /* renamed from: b */
    public final void m25388b(long j, V v) {
        int i = this.f19571c;
        int i2 = this.f19572d;
        V[] vArr = this.f19570b;
        int length = (i + i2) % vArr.length;
        this.f19569a[length] = j;
        vArr[length] = v;
        this.f19572d = i2 + 1;
    }

    /* renamed from: a */
    public static <V> V[] m25394a(int i) {
        return (V[]) new Object[i];
    }
}
