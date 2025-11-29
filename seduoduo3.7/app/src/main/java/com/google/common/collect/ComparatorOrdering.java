package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class ComparatorOrdering<T> extends Ordering<T> implements Serializable {

    /* renamed from: a */
    public final Comparator<T> f24885a;

    public ComparatorOrdering(Comparator<T> comparator) {
        Preconditions.m19035a(comparator);
        this.f24885a = comparator;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f24885a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ComparatorOrdering) {
            return this.f24885a.equals(((ComparatorOrdering) obj).f24885a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24885a.hashCode();
    }

    public String toString() {
        return this.f24885a.toString();
    }
}
