package p063c.p118i.p195d.p207x.p208r.p209g;

import java.util.ArrayList;
import java.util.List;

/* renamed from: c.i.d.x.r.g.c */
/* loaded from: classes.dex */
final class C3020c {

    /* renamed from: a */
    private final List<C3019b> f12683a;

    /* renamed from: b */
    private final int f12684b;

    /* renamed from: c */
    private final boolean f12685c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3020c(List<C3019b> list, int i, boolean z) {
        this.f12683a = new ArrayList(list);
        this.f12684b = i;
        this.f12685c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C3019b> m15434a() {
        return this.f12683a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15433b() {
        return this.f12684b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m15432c(List<C3019b> list) {
        return this.f12683a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3020c)) {
            return false;
        }
        C3020c c3020c = (C3020c) obj;
        return this.f12683a.equals(c3020c.m15434a()) && this.f12685c == c3020c.f12685c;
    }

    public int hashCode() {
        return this.f12683a.hashCode() ^ Boolean.valueOf(this.f12685c).hashCode();
    }

    public String toString() {
        return "{ " + this.f12683a + " }";
    }
}
