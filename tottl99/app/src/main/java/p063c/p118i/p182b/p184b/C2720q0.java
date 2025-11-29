package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.concurrent.LazyInit;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.q0 */
/* loaded from: classes.dex */
public final class C2720q0<E> extends AbstractC2732u<E> {

    /* renamed from: c */
    final transient E f12115c;
    @LazyInit

    /* renamed from: d */
    private transient int f12116d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2720q0(E e) {
        this.f12115c = (E) C2627g.m13062i(e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2720q0(E e, int i) {
        this.f12115c = e;
        this.f12116d = i;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: c */
    int mo9682c(Object[] objArr, int i) {
        objArr[i] = this.f12115c;
        return i + 1;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f12115c.equals(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: g */
    boolean mo9686g() {
        return false;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u, p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2726s0<E> iterator() {
        return C2734w.m13418j(this.f12115c);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f12116d;
        if (i == 0) {
            int hashCode = this.f12115c.hashCode();
            this.f12116d = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u
    /* renamed from: l */
    AbstractC2716q<E> mo9705l() {
        return AbstractC2716q.m13329q(this.f12115c);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2732u
    /* renamed from: m */
    boolean mo9715m() {
        return this.f12116d != 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f12115c.toString() + ']';
    }
}
