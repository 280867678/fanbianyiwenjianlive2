package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.g0 */
/* loaded from: classes.dex */
public final class C2680g0 extends AbstractC2684i0<Comparable> implements Serializable {

    /* renamed from: a */
    static final C2680g0 f12048a = new C2680g0();

    private C2680g0() {
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0
    /* renamed from: f */
    public <S extends Comparable> AbstractC2684i0<S> mo9629f() {
        return C2708n0.f12102a;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2627g.m13062i(comparable);
        C2627g.m13062i(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
