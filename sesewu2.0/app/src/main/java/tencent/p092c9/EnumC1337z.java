package tencent.p092c9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: Iterators.java */
/* renamed from: tencent.c9.z */
/* loaded from: classes.dex */
public enum EnumC1337z implements Iterator<Object> {
    INSTANCE;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        AnimatorSetCompat.m2328n(false);
    }
}
