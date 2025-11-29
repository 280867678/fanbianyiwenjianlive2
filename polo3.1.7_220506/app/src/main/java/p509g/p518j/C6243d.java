package p509g.p518j;

/* compiled from: Ranges.kt */
/* renamed from: g.j.d */
/* loaded from: classes2.dex */
public final class C6243d implements AbstractC6244f<Double> {

    /* renamed from: b */
    public final double f20885b;

    /* renamed from: c */
    public final double f20886c;

    /* renamed from: a */
    public boolean m366a() {
        return this.f20885b > this.f20886c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6243d) {
            if (!m366a() || !((C6243d) obj).m366a()) {
                C6243d dVar = (C6243d) obj;
                if (!(this.f20885b == dVar.f20885b && this.f20886c == dVar.f20886c)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (m366a()) {
            return -1;
        }
        return (Double.valueOf(this.f20885b).hashCode() * 31) + Double.valueOf(this.f20886c).hashCode();
    }

    public String toString() {
        return this.f20885b + ".." + this.f20886c;
    }
}
