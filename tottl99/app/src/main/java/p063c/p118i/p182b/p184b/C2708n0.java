package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.n0 */
/* loaded from: classes.dex */
final class C2708n0 extends AbstractC2684i0<Comparable> implements Serializable {

    /* renamed from: a */
    static final C2708n0 f12102a = new C2708n0();

    private C2708n0() {
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0
    /* renamed from: f */
    public <S extends Comparable> AbstractC2684i0<S> mo9629f() {
        return AbstractC2684i0.m13199c();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2627g.m13062i(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
