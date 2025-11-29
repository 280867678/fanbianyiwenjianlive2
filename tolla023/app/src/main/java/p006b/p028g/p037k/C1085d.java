package p006b.p028g.p037k;

/* renamed from: b.g.k.d */
/* loaded from: classes.dex */
public class C1085d<F, S> {

    /* renamed from: a */
    public final F f5625a;

    /* renamed from: b */
    public final S f5626b;

    public C1085d(F f, S s) {
        this.f5625a = f;
        this.f5626b = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1085d)) {
            return false;
        }
        C1085d c1085d = (C1085d) obj;
        return C1084c.m22901a(c1085d.f5625a, this.f5625a) && C1084c.m22901a(c1085d.f5626b, this.f5626b);
    }

    public int hashCode() {
        F f = this.f5625a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f5626b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f5625a) + " " + String.valueOf(this.f5626b) + "}";
    }
}
