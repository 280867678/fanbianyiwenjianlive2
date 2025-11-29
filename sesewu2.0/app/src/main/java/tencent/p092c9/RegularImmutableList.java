package tencent.p092c9;

import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.l0 */
/* loaded from: classes.dex */
public class RegularImmutableList<E> extends ImmutableList<E> {

    /* renamed from: e */
    public static final ImmutableList<Object> f6711e = new RegularImmutableList(new Object[0], 0);

    /* renamed from: c */
    public final transient Object[] f6712c;

    /* renamed from: d */
    public final transient int f6713d;

    public RegularImmutableList(Object[] objArr, int i) {
        this.f6712c = objArr;
        this.f6713d = i;
    }

    @Override // tencent.p092c9.ImmutableList, tencent.p092c9.ImmutableCollection
    /* renamed from: g */
    public int mo9390g(Object[] objArr, int i) {
        System.arraycopy(this.f6712c, 0, objArr, i, this.f6713d);
        return i + this.f6713d;
    }

    @Override // java.util.List
    public E get(int i) {
        AnimatorSetCompat.m2340h(i, this.f6713d);
        return (E) this.f6712c[i];
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: h */
    public Object[] mo9419h() {
        return this.f6712c;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: i */
    public int mo9418i() {
        return this.f6713d;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: j */
    public int mo9417j() {
        return 0;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: l */
    public boolean mo9389l() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6713d;
    }
}
