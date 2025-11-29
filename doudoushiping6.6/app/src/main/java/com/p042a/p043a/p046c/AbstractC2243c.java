package com.p042a.p043a.p046c;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.c.c */
/* loaded from: classes2.dex */
public abstract class AbstractC2243c<T> implements Iterator<T> {

    /* renamed from: a */
    protected T f4180a;

    /* renamed from: b */
    protected boolean f4181b;

    /* renamed from: c */
    protected boolean f4182c;

    /* renamed from: a */
    protected abstract void mo68128a();

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f4182c) {
            mo68128a();
            this.f4182c = true;
        }
        return this.f4181b;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.f4182c) {
            hasNext();
        }
        if (this.f4181b) {
            T t = this.f4180a;
            mo68128a();
            if (!this.f4181b) {
                this.f4180a = null;
            }
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}
