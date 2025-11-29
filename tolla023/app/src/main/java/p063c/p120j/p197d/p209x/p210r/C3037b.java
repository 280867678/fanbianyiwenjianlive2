package p063c.p120j.p197d.p209x.p210r;

/* renamed from: c.j.d.x.r.b */
/* loaded from: classes.dex */
public class C3037b {

    /* renamed from: a */
    private final int f12691a;

    /* renamed from: b */
    private final int f12692b;

    public C3037b(int i, int i2) {
        this.f12691a = i;
        this.f12692b = i2;
    }

    /* renamed from: a */
    public final int m16466a() {
        return this.f12692b;
    }

    /* renamed from: b */
    public final int m16465b() {
        return this.f12691a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3037b)) {
            return false;
        }
        C3037b c3037b = (C3037b) obj;
        return this.f12691a == c3037b.f12691a && this.f12692b == c3037b.f12692b;
    }

    public final int hashCode() {
        return this.f12691a ^ this.f12692b;
    }

    public final String toString() {
        return this.f12691a + "(" + this.f12692b + ')';
    }
}
