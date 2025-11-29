package com.google.common.collect;

import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class ForwardingIterator<T> extends ForwardingObject implements Iterator<T> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: delegate  reason: collision with other method in class */
    public abstract Iterator<T> mo1315delegate();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return mo1315delegate().hasNext();
    }

    /* renamed from: next */
    public T mo632next() {
        return mo1315delegate().next();
    }

    public void remove() {
        mo1315delegate().remove();
    }
}
