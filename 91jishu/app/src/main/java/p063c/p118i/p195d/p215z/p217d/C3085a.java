package p063c.p118i.p195d.p215z.p217d;

import p063c.p118i.p195d.C2947q;

/* renamed from: c.i.d.z.d.a */
/* loaded from: classes.dex */
public final class C3085a extends C2947q {

    /* renamed from: c */
    private final float f12810c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3085a(float f, float f2, float f3) {
        super(f, f2);
        this.f12810c = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m15170f(float f, float f2, float f3) {
        if (Math.abs(f2 - m15734d()) > f || Math.abs(f3 - m15735c()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f12810c);
        return abs <= 1.0f || abs <= this.f12810c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3085a m15169g(float f, float f2, float f3) {
        return new C3085a((m15735c() + f2) / 2.0f, (m15734d() + f) / 2.0f, (this.f12810c + f3) / 2.0f);
    }
}
