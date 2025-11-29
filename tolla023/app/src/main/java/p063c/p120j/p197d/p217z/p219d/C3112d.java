package p063c.p120j.p197d.p217z.p219d;

import p063c.p120j.p197d.C2971q;

/* renamed from: c.j.d.z.d.d */
/* loaded from: classes.dex */
public final class C3112d extends C2971q {

    /* renamed from: c */
    private final float f12850c;

    /* renamed from: d */
    private final int f12851d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3112d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private C3112d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f12850c = f3;
        this.f12851d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m16160f(float f, float f2, float f3) {
        if (Math.abs(f2 - m16741d()) > f || Math.abs(f3 - m16742c()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f12850c);
        return abs <= 1.0f || abs <= this.f12850c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3112d m16159g(float f, float f2, float f3) {
        int i = this.f12851d;
        int i2 = i + 1;
        float m16742c = (i * m16742c()) + f2;
        float f4 = i2;
        return new C3112d(m16742c / f4, ((this.f12851d * m16741d()) + f) / f4, ((this.f12851d * this.f12850c) + f3) / f4, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m16158h() {
        return this.f12851d;
    }

    /* renamed from: i */
    public float m16157i() {
        return this.f12850c;
    }
}
