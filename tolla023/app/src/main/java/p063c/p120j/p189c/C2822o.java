package p063c.p120j.p189c;

import java.util.Map;
import java.util.Set;
import p063c.p120j.p189c.p192y.C2864h;

/* renamed from: c.j.c.o */
/* loaded from: classes.dex */
public final class C2822o extends AbstractC2819l {

    /* renamed from: a */
    private final C2864h<String, AbstractC2819l> f12261a = new C2864h<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2822o) && ((C2822o) obj).f12261a.equals(this.f12261a));
    }

    public int hashCode() {
        return this.f12261a.hashCode();
    }

    /* renamed from: i */
    public void m17009i(String str, AbstractC2819l abstractC2819l) {
        if (abstractC2819l == null) {
            abstractC2819l = C2821n.f12260a;
        }
        this.f12261a.put(str, abstractC2819l);
    }

    /* renamed from: j */
    public Set<Map.Entry<String, AbstractC2819l>> m17008j() {
        return this.f12261a.entrySet();
    }
}
