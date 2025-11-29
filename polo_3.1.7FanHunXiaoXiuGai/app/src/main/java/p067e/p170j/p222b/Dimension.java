package p067e.p170j.p222b;

/* renamed from: e.j.b.c */
/* loaded from: classes.dex */
public final class Dimension {

    /* renamed from: a */
    public final int f16617a;

    /* renamed from: b */
    public final int f16618b;

    /* renamed from: a */
    public int m5928a() {
        return this.f16618b;
    }

    /* renamed from: b */
    public int m5927b() {
        return this.f16617a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Dimension) {
            Dimension cVar = (Dimension) obj;
            if (this.f16617a == cVar.f16617a && this.f16618b == cVar.f16618b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f16617a * 32713) + this.f16618b;
    }

    public String toString() {
        return this.f16617a + "x" + this.f16618b;
    }
}
