package p063c.p118i.p182b.p184b;

import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.k0 */
/* loaded from: classes.dex */
public class C2696k0<E> extends AbstractC2716q<E> {

    /* renamed from: c */
    static final AbstractC2716q<Object> f12074c = new C2696k0(new Object[0], 0);

    /* renamed from: d */
    final transient Object[] f12075d;

    /* renamed from: e */
    private final transient int f12076e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2696k0(Object[] objArr, int i) {
        this.f12075d = objArr;
        this.f12076e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p182b.p184b.AbstractC2716q, p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: c */
    public int mo9682c(Object[] objArr, int i) {
        System.arraycopy(this.f12075d, 0, objArr, i, this.f12076e);
        return i + this.f12076e;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: d */
    Object[] mo9683d() {
        return this.f12075d;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: e */
    int mo9684e() {
        return this.f12076e;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: f */
    int mo9685f() {
        return 0;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: g */
    boolean mo9686g() {
        return false;
    }

    @Override // java.util.List
    public E get(int i) {
        C2627g.m13060g(i, this.f12076e);
        return (E) this.f12075d[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12076e;
    }
}
