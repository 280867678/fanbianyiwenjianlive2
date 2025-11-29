package p063c.p120j.p197d.p209x.p210r.p211g;

import java.util.ArrayList;
import java.util.List;

/* renamed from: c.j.d.x.r.g.c */
/* loaded from: classes.dex */
final class C3044c {

    /* renamed from: a */
    private final List<C3043b> f12711a;

    /* renamed from: b */
    private final int f12712b;

    /* renamed from: c */
    private final boolean f12713c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3044c(List<C3043b> list, int i, boolean z) {
        this.f12711a = new ArrayList(list);
        this.f12712b = i;
        this.f12713c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C3043b> m16441a() {
        return this.f12711a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m16440b() {
        return this.f12712b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m16439c(List<C3043b> list) {
        return this.f12711a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3044c)) {
            return false;
        }
        C3044c c3044c = (C3044c) obj;
        return this.f12711a.equals(c3044c.m16441a()) && this.f12713c == c3044c.f12713c;
    }

    public int hashCode() {
        return this.f12711a.hashCode() ^ Boolean.valueOf(this.f12713c).hashCode();
    }

    public String toString() {
        return "{ " + this.f12711a + " }";
    }
}
