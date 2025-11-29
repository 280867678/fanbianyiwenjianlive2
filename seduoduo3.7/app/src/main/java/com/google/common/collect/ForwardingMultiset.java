package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.Iterator;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingMultiset<E> extends ForwardingCollection<E> implements Multiset<E> {

    @Beta
    /* loaded from: classes2.dex */
    protected class StandardElementSet extends Multisets.ElementSet<E> {
        public final /* synthetic */ ForwardingMultiset this$0;

        @Override // com.google.common.collect.Multisets.ElementSet
        /* renamed from: a */
        public Multiset<E> mo17713a() {
            return this.this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Multisets.m17911a(mo17713a().entrySet().iterator());
        }
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17621a(Object obj) {
        return mo16793q().mo17621a(obj);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: b */
    public int mo17613b(Object obj, int i) {
        return mo16793q().mo17613b(obj, i);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: c */
    public int mo17611c(E e, int i) {
        return mo16793q().mo17611c(e, i);
    }

    public Set<Multiset.Entry<E>> entrySet() {
        return mo16793q().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(Object obj) {
        return obj == this || mo16793q().equals(obj);
    }

    /* renamed from: f */
    public Set<E> mo17521f() {
        return mo16793q().mo17521f();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return mo16793q().hashCode();
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Multiset<E> mo16793q();

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17620a(E e, int i) {
        return mo16793q().mo17620a(e, i);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public boolean mo17619a(E e, int i, int i2) {
        return mo16793q().mo17619a(e, i, i2);
    }
}
