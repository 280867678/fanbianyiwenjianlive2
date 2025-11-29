package org.dom4j.tree;

import java.util.Iterator;

/* renamed from: org.dom4j.tree.i */
/* loaded from: classes.dex */
public class C20462i<T> implements Iterator<T> {

    /* renamed from: a */
    private boolean f63025a = true;

    /* renamed from: b */
    private T f63026b;

    public C20462i(T t) {
        this.f63026b = t;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f63025a;
    }

    @Override // java.util.Iterator
    public T next() {
        T t = this.f63026b;
        this.f63026b = null;
        this.f63025a = false;
        return t;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is not supported by this iterator");
    }
}
