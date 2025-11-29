package p063c.p118i.p119a.p120a.p124e2;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.e2.g */
/* loaded from: classes.dex */
public final class C1750g {

    /* renamed from: a */
    public final String f7731a;

    /* renamed from: b */
    public final C2503v0 f7732b;

    /* renamed from: c */
    public final C2503v0 f7733c;

    /* renamed from: d */
    public final int f7734d;

    /* renamed from: e */
    public final int f7735e;

    public C1750g(String str, C2503v0 c2503v0, C2503v0 c2503v02, int i, int i2) {
        C2427f.m11762a(i == 0 || i2 == 0);
        this.f7731a = C2427f.m11765d(str);
        this.f7732b = (C2503v0) C2427f.m11766e(c2503v0);
        this.f7733c = (C2503v0) C2427f.m11766e(c2503v02);
        this.f7734d = i;
        this.f7735e = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1750g.class != obj.getClass()) {
            return false;
        }
        C1750g c1750g = (C1750g) obj;
        return this.f7734d == c1750g.f7734d && this.f7735e == c1750g.f7735e && this.f7731a.equals(c1750g.f7731a) && this.f7732b.equals(c1750g.f7732b) && this.f7733c.equals(c1750g.f7733c);
    }

    public int hashCode() {
        return ((((((((527 + this.f7734d) * 31) + this.f7735e) * 31) + this.f7731a.hashCode()) * 31) + this.f7732b.hashCode()) * 31) + this.f7733c.hashCode();
    }
}
