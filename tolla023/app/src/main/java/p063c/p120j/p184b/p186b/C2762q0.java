package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.concurrent.LazyInit;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.q0 */
/* loaded from: classes.dex */
public final class C2762q0<E> extends AbstractC2774u<E> {

    /* renamed from: c */
    final transient E f12149c;
    @LazyInit

    /* renamed from: d */
    private transient int f12150d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2762q0(E e) {
        this.f12149c = (E) C2669g.m17393i(e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2762q0(E e, int i) {
        this.f12149c = e;
        this.f12150d = i;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: c */
    int mo17154c(Object[] objArr, int i) {
        objArr[i] = this.f12149c;
        return i + 1;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f12149c.equals(obj);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: g */
    boolean mo17194g() {
        return false;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u, p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2768s0<E> iterator() {
        return C2776w.m17129j(this.f12149c);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f12150d;
        if (i == 0) {
            int hashCode = this.f12149c.hashCode();
            this.f12150d = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u
    /* renamed from: l */
    AbstractC2758q<E> mo17148l() {
        return AbstractC2758q.m17205q(this.f12149c);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2774u
    /* renamed from: m */
    boolean mo17147m() {
        return this.f12150d != 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f12149c.toString() + ']';
    }
}
