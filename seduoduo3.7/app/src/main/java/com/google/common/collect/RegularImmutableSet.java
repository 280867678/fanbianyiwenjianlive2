package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;

/* loaded from: classes2.dex */
public final class RegularImmutableSet<E> extends ImmutableSet<E> {

    /* renamed from: c */
    public static final RegularImmutableSet<Object> f25481c = new RegularImmutableSet<>(new Object[0], 0, null, 0, 0);
    @VisibleForTesting

    /* renamed from: d */
    public final transient Object[] f25482d;
    @VisibleForTesting

    /* renamed from: e */
    public final transient Object[] f25483e;

    /* renamed from: f */
    public final transient int f25484f;

    /* renamed from: g */
    public final transient int f25485g;

    /* renamed from: h */
    public final transient int f25486h;

    public RegularImmutableSet(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f25482d = objArr;
        this.f25483e = objArr2;
        this.f25484f = i2;
        this.f25485g = i;
        this.f25486h = i3;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        System.arraycopy(this.f25482d, 0, objArr, i, this.f25486h);
        return i + this.f25486h;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f25483e;
        if (obj == null || objArr == null) {
            return false;
        }
        int a = Hashing.m18431a(obj);
        while (true) {
            int i = a & this.f25484f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            a = i + 1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: h */
    public Object[] mo17765h() {
        return this.f25482d;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f25485g;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: i */
    public int mo17764i() {
        return this.f25486h;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: j */
    public int mo17763j() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet
    /* renamed from: o */
    public ImmutableList<E> mo17727o() {
        return ImmutableList.m18415b(this.f25482d, this.f25486h);
    }

    @Override // com.google.common.collect.ImmutableSet
    /* renamed from: p */
    public boolean mo17726p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f25486h;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<E> iterator() {
        return mo17766e().iterator();
    }
}
