package com.google.android.exoplayer2.util;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class IntArrayQueue {

    /* renamed from: a */
    public int f19468a = 0;

    /* renamed from: b */
    public int f19469b = -1;

    /* renamed from: c */
    public int f19470c = 0;

    /* renamed from: d */
    public int[] f19471d = new int[16];

    /* renamed from: e */
    public int f19472e = this.f19471d.length - 1;

    /* renamed from: a */
    public void m25619a(int i) {
        if (this.f19470c == this.f19471d.length) {
            m25618b();
        }
        this.f19469b = (this.f19469b + 1) & this.f19472e;
        this.f19471d[this.f19469b] = i;
        this.f19470c++;
    }

    /* renamed from: b */
    public final void m25618b() {
        int[] iArr = this.f19471d;
        int length = iArr.length << 1;
        if (length >= 0) {
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i = this.f19468a;
            int i2 = length2 - i;
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f19471d, 0, iArr2, i2, i);
            this.f19468a = 0;
            this.f19469b = this.f19470c - 1;
            this.f19471d = iArr2;
            this.f19472e = this.f19471d.length - 1;
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: c */
    public boolean m25617c() {
        return this.f19470c == 0;
    }

    /* renamed from: d */
    public int m25616d() {
        int i = this.f19470c;
        if (i != 0) {
            int[] iArr = this.f19471d;
            int i2 = this.f19468a;
            int i3 = iArr[i2];
            this.f19468a = (i2 + 1) & this.f19472e;
            this.f19470c = i - 1;
            return i3;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    public void m25620a() {
        this.f19468a = 0;
        this.f19469b = -1;
        this.f19470c = 0;
    }
}
