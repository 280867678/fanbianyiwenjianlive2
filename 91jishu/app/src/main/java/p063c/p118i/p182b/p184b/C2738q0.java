package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.concurrent.LazyInit;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.q0 */
/* loaded from: classes.dex */
public final class C2738q0<E> extends AbstractC2750u<E> {

    /* renamed from: c */
    final transient E f12121c;
    @LazyInit

    /* renamed from: d */
    private transient int f12122d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2738q0(E e) {
        this.f12121c = (E) C2645g.m16386i(e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2738q0(E e, int i) {
        this.f12121c = e;
        this.f12122d = i;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: c */
    int mo16147c(Object[] objArr, int i) {
        objArr[i] = this.f12121c;
        return i + 1;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f12121c.equals(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: g */
    boolean mo16187g() {
        return false;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u, p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2744s0<E> iterator() {
        return C2752w.m16122j(this.f12121c);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f12122d;
        if (i == 0) {
            int hashCode = this.f12121c.hashCode();
            this.f12122d = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u
    /* renamed from: l */
    AbstractC2734q<E> mo16141l() {
        return AbstractC2734q.m16198q(this.f12121c);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2750u
    /* renamed from: m */
    boolean mo16140m() {
        return this.f12122d != 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f12121c.toString() + ']';
    }
}
