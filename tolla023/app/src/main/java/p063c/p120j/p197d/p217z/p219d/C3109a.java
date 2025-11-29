package p063c.p120j.p197d.p217z.p219d;

import p063c.p120j.p197d.C2971q;

/* renamed from: c.j.d.z.d.a */
/* loaded from: classes.dex */
public final class C3109a extends C2971q {

    /* renamed from: c */
    private final float f12838c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3109a(float f, float f2, float f3) {
        super(f, f2);
        this.f12838c = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m16177f(float f, float f2, float f3) {
        if (Math.abs(f2 - m16741d()) > f || Math.abs(f3 - m16742c()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f12838c);
        return abs <= 1.0f || abs <= this.f12838c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3109a m16176g(float f, float f2, float f3) {
        return new C3109a((m16742c() + f2) / 2.0f, (m16741d() + f) / 2.0f, (this.f12838c + f3) / 2.0f);
    }
}
