package p063c.p120j.p189c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: c.j.c.i */
/* loaded from: classes.dex */
public final class C2816i extends AbstractC2819l implements Iterable<AbstractC2819l> {

    /* renamed from: a */
    private final List<AbstractC2819l> f12259a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2816i) && ((C2816i) obj).f12259a.equals(this.f12259a));
    }

    public int hashCode() {
        return this.f12259a.hashCode();
    }

    /* renamed from: i */
    public void m17018i(AbstractC2819l abstractC2819l) {
        if (abstractC2819l == null) {
            abstractC2819l = C2821n.f12260a;
        }
        this.f12259a.add(abstractC2819l);
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC2819l> iterator() {
        return this.f12259a.iterator();
    }
}
