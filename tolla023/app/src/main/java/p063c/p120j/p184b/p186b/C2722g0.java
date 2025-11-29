package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.g0 */
/* loaded from: classes.dex */
public final class C2722g0 extends AbstractC2726i0<Comparable> implements Serializable {

    /* renamed from: a */
    static final C2722g0 f12082a = new C2722g0();

    private C2722g0() {
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0
    /* renamed from: f */
    public <S extends Comparable> AbstractC2726i0<S> mo17221f() {
        return C2750n0.f12136a;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2669g.m17393i(comparable);
        C2669g.m17393i(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
