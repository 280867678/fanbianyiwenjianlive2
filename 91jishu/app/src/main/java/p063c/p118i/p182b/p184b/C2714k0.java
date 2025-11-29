package p063c.p118i.p182b.p184b;

import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.k0 */
/* loaded from: classes.dex */
public class C2714k0<E> extends AbstractC2734q<E> {

    /* renamed from: c */
    static final AbstractC2734q<Object> f12080c = new C2714k0(new Object[0], 0);

    /* renamed from: d */
    final transient Object[] f12081d;

    /* renamed from: e */
    private final transient int f12082e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2714k0(Object[] objArr, int i) {
        this.f12081d = objArr;
        this.f12082e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p182b.p184b.AbstractC2734q, p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: c */
    public int mo16147c(Object[] objArr, int i) {
        System.arraycopy(this.f12081d, 0, objArr, i, this.f12082e);
        return i + this.f12082e;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: d */
    Object[] mo16191d() {
        return this.f12081d;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: e */
    int mo16190e() {
        return this.f12082e;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: f */
    int mo16189f() {
        return 0;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: g */
    boolean mo16187g() {
        return false;
    }

    @Override // java.util.List
    public E get(int i) {
        C2645g.m16388g(i, this.f12082e);
        return (E) this.f12081d[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12082e;
    }
}
