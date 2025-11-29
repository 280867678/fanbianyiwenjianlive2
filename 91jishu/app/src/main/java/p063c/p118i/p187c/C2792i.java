package p063c.p118i.p187c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: c.i.c.i */
/* loaded from: classes.dex */
public final class C2792i extends AbstractC2795l implements Iterable<AbstractC2795l> {

    /* renamed from: a */
    private final List<AbstractC2795l> f12231a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2792i) && ((C2792i) obj).f12231a.equals(this.f12231a));
    }

    public int hashCode() {
        return this.f12231a.hashCode();
    }

    /* renamed from: i */
    public void m16011i(AbstractC2795l abstractC2795l) {
        if (abstractC2795l == null) {
            abstractC2795l = C2797n.f12232a;
        }
        this.f12231a.add(abstractC2795l);
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC2795l> iterator() {
        return this.f12231a.iterator();
    }
}
