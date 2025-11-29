package g.j;

/* compiled from: Ranges.kt */
/* loaded from: classes2.dex */
public final class d implements f<Double> {

    /* renamed from: b  reason: collision with root package name */
    public final double f14605b;

    /* renamed from: c  reason: collision with root package name */
    public final double f14606c;

    public boolean a() {
        return this.f14605b > this.f14606c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!a() || !((d) obj).a()) {
                d dVar = (d) obj;
                if (!(this.f14605b == dVar.f14605b && this.f14606c == dVar.f14606c)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (a()) {
            return -1;
        }
        return (Double.valueOf(this.f14605b).hashCode() * 31) + Double.valueOf(this.f14606c).hashCode();
    }

    public String toString() {
        return this.f14605b + ".." + this.f14606c;
    }
}
