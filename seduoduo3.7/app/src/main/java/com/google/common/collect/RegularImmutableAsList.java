package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;

/* loaded from: classes2.dex */
public class RegularImmutableAsList<E> extends ImmutableAsList<E> {

    /* renamed from: c */
    public final ImmutableCollection<E> f25453c;

    /* renamed from: d */
    public final ImmutableList<? extends E> f25454d;

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        return this.f25454d.mo17729a(objArr, i);
    }

    @Override // java.util.List
    public E get(int i) {
        return this.f25454d.get(i);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: h */
    public Object[] mo17765h() {
        return this.f25454d.mo17765h();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: i */
    public int mo17764i() {
        return this.f25454d.mo17764i();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: j */
    public int mo17763j() {
        return this.f25454d.mo17763j();
    }

    @Override // com.google.common.collect.ImmutableAsList
    /* renamed from: q */
    public ImmutableCollection<E> mo17787q() {
        return this.f25453c;
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    public UnmodifiableListIterator<E> listIterator(int i) {
        return (UnmodifiableListIterator<? extends E>) this.f25454d.listIterator(i);
    }
}
