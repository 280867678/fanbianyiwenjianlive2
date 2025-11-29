package org.dom4j.tree;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: org.dom4j.tree.e */
/* loaded from: classes.dex */
public abstract class AbstractC20458e<T> implements Iterator<T> {

    /* renamed from: a */
    protected Iterator<T> f63011a;

    /* renamed from: b */
    private T f63012b;

    /* renamed from: c */
    private boolean f63013c = true;

    /* renamed from: a */
    protected abstract boolean mo6103a(T t);

    public AbstractC20458e(Iterator<T> it2) {
        this.f63011a = it2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f63013c) {
            this.f63012b = m6104a();
            this.f63013c = false;
        }
        return this.f63012b != null;
    }

    @Override // java.util.Iterator
    public T next() throws NoSuchElementException {
        if (hasNext()) {
            T t = this.f63012b;
            this.f63012b = m6104a();
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    protected T m6104a() {
        if (this.f63011a != null) {
            while (this.f63011a.hasNext()) {
                T next = this.f63011a.next();
                if (next != null && mo6103a(next)) {
                    return next;
                }
            }
            this.f63011a = null;
        }
        return null;
    }
}
