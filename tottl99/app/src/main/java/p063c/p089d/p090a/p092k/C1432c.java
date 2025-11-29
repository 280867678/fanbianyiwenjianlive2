package p063c.p089d.p090a.p092k;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.k.c */
/* loaded from: classes.dex */
public final class C1432c {

    /* renamed from: a */
    private final List<C1431b> f6843a;

    /* renamed from: b */
    private final List<String> f6844b;

    public C1432c(List<C1431b> list, List<String> list2) {
        C7234l.m30617e(list, "list");
        C7234l.m30617e(list2, "gif");
        this.f6843a = list;
        this.f6844b = list2;
    }

    /* renamed from: a */
    public final List<String> mo6755a() {
        return this.f6844b;
    }

    /* renamed from: b */
    public final List<C1431b> mo6756b() {
        return this.f6843a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432c)) {
            return false;
        }
        C1432c c1432c = (C1432c) obj;
        return C7234l.m30613a(this.f6843a, c1432c.f6843a) && C7234l.m30613a(this.f6844b, c1432c.f6844b);
    }

    public int hashCode() {
        return (this.f6843a.hashCode() * 31) + this.f6844b.hashCode();
    }

    public String toString() {
        return "TipsData(list=" + this.f6843a + ", gif=" + this.f6844b + ')';
    }
}
