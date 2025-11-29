package p063c.p089d.p090a.p092k;

import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: c.d.a.k.c */
/* loaded from: classes.dex */
public final class C1450c {

    /* renamed from: a */
    private final List<C1449b> f6849a;

    /* renamed from: b */
    private final List<String> f6850b;

    public C1450c(List<C1449b> list, List<String> list2) {
        C7261l.m1863e(list, "list");
        C7261l.m1863e(list2, "gif");
        this.f6849a = list;
        this.f6850b = list2;
    }

    /* renamed from: a */
    public final List<String> m20692a() {
        return this.f6850b;
    }

    /* renamed from: b */
    public final List<C1449b> m20691b() {
        return this.f6849a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1450c)) {
            return false;
        }
        C1450c c1450c = (C1450c) obj;
        return C7261l.m1867a(this.f6849a, c1450c.f6849a) && C7261l.m1867a(this.f6850b, c1450c.f6850b);
    }

    public int hashCode() {
        return (this.f6849a.hashCode() * 31) + this.f6850b.hashCode();
    }

    public String toString() {
        return "TipsData(list=" + this.f6849a + ", gif=" + this.f6850b + ')';
    }
}
