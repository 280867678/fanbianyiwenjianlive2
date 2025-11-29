package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzee<E> extends zzfv<E> {

    /* renamed from: a */
    public final int f20422a;

    /* renamed from: b */
    public int f20423b;

    public zzee(int i, int i2) {
        zzdw.m23892b(i2, i);
        this.f20422a = i;
        this.f20423b = i2;
    }

    /* renamed from: a */
    public abstract E mo23844a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f20423b < this.f20422a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20423b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i = this.f20423b;
            this.f20423b = i + 1;
            return mo23844a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20423b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i = this.f20423b - 1;
            this.f20423b = i;
            return mo23844a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20423b - 1;
    }
}
