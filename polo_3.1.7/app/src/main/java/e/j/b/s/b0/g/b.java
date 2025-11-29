package e.j.b.s.b0.g;

import e.j.b.s.b0.c;

/* compiled from: ExpandedPair.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final e.j.b.s.b0.b f11183a;

    /* renamed from: b  reason: collision with root package name */
    public final e.j.b.s.b0.b f11184b;

    /* renamed from: c  reason: collision with root package name */
    public final c f11185c;

    public b(e.j.b.s.b0.b bVar, e.j.b.s.b0.b bVar2, c cVar, boolean z) {
        this.f11183a = bVar;
        this.f11184b = bVar2;
        this.f11185c = cVar;
    }

    public c a() {
        return this.f11185c;
    }

    public e.j.b.s.b0.b b() {
        return this.f11183a;
    }

    public e.j.b.s.b0.b c() {
        return this.f11184b;
    }

    public boolean d() {
        return this.f11184b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return a(this.f11183a, bVar.f11183a) && a(this.f11184b, bVar.f11184b) && a(this.f11185c, bVar.f11185c);
    }

    public int hashCode() {
        return (a(this.f11183a) ^ a(this.f11184b)) ^ a(this.f11185c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f11183a);
        sb.append(" , ");
        sb.append(this.f11184b);
        sb.append(" : ");
        c cVar = this.f11185c;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.c()));
        sb.append(" ]");
        return sb.toString();
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
