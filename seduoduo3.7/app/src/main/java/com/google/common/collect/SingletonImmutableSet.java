package com.google.common.collect;

import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class SingletonImmutableSet<E> extends ImmutableSet<E> {

    /* renamed from: c */
    public final transient E f25531c;

    /* renamed from: d */
    public transient int f25532d;

    public SingletonImmutableSet(E e) {
        Preconditions.m19035a(e);
        this.f25531c = e;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: a */
    public int mo17729a(Object[] objArr, int i) {
        objArr[i] = this.f25531c;
        return i + 1;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f25531c.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f25532d;
        if (i != 0) {
            return i;
        }
        int hashCode = this.f25531c.hashCode();
        this.f25532d = hashCode;
        return hashCode;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet
    /* renamed from: o */
    public ImmutableList<E> mo17727o() {
        return ImmutableList.m18417b(this.f25531c);
    }

    @Override // com.google.common.collect.ImmutableSet
    /* renamed from: p */
    public boolean mo17726p() {
        return this.f25532d != 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f25531c.toString() + ']';
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public UnmodifiableIterator<E> iterator() {
        return Iterators.m18286a(this.f25531c);
    }

    public SingletonImmutableSet(E e, int i) {
        this.f25531c = e;
        this.f25532d = i;
    }
}
