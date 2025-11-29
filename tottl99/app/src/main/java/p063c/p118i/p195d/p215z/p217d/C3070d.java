package p063c.p118i.p195d.p215z.p217d;

import p063c.p118i.p195d.C2929q;

/* renamed from: c.i.d.z.d.d */
/* loaded from: classes.dex */
public final class C3070d extends C2929q {

    /* renamed from: c */
    private final float f12816c;

    /* renamed from: d */
    private final int f12817d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3070d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private C3070d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f12816c = f3;
        this.f12817d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean mo10478f(float f, float f2, float f3) {
        if (Math.abs(f2 - mo10151d()) > f || Math.abs(f3 - mo10150c()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f12816c);
        return abs <= 1.0f || abs <= this.f12816c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3070d mo10479g(float f, float f2, float f3) {
        int i = this.f12817d;
        int i2 = i + 1;
        float mo10150c = (i * mo10150c()) + f2;
        float f4 = i2;
        return new C3070d(mo10150c / f4, ((this.f12817d * mo10151d()) + f) / f4, ((this.f12817d * this.f12816c) + f3) / f4, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int mo10480h() {
        return this.f12817d;
    }

    /* renamed from: i */
    public float mo10481i() {
        return this.f12816c;
    }
}
