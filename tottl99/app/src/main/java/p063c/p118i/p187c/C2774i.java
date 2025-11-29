package p063c.p118i.p187c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: c.i.c.i */
/* loaded from: classes.dex */
public final class C2774i extends AbstractC2777l implements Iterable<AbstractC2777l> {

    /* renamed from: a */
    private final List<AbstractC2777l> f12225a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2774i) && ((C2774i) obj).f12225a.equals(this.f12225a));
    }

    public int hashCode() {
        return this.f12225a.hashCode();
    }

    /* renamed from: i */
    public void mo9901i(AbstractC2777l abstractC2777l) {
        if (abstractC2777l == null) {
            abstractC2777l = C2779n.f12226a;
        }
        this.f12225a.add(abstractC2777l);
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC2777l> iterator() {
        return this.f12225a.iterator();
    }
}
