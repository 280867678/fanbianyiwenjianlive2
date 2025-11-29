package com.google.zxing.p253d.p254a;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.d.a.c */
/* loaded from: classes2.dex */
public final class FinderPattern {

    /* renamed from: a */
    private final int f26050a;

    /* renamed from: b */
    private final int[] f26051b;

    /* renamed from: c */
    private final ResultPoint[] f26052c;

    public FinderPattern(int i, int[] iArr, int i2, int i3, int i4) {
        this.f26050a = i;
        this.f26051b = iArr;
        float f = i4;
        this.f26052c = new ResultPoint[]{new ResultPoint(i2, f), new ResultPoint(i3, f)};
    }

    /* renamed from: a */
    public int m15496a() {
        return this.f26050a;
    }

    /* renamed from: b */
    public int[] m15495b() {
        return this.f26051b;
    }

    /* renamed from: c */
    public ResultPoint[] m15494c() {
        return this.f26052c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof FinderPattern) && this.f26050a == ((FinderPattern) obj).f26050a;
    }

    public int hashCode() {
        return this.f26050a;
    }
}
