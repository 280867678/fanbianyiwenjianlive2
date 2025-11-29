package p006b.p028g.p037k;

/* renamed from: b.g.k.d */
/* loaded from: classes.dex */
public class C1077d<F, S> {

    /* renamed from: a */
    public final F f5640a;

    /* renamed from: b */
    public final S f5641b;

    public C1077d(F f, S s) {
        this.f5640a = f;
        this.f5641b = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1077d)) {
            return false;
        }
        C1077d c1077d = (C1077d) obj;
        return C1076c.m21856a(c1077d.f5640a, this.f5640a) && C1076c.m21856a(c1077d.f5641b, this.f5641b);
    }

    public int hashCode() {
        F f = this.f5640a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f5641b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f5640a) + " " + String.valueOf(this.f5641b) + "}";
    }
}
