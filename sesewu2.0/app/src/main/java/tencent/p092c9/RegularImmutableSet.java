package tencent.p092c9;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.n0 */
/* loaded from: classes.dex */
public final class RegularImmutableSet<E> extends ImmutableSet<E> {

    /* renamed from: i */
    public static final RegularImmutableSet<Object> f6731i = new RegularImmutableSet<>(new Object[0], 0, null, 0, 0);

    /* renamed from: d */
    public final transient Object[] f6732d;

    /* renamed from: e */
    public final transient Object[] f6733e;

    /* renamed from: f */
    public final transient int f6734f;

    /* renamed from: g */
    public final transient int f6735g;

    /* renamed from: h */
    public final transient int f6736h;

    public RegularImmutableSet(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f6732d = objArr;
        this.f6733e = objArr2;
        this.f6734f = i2;
        this.f6735g = i;
        this.f6736h = i3;
    }

    @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f6733e;
        if (obj == null || objArr == null) {
            return false;
        }
        int u0 = AnimatorSetCompat.m2313u0(obj);
        while (true) {
            int i = u0 & this.f6734f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            u0 = i + 1;
        }
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: g */
    public int mo9390g(Object[] objArr, int i) {
        System.arraycopy(this.f6732d, 0, objArr, i, this.f6736h);
        return i + this.f6736h;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: h */
    public Object[] mo9419h() {
        return this.f6732d;
    }

    @Override // tencent.p092c9.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f6735g;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: i */
    public int mo9418i() {
        return this.f6736h;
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

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: m */
    public UnmodifiableIterator<E> iterator() {
        return mo9396f().listIterator();
    }

    @Override // tencent.p092c9.ImmutableSet
    /* renamed from: s */
    public ImmutableList<E> mo9387s() {
        return ImmutableList.m9429p(this.f6732d, this.f6736h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f6736h;
    }

    @Override // tencent.p092c9.ImmutableSet
    /* renamed from: u */
    public boolean mo9386u() {
        return true;
    }
}
