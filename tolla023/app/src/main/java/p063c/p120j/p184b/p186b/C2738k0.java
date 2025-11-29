package p063c.p120j.p184b.p186b;

import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.k0 */
/* loaded from: classes.dex */
public class C2738k0<E> extends AbstractC2758q<E> {

    /* renamed from: c */
    static final AbstractC2758q<Object> f12108c = new C2738k0(new Object[0], 0);

    /* renamed from: d */
    final transient Object[] f12109d;

    /* renamed from: e */
    private final transient int f12110e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2738k0(Object[] objArr, int i) {
        this.f12109d = objArr;
        this.f12110e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p120j.p184b.p186b.AbstractC2758q, p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: c */
    public int mo17154c(Object[] objArr, int i) {
        System.arraycopy(this.f12109d, 0, objArr, i, this.f12110e);
        return i + this.f12110e;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: d */
    Object[] mo17198d() {
        return this.f12109d;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: e */
    int mo17197e() {
        return this.f12110e;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: f */
    int mo17196f() {
        return 0;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: g */
    boolean mo17194g() {
        return false;
    }

    @Override // java.util.List
    public E get(int i) {
        C2669g.m17395g(i, this.f12110e);
        return (E) this.f12109d[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12110e;
    }
}
