package e.j.b.u.d;

import e.j.b.k;

/* compiled from: AlignmentPattern.java */
/* loaded from: classes.dex */
public final class a extends k {

    /* renamed from: c  reason: collision with root package name */
    public final float f11356c;

    public a(float f2, float f3, float f4) {
        super(f2, f3);
        this.f11356c = f4;
    }

    public boolean a(float f2, float f3, float f4) {
        if (Math.abs(f3 - b()) > f2 || Math.abs(f4 - a()) > f2) {
            return false;
        }
        float abs = Math.abs(f2 - this.f11356c);
        return abs <= 1.0f || abs <= this.f11356c;
    }

    public a b(float f2, float f3, float f4) {
        return new a((a() + f3) / 2.0f, (b() + f2) / 2.0f, (this.f11356c + f4) / 2.0f);
    }
}
