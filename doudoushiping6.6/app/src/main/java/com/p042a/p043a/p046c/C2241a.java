package com.p042a.p043a.p046c;

import java.util.Iterator;

/* renamed from: com.a.a.c.a */
/* loaded from: classes2.dex */
public class C2241a<T> implements Iterator<T> {

    /* renamed from: a */
    private final Iterator<? extends T> f4175a;

    /* renamed from: b */
    private final int f4176b;

    /* renamed from: c */
    private int f4177c;

    public C2241a(Iterator<? extends T> it2) {
        this(0, 1, it2);
    }

    public C2241a(int i, int i2, Iterator<? extends T> it2) {
        this.f4175a = it2;
        this.f4176b = i2;
        this.f4177c = i;
    }

    /* renamed from: a */
    public int m68190a() {
        return this.f4177c;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4175a.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        T next = this.f4175a.next();
        this.f4177c += this.f4176b;
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f4175a.remove();
    }
}
