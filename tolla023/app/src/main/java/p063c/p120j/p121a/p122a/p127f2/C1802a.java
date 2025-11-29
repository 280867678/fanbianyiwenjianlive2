package p063c.p120j.p121a.p122a.p127f2;

/* renamed from: c.j.a.a.f2.a */
/* loaded from: classes.dex */
public final class C1802a {

    /* renamed from: a */
    public static final C1802a f7798a = new C1802a(0, 0, 0);

    /* renamed from: b */
    public final int f7799b;

    /* renamed from: c */
    public final int f7800c;

    /* renamed from: d */
    public final int f7801d;

    public C1802a(int i, int i2, int i3) {
        this.f7799b = i;
        this.f7800c = i2;
        this.f7801d = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1802a)) {
            return false;
        }
        C1802a c1802a = (C1802a) obj;
        return this.f7799b == c1802a.f7799b && this.f7800c == c1802a.f7800c && this.f7801d == c1802a.f7801d;
    }

    public int hashCode() {
        return ((((527 + this.f7799b) * 31) + this.f7800c) * 31) + this.f7801d;
    }
}
