package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.n0 */
/* loaded from: classes.dex */
final class C2726n0 extends AbstractC2702i0<Comparable> implements Serializable {

    /* renamed from: a */
    static final C2726n0 f12108a = new C2726n0();

    private C2726n0() {
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0
    /* renamed from: f */
    public <S extends Comparable> AbstractC2702i0<S> mo16214f() {
        return AbstractC2702i0.m16278c();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2645g.m16386i(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
