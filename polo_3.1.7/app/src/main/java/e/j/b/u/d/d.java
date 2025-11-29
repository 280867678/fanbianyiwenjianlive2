package e.j.b.u.d;

import e.j.b.k;

/* compiled from: FinderPattern.java */
/* loaded from: classes.dex */
public final class d extends k {

    /* renamed from: c  reason: collision with root package name */
    public final float f11368c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11369d;

    public d(float f2, float f3, float f4) {
        this(f2, f3, f4, 1);
    }

    public boolean a(float f2, float f3, float f4) {
        if (Math.abs(f3 - b()) > f2 || Math.abs(f4 - a()) > f2) {
            return false;
        }
        float abs = Math.abs(f2 - this.f11368c);
        return abs <= 1.0f || abs <= this.f11368c;
    }

    public d b(float f2, float f3, float f4) {
        int i2 = this.f11369d;
        int i3 = i2 + 1;
        float a2 = (i2 * a()) + f3;
        float f5 = i3;
        return new d(a2 / f5, ((this.f11369d * b()) + f2) / f5, ((this.f11369d * this.f11368c) + f4) / f5, i3);
    }

    public int c() {
        return this.f11369d;
    }

    public float d() {
        return this.f11368c;
    }

    public d(float f2, float f3, float f4, int i2) {
        super(f2, f3);
        this.f11368c = f4;
        this.f11369d = i2;
    }
}
