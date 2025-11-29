package tencent.p092c9;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import tencent.p682v7.AnimatorSetCompat;

/* JADX WARN: Incorrect class signature, class is equals to this class: <E:Ljava/lang/Object;>Ltencent/c9/a<TE;>; */
/* renamed from: tencent.c9.a */
/* loaded from: classes.dex */
public abstract class AbstractIndexedListIterator<E> extends UnmodifiableIterator implements ListIterator {

    /* renamed from: a */
    public final int f6658a;

    /* renamed from: b */
    public int f6659b;

    public AbstractIndexedListIterator(int i, int i2) {
        AnimatorSetCompat.m2332l(i2, i);
        this.f6658a = i;
        this.f6659b = i2;
    }

    /* renamed from: a */
    public abstract E mo9385a(int i);

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6659b < this.f6658a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6659b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i = this.f6659b;
            this.f6659b = i + 1;
            return mo9385a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6659b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i = this.f6659b - 1;
            this.f6659b = i;
            return mo9385a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6659b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
