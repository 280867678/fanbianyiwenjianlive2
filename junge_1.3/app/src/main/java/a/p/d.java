package a.p;

import b.a.a.a.a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final o f1171a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1172b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1173c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1174d;

    public d(o<?> oVar, boolean z, Object obj, boolean z2) {
        if (!oVar.f1222a && z) {
            throw new IllegalArgumentException(oVar.b() + " does not allow nullable values");
        } else if (z || !z2 || obj != null) {
            this.f1171a = oVar;
            this.f1172b = z;
            this.f1174d = obj;
            this.f1173c = z2;
        } else {
            StringBuilder i = a.i("Argument with type ");
            i.append(oVar.b());
            i.append(" has null value but is not nullable.");
            throw new IllegalArgumentException(i.toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f1172b != dVar.f1172b || this.f1173c != dVar.f1173c || !this.f1171a.equals(dVar.f1171a)) {
            return false;
        }
        Object obj2 = this.f1174d;
        Object obj3 = dVar.f1174d;
        return obj2 != null ? obj2.equals(obj3) : obj3 == null;
    }

    public int hashCode() {
        int hashCode = ((((this.f1171a.hashCode() * 31) + (this.f1172b ? 1 : 0)) * 31) + (this.f1173c ? 1 : 0)) * 31;
        Object obj = this.f1174d;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }
}
