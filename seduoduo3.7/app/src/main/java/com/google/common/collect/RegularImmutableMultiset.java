package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Multiset;
import com.google.common.primitives.Ints;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {

    /* renamed from: d */
    public static final RegularImmutableMultiset<Object> f25477d = new RegularImmutableMultiset<>(ObjectCountHashMap.m17879b());

    /* renamed from: e */
    public final transient ObjectCountHashMap<E> f25478e;

    /* renamed from: f */
    public final transient int f25479f;

    /* renamed from: g */
    public transient ImmutableSet<E> f25480g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class ElementSet extends IndexedImmutableSet<E> {
        public ElementSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public E get(int i) {
            return RegularImmutableMultiset.this.f25478e.m17870d(i);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.f25478e.m17869e();
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static class SerializedForm implements Serializable {
    }

    public RegularImmutableMultiset(ObjectCountHashMap<E> objectCountHashMap) {
        this.f25478e = objectCountHashMap;
        long j = 0;
        for (int i = 0; i < objectCountHashMap.m17869e(); i++) {
            j += objectCountHashMap.m17868e(i);
        }
        this.f25479f = Ints.m17124b(j);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17621a(Object obj) {
        return this.f25478e.m17881a(obj);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* renamed from: d */
    public Multiset.Entry<E> mo17775d(int i) {
        return this.f25478e.m17873c(i);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return this.f25479f;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    /* renamed from: f */
    public ImmutableSet<E> mo17521f() {
        ImmutableSet<E> immutableSet = this.f25480g;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet();
        this.f25480g = elementSet;
        return elementSet;
    }
}
