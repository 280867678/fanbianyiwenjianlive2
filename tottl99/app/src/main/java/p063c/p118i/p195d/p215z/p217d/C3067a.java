package p063c.p118i.p195d.p215z.p217d;

import p063c.p118i.p195d.C2929q;

/* renamed from: c.i.d.z.d.a */
/* loaded from: classes.dex */
public final class C3067a extends C2929q {

    /* renamed from: c */
    private final float f12804c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3067a(float f, float f2, float f3) {
        super(f, f2);
        this.f12804c = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean mo10471f(float f, float f2, float f3) {
        if (Math.abs(f2 - mo10151d()) > f || Math.abs(f3 - mo10150c()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f12804c);
        return abs <= 1.0f || abs <= this.f12804c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3067a mo10472g(float f, float f2, float f3) {
        return new C3067a((mo10150c() + f2) / 2.0f, (mo10151d() + f) / 2.0f, (this.f12804c + f3) / 2.0f);
    }
}
