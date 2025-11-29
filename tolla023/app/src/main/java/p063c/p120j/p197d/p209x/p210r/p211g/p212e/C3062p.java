package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.C2961g;

/* renamed from: c.j.d.x.r.g.e.p */
/* loaded from: classes.dex */
final class C3062p extends AbstractC3063q {

    /* renamed from: b */
    private final int f12736b;

    /* renamed from: c */
    private final int f12737c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3062p(int i, int i2, int i3) {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw C2961g.m16765a();
        }
        this.f12736b = i2;
        this.f12737c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m16394b() {
        return this.f12736b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16393c() {
        return this.f12737c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m16392d() {
        return this.f12736b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m16391e() {
        return this.f12737c == 10;
    }
}
