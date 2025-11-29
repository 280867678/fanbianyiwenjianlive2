package p063c.p118i.p187c;

import java.util.Map;
import java.util.Set;
import p063c.p118i.p187c.p190y.C2822h;

/* renamed from: c.i.c.o */
/* loaded from: classes.dex */
public final class C2780o extends AbstractC2777l {

    /* renamed from: a */
    private final C2822h<String, AbstractC2777l> f12227a = new C2822h<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2780o) && ((C2780o) obj).f12227a.equals(this.f12227a));
    }

    public int hashCode() {
        return this.f12227a.hashCode();
    }

    /* renamed from: i */
    public void mo9916i(String str, AbstractC2777l abstractC2777l) {
        if (abstractC2777l == null) {
            abstractC2777l = C2779n.f12226a;
        }
        this.f12227a.put(str, abstractC2777l);
    }

    /* renamed from: j */
    public Set<Map.Entry<String, AbstractC2777l>> mo9917j() {
        return this.f12227a.entrySet();
    }
}
