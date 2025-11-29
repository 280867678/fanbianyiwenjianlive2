package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractIndexedListIterator<E> extends UnmodifiableListIterator<E> {

    /* renamed from: a */
    public final int f24768a;

    /* renamed from: b */
    public int f24769b;

    public AbstractIndexedListIterator(int i) {
        this(i, 0);
    }

    /* renamed from: a */
    public abstract E mo17732a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f24769b < this.f24768a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f24769b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i = this.f24769b;
            this.f24769b = i + 1;
            return mo17732a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f24769b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i = this.f24769b - 1;
            this.f24769b = i;
            return mo17732a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f24769b - 1;
    }

    public AbstractIndexedListIterator(int i, int i2) {
        Preconditions.m19022b(i2, i);
        this.f24768a = i;
        this.f24769b = i2;
    }
}
