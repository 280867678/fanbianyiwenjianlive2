package p063c.p118i.p119a.p120a.p124e2;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.e2.g */
/* loaded from: classes.dex */
public final class C1768g {

    /* renamed from: a */
    public final String f7737a;

    /* renamed from: b */
    public final C2521v0 f7738b;

    /* renamed from: c */
    public final C2521v0 f7739c;

    /* renamed from: d */
    public final int f7740d;

    /* renamed from: e */
    public final int f7741e;

    public C1768g(String str, C2521v0 c2521v0, C2521v0 c2521v02, int i, int i2) {
        C2445f.m17564a(i == 0 || i2 == 0);
        this.f7737a = C2445f.m17561d(str);
        this.f7738b = (C2521v0) C2445f.m17560e(c2521v0);
        this.f7739c = (C2521v0) C2445f.m17560e(c2521v02);
        this.f7740d = i;
        this.f7741e = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1768g.class != obj.getClass()) {
            return false;
        }
        C1768g c1768g = (C1768g) obj;
        return this.f7740d == c1768g.f7740d && this.f7741e == c1768g.f7741e && this.f7737a.equals(c1768g.f7737a) && this.f7738b.equals(c1768g.f7738b) && this.f7739c.equals(c1768g.f7739c);
    }

    public int hashCode() {
        return ((((((((527 + this.f7740d) * 31) + this.f7741e) * 31) + this.f7737a.hashCode()) * 31) + this.f7738b.hashCode()) * 31) + this.f7739c.hashCode();
    }
}
