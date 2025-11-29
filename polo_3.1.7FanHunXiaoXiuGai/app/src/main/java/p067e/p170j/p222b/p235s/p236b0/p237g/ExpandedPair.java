package p067e.p170j.p222b.p235s.p236b0.p237g;

import p067e.p170j.p222b.p235s.p236b0.DataCharacter;
import p067e.p170j.p222b.p235s.p236b0.FinderPattern;

/* renamed from: e.j.b.s.b0.g.b */
/* loaded from: classes.dex */
public final class ExpandedPair {

    /* renamed from: a */
    public final DataCharacter f16817a;

    /* renamed from: b */
    public final DataCharacter f16818b;

    /* renamed from: c */
    public final FinderPattern f16819c;

    public ExpandedPair(DataCharacter bVar, DataCharacter bVar2, FinderPattern cVar, boolean z) {
        this.f16817a = bVar;
        this.f16818b = bVar2;
        this.f16819c = cVar;
    }

    /* renamed from: a */
    public FinderPattern m5582a() {
        return this.f16819c;
    }

    /* renamed from: b */
    public DataCharacter m5579b() {
        return this.f16817a;
    }

    /* renamed from: c */
    public DataCharacter m5578c() {
        return this.f16818b;
    }

    /* renamed from: d */
    public boolean m5577d() {
        return this.f16818b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedPair)) {
            return false;
        }
        ExpandedPair bVar = (ExpandedPair) obj;
        return m5580a(this.f16817a, bVar.f16817a) && m5580a(this.f16818b, bVar.f16818b) && m5580a(this.f16819c, bVar.f16819c);
    }

    public int hashCode() {
        return (m5581a(this.f16817a) ^ m5581a(this.f16818b)) ^ m5581a(this.f16819c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f16817a);
        sb.append(" , ");
        sb.append(this.f16818b);
        sb.append(" : ");
        FinderPattern cVar = this.f16819c;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.m5597c()));
        sb.append(" ]");
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m5580a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static int m5581a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
