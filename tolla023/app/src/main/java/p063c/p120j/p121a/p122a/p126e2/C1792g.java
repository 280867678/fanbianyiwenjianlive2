package p063c.p120j.p121a.p122a.p126e2;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.e2.g */
/* loaded from: classes.dex */
public final class C1792g {

    /* renamed from: a */
    public final String f7765a;

    /* renamed from: b */
    public final C2545v0 f7766b;

    /* renamed from: c */
    public final C2545v0 f7767c;

    /* renamed from: d */
    public final int f7768d;

    /* renamed from: e */
    public final int f7769e;

    public C1792g(String str, C2545v0 c2545v0, C2545v0 c2545v02, int i, int i2) {
        C2469f.m18571a(i == 0 || i2 == 0);
        this.f7765a = C2469f.m18568d(str);
        this.f7766b = (C2545v0) C2469f.m18567e(c2545v0);
        this.f7767c = (C2545v0) C2469f.m18567e(c2545v02);
        this.f7768d = i;
        this.f7769e = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1792g.class != obj.getClass()) {
            return false;
        }
        C1792g c1792g = (C1792g) obj;
        return this.f7768d == c1792g.f7768d && this.f7769e == c1792g.f7769e && this.f7765a.equals(c1792g.f7765a) && this.f7766b.equals(c1792g.f7766b) && this.f7767c.equals(c1792g.f7767c);
    }

    public int hashCode() {
        return ((((((((527 + this.f7768d) * 31) + this.f7769e) * 31) + this.f7765a.hashCode()) * 31) + this.f7766b.hashCode()) * 31) + this.f7767c.hashCode();
    }
}
