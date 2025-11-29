package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class ImmutableAsList<E> extends ImmutableList<E> {

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class SerializedForm implements Serializable {
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return mo17787q().contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return mo17787q().isEmpty();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* renamed from: m */
    public boolean mo17728m() {
        return mo17787q().mo17728m();
    }

    /* renamed from: q */
    public abstract ImmutableCollection<E> mo17787q();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return mo17787q().size();
    }
}
