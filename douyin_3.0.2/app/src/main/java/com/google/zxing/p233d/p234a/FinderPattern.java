package com.google.zxing.p233d.p234a;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.d.a.c */
/* loaded from: classes.dex */
public final class FinderPattern {

    /* renamed from: a */
    private final int f24024a;

    /* renamed from: b */
    private final int[] f24025b;

    /* renamed from: c */
    private final ResultPoint[] f24026c;

    public FinderPattern(int i, int[] iArr, int i2, int i3, int i4) {
        this.f24024a = i;
        this.f24025b = iArr;
        float f = i4;
        this.f24026c = new ResultPoint[]{new ResultPoint(i2, f), new ResultPoint(i3, f)};
    }

    /* renamed from: a */
    public int m12911a() {
        return this.f24024a;
    }

    /* renamed from: b */
    public int[] m12910b() {
        return this.f24025b;
    }

    /* renamed from: c */
    public ResultPoint[] m12909c() {
        return this.f24026c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof FinderPattern) && this.f24024a == ((FinderPattern) obj).f24024a;
    }

    public int hashCode() {
        return this.f24024a;
    }
}
