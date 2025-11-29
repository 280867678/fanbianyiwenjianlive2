package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public abstract class AbstractMapBasedMultiset<E> extends AbstractMultiset<E> implements Serializable {

    /* renamed from: c */
    public transient ObjectCountHashMap<E> f24796c;

    /* renamed from: d */
    public transient long f24797d;

    /* loaded from: classes2.dex */
    abstract class Itr<T> implements Iterator<T> {

        /* renamed from: a */
        public int f24798a;

        /* renamed from: b */
        public int f24799b = -1;

        /* renamed from: c */
        public int f24800c;

        public Itr() {
            this.f24798a = AbstractMapBasedMultiset.this.f24796c.mo17857c();
            this.f24800c = AbstractMapBasedMultiset.this.f24796c.f25429d;
        }

        /* renamed from: a */
        public abstract T mo18713a(int i);

        /* renamed from: a */
        public final void m18714a() {
            if (AbstractMapBasedMultiset.this.f24796c.f25429d != this.f24800c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m18714a();
            return this.f24798a >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T a = mo18713a(this.f24798a);
                int i = this.f24798a;
                this.f24799b = i;
                this.f24798a = AbstractMapBasedMultiset.this.f24796c.mo17852i(i);
                return a;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractMapBasedMultiset abstractMapBasedMultiset;
            m18714a();
            CollectPreconditions.m18681a(this.f24799b != -1);
            AbstractMapBasedMultiset.this.f24797d -= abstractMapBasedMultiset.f24796c.m17865j(this.f24799b);
            this.f24798a = AbstractMapBasedMultiset.this.f24796c.mo17859a(this.f24798a, this.f24799b);
            this.f24799b = -1;
            this.f24800c = AbstractMapBasedMultiset.this.f24796c.f25429d;
        }
    }

    public AbstractMapBasedMultiset(int i) {
        mo18223d(i);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public final int mo17621a(Object obj) {
        return this.f24796c.m17881a(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: b */
    public final int mo17613b(Object obj, int i) {
        if (i == 0) {
            return mo17621a(obj);
        }
        Preconditions.m19029a(i > 0, "occurrences cannot be negative: %s", i);
        int b = this.f24796c.m17875b(obj);
        if (b == -1) {
            return 0;
        }
        int e = this.f24796c.m17868e(b);
        if (e > i) {
            this.f24796c.m17877b(b, e - i);
        } else {
            this.f24796c.m17865j(b);
            i = e;
        }
        this.f24797d -= i;
        return e;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: c */
    public final int mo17611c(E e, int i) {
        if (i == 0) {
            return mo17621a(e);
        }
        boolean z = true;
        Preconditions.m19029a(i > 0, "occurrences cannot be negative: %s", i);
        int b = this.f24796c.m17875b(e);
        if (b == -1) {
            this.f24796c.m17880a((ObjectCountHashMap<E>) e, i);
            this.f24797d += i;
            return 0;
        }
        int e2 = this.f24796c.m17868e(b);
        long j = i;
        long j2 = e2 + j;
        if (j2 > 2147483647L) {
            z = false;
        }
        Preconditions.m19027a(z, "too many occurrences: %s", j2);
        this.f24796c.m17877b(b, (int) j2);
        this.f24797d += j;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f24796c.mo17861a();
        this.f24797d = 0L;
    }

    /* renamed from: d */
    public abstract void mo18223d(int i);

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: i */
    public final int mo17609i() {
        return this.f24796c.m17869e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public final Iterator<E> iterator() {
        return Multisets.m17921a((Multiset) this);
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: j */
    public final Iterator<E> mo17608j() {
        return new AbstractMapBasedMultiset<E>.Itr<E>() { // from class: com.google.common.collect.AbstractMapBasedMultiset.1
            @Override // com.google.common.collect.AbstractMapBasedMultiset.Itr
            /* renamed from: a */
            public E mo18713a(int i) {
                return AbstractMapBasedMultiset.this.f24796c.m17870d(i);
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: m */
    public final Iterator<Multiset.Entry<E>> mo17607m() {
        return new AbstractMapBasedMultiset<E>.Itr<Multiset.Entry<E>>() { // from class: com.google.common.collect.AbstractMapBasedMultiset.2
            @Override // com.google.common.collect.AbstractMapBasedMultiset.Itr
            /* renamed from: a */
            public Multiset.Entry<E> mo18713a(int i) {
                return AbstractMapBasedMultiset.this.f24796c.m17873c(i);
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final int size() {
        return Ints.m17124b(this.f24797d);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: a */
    public final int mo17620a(E e, int i) {
        CollectPreconditions.m18684a(i, "count");
        int c = i == 0 ? this.f24796c.m17872c(e) : this.f24796c.m17880a((ObjectCountHashMap<E>) e, i);
        this.f24797d += i - c;
        return c;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: a */
    public final boolean mo17619a(E e, int i, int i2) {
        CollectPreconditions.m18684a(i, "oldCount");
        CollectPreconditions.m18684a(i2, "newCount");
        int b = this.f24796c.m17875b(e);
        if (b == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.f24796c.m17880a((ObjectCountHashMap<E>) e, i2);
                this.f24797d += i2;
            }
            return true;
        } else if (this.f24796c.m17868e(b) != i) {
            return false;
        } else {
            if (i2 == 0) {
                this.f24796c.m17865j(b);
                this.f24797d -= i;
            } else {
                this.f24796c.m17877b(b, i2);
                this.f24797d += i2 - i;
            }
            return true;
        }
    }

    /* renamed from: a */
    public void m18715a(Multiset<? super E> multiset) {
        Preconditions.m19035a(multiset);
        int c = this.f24796c.mo17857c();
        while (c >= 0) {
            multiset.mo17611c((E) this.f24796c.m17870d(c), this.f24796c.m17868e(c));
            c = this.f24796c.mo17852i(c);
        }
    }
}
