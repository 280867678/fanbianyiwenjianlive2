package p509g.p518j;

/* renamed from: g.j.e */
/* loaded from: classes2.dex */
public final class RangesJVM implements AbstractC6244f<Float> {

    /* renamed from: b */
    public final float f20887b;

    /* renamed from: c */
    public final float f20888c;

    /* renamed from: a */
    public boolean m365a() {
        return this.f20887b > this.f20888c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangesJVM) {
            if (!m365a() || !((RangesJVM) obj).m365a()) {
                RangesJVM eVar = (RangesJVM) obj;
                if (!(this.f20887b == eVar.f20887b && this.f20888c == eVar.f20888c)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (m365a()) {
            return -1;
        }
        return (Float.valueOf(this.f20887b).hashCode() * 31) + Float.valueOf(this.f20888c).hashCode();
    }

    public String toString() {
        return this.f20887b + ".." + this.f20888c;
    }
}
