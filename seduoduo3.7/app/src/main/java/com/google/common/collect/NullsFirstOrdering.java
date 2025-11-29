package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class NullsFirstOrdering<T> extends Ordering<T> implements Serializable {

    /* renamed from: a */
    public final Ordering<? super T> f25424a;

    public NullsFirstOrdering(Ordering<? super T> ordering) {
        this.f25424a = ordering;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: c */
    public <S extends T> Ordering<S> mo17844c() {
        return this;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return this.f25424a.compare(t, t2);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: d */
    public <S extends T> Ordering<S> mo17843d() {
        return this.f25424a.mo17843d();
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.f25424a.equals(((NullsFirstOrdering) obj).f25424a);
        }
        return false;
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: f */
    public <S extends T> Ordering<S> mo17753f() {
        return this.f25424a.mo17753f().mo17843d();
    }

    public int hashCode() {
        return this.f25424a.hashCode() ^ 957692532;
    }

    public String toString() {
        return this.f25424a + ".nullsFirst()";
    }
}
