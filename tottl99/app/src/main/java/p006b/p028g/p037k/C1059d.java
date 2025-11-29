package p006b.p028g.p037k;

/* renamed from: b.g.k.d */
/* loaded from: classes.dex */
public class C1059d<F, S> {

    /* renamed from: a */
    public final F f5634a;

    /* renamed from: b */
    public final S f5635b;

    public C1059d(F f, S s) {
        this.f5634a = f;
        this.f5635b = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1059d)) {
            return false;
        }
        C1059d c1059d = (C1059d) obj;
        return C1058c.m5954a(c1059d.f5634a, this.f5634a) && C1058c.m5954a(c1059d.f5635b, this.f5635b);
    }

    public int hashCode() {
        F f = this.f5634a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f5635b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f5634a) + " " + String.valueOf(this.f5635b) + "}";
    }
}
