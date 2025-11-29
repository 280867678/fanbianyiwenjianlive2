package p067e.p170j.p222b.p235s.p236b0;

import p067e.p170j.p222b.ResultPoint;

/* renamed from: e.j.b.s.b0.c */
/* loaded from: classes.dex */
public final class FinderPattern {

    /* renamed from: a */
    public final int f16803a;

    /* renamed from: b */
    public final int[] f16804b;

    /* renamed from: c */
    public final ResultPoint[] f16805c;

    public FinderPattern(int i, int[] iArr, int i2, int i3, int i4) {
        this.f16803a = i;
        this.f16804b = iArr;
        float f = i4;
        this.f16805c = new ResultPoint[]{new ResultPoint(i2, f), new ResultPoint(i3, f)};
    }

    /* renamed from: a */
    public ResultPoint[] m5599a() {
        return this.f16805c;
    }

    /* renamed from: b */
    public int[] m5598b() {
        return this.f16804b;
    }

    /* renamed from: c */
    public int m5597c() {
        return this.f16803a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof FinderPattern) && this.f16803a == ((FinderPattern) obj).f16803a;
    }

    public int hashCode() {
        return this.f16803a;
    }
}
