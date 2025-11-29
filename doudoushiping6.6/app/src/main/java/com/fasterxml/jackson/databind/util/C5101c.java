package com.fasterxml.jackson.databind.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.fasterxml.jackson.databind.util.c */
/* loaded from: classes3.dex */
public class C5101c<T> implements Iterable<T>, Iterator<T> {

    /* renamed from: a */
    private final T[] f15053a;

    /* renamed from: b */
    private int f15054b = 0;

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this;
    }

    public C5101c(T[] tArr) {
        this.f15053a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15054b < this.f15053a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.f15054b;
        T[] tArr = this.f15053a;
        if (i < tArr.length) {
            this.f15054b = i + 1;
            return tArr[i];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
