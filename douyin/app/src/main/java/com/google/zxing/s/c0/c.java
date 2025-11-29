package com.google.zxing.s.c0;

import com.google.zxing.l;

/* compiled from: FinderPattern.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f7566a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f7567b;

    /* renamed from: c  reason: collision with root package name */
    private final l[] f7568c;

    public c(int i, int[] iArr, int i2, int i3, int i4) {
        this.f7566a = i;
        this.f7567b = iArr;
        float f = i4;
        this.f7568c = new l[]{new l(i2, f), new l(i3, f)};
    }

    public l[] a() {
        return this.f7568c;
    }

    public int[] b() {
        return this.f7567b;
    }

    public int c() {
        return this.f7566a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f7566a == ((c) obj).f7566a;
    }

    public int hashCode() {
        return this.f7566a;
    }
}
