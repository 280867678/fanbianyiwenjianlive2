package p067e.p170j.p222b.p244u.p246d;

import p067e.p170j.p222b.ResultPoint;

/* compiled from: FinderPattern.java */
/* renamed from: e.j.b.u.d.d */
/* loaded from: classes.dex */
public final class C4694d extends ResultPoint {

    /* renamed from: c */
    public final float f17012c;

    /* renamed from: d */
    public final int f17013d;

    public C4694d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    /* renamed from: a */
    public boolean m5210a(float f, float f2, float f3) {
        if (Math.abs(f2 - m5904b()) > f || Math.abs(f3 - m5908a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f17012c);
        return abs <= 1.0f || abs <= this.f17012c;
    }

    /* renamed from: b */
    public C4694d m5209b(float f, float f2, float f3) {
        int i = this.f17013d;
        int i2 = i + 1;
        float a = (i * m5908a()) + f2;
        float f4 = i2;
        return new C4694d(a / f4, ((this.f17013d * m5904b()) + f) / f4, ((this.f17013d * this.f17012c) + f3) / f4, i2);
    }

    /* renamed from: c */
    public int m5208c() {
        return this.f17013d;
    }

    /* renamed from: d */
    public float m5207d() {
        return this.f17012c;
    }

    public C4694d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f17012c = f3;
        this.f17013d = i;
    }
}
