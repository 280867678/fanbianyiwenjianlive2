package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class RegularImmutableList<E> extends ImmutableList<E> {

    /* renamed from: c */
    public static final ImmutableList<Object> f25461c = new RegularImmutableList(new Object[0], 0);
    @VisibleForTesting

    /* renamed from: d */
    public final transient Object[] f25462d;

    /* renamed from: e */
    public final transient int f25463e;

    public RegularImmutableList(Object[] objArr, int i) {
        this.f25462d = objArr;
        this.f25463e = i;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        System.arraycopy(this.f25462d, 0, objArr, i, this.f25463e);
        return i + this.f25463e;
    }

    @Override // java.util.List
    public E get(int i) {
        Preconditions.m19038a(i, this.f25463e);
        return (E) this.f25462d[i];
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: h */
    public Object[] mo17765h() {
        return this.f25462d;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: i */
    public int mo17764i() {
        return this.f25463e;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f25463e;
    }
}
