package p063c.p118i.p187c;

import java.util.Map;
import java.util.Set;
import p063c.p118i.p187c.p190y.C2840h;

/* renamed from: c.i.c.o */
/* loaded from: classes.dex */
public final class C2798o extends AbstractC2795l {

    /* renamed from: a */
    private final C2840h<String, AbstractC2795l> f12233a = new C2840h<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2798o) && ((C2798o) obj).f12233a.equals(this.f12233a));
    }

    public int hashCode() {
        return this.f12233a.hashCode();
    }

    /* renamed from: i */
    public void m16002i(String str, AbstractC2795l abstractC2795l) {
        if (abstractC2795l == null) {
            abstractC2795l = C2797n.f12232a;
        }
        this.f12233a.put(str, abstractC2795l);
    }

    /* renamed from: j */
    public Set<Map.Entry<String, AbstractC2795l>> m16001j() {
        return this.f12233a.entrySet();
    }
}
