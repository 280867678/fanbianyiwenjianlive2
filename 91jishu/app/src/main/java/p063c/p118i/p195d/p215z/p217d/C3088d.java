package p063c.p118i.p195d.p215z.p217d;

import p063c.p118i.p195d.C2947q;

/* renamed from: c.i.d.z.d.d */
/* loaded from: classes.dex */
public final class C3088d extends C2947q {

    /* renamed from: c */
    private final float f12822c;

    /* renamed from: d */
    private final int f12823d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3088d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private C3088d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f12822c = f3;
        this.f12823d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m15153f(float f, float f2, float f3) {
        if (Math.abs(f2 - m15734d()) > f || Math.abs(f3 - m15735c()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f12822c);
        return abs <= 1.0f || abs <= this.f12822c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3088d m15152g(float f, float f2, float f3) {
        int i = this.f12823d;
        int i2 = i + 1;
        float m15735c = (i * m15735c()) + f2;
        float f4 = i2;
        return new C3088d(m15735c / f4, ((this.f12823d * m15734d()) + f) / f4, ((this.f12823d * this.f12822c) + f3) / f4, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m15151h() {
        return this.f12823d;
    }

    /* renamed from: i */
    public float m15150i() {
        return this.f12822c;
    }
}
