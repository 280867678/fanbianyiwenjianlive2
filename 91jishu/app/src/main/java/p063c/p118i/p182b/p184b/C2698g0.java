package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.g0 */
/* loaded from: classes.dex */
public final class C2698g0 extends AbstractC2702i0<Comparable> implements Serializable {

    /* renamed from: a */
    static final C2698g0 f12054a = new C2698g0();

    private C2698g0() {
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0
    /* renamed from: f */
    public <S extends Comparable> AbstractC2702i0<S> mo16214f() {
        return C2726n0.f12108a;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2645g.m16386i(comparable);
        C2645g.m16386i(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
