package com.p042a.p043a.p046c;

import java.util.Iterator;

/* renamed from: com.a.a.c.b */
/* loaded from: classes2.dex */
public class C2242b<T> implements Iterator<T> {

    /* renamed from: a */
    private final Iterable<? extends T> f4178a;

    /* renamed from: b */
    private Iterator<? extends T> f4179b;

    public C2242b(Iterable<? extends T> iterable) {
        this.f4178a = iterable;
    }

    /* renamed from: a */
    private void m68189a() {
        if (this.f4179b == null) {
            this.f4179b = this.f4178a.iterator();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        m68189a();
        return this.f4179b.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        m68189a();
        return this.f4179b.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        m68189a();
        this.f4179b.remove();
    }
}
