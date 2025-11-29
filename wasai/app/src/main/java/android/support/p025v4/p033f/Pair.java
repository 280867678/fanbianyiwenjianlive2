package android.support.p025v4.p033f;

/* renamed from: android.support.v4.f.j */
/* loaded from: classes.dex */
public class Pair<F, S> {

    /* renamed from: a */
    public final F f2078a;

    /* renamed from: b */
    public final S f2079b;

    public Pair(F f, S s) {
        this.f2078a = f;
        this.f2079b = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair jVar = (Pair) obj;
        return ObjectsCompat.m24269a(jVar.f2078a, this.f2078a) && ObjectsCompat.m24269a(jVar.f2079b, this.f2079b);
    }

    public int hashCode() {
        F f = this.f2078a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f2079b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f2078a) + " " + String.valueOf(this.f2079b) + "}";
    }
}
