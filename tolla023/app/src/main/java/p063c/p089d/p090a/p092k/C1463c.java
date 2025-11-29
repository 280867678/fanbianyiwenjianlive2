package p063c.p089d.p090a.p092k;

import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.k.c */
/* loaded from: classes.dex */
public final class C1463c {

    /* renamed from: a */
    private final List<C1462b> f6851a;

    /* renamed from: b */
    private final List<String> f6852b;

    public C1463c(List<C1462b> list, List<String> list2) {
        C7603l.m1980e(list, "list");
        C7603l.m1980e(list2, "gif");
        this.f6851a = list;
        this.f6852b = list2;
    }

    /* renamed from: a */
    public final List<String> m21732a() {
        return this.f6852b;
    }

    /* renamed from: b */
    public final List<C1462b> m21731b() {
        return this.f6851a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1463c)) {
            return false;
        }
        C1463c c1463c = (C1463c) obj;
        return C7603l.m1984a(this.f6851a, c1463c.f6851a) && C7603l.m1984a(this.f6852b, c1463c.f6852b);
    }

    public int hashCode() {
        return (this.f6851a.hashCode() * 31) + this.f6852b.hashCode();
    }

    public String toString() {
        return "TipsData(list=" + this.f6851a + ", gif=" + this.f6852b + ')';
    }
}
