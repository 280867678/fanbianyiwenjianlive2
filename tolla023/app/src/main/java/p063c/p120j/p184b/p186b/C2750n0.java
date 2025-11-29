package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.n0 */
/* loaded from: classes.dex */
final class C2750n0 extends AbstractC2726i0<Comparable> implements Serializable {

    /* renamed from: a */
    static final C2750n0 f12136a = new C2750n0();

    private C2750n0() {
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0
    /* renamed from: f */
    public <S extends Comparable> AbstractC2726i0<S> mo17221f() {
        return AbstractC2726i0.m17285c();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2669g.m17393i(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
