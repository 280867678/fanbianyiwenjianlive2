package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.exoplayer2.util.vx */
/* loaded from: classes5.dex */
public final class C1981vx<T> extends AbstractC2017wx<T> implements Iterator<T>, AbstractC1476hu<C2122zs> {
    public int OooO0Oo;
    public Iterator<? extends T> OooO0o;
    public T OooO0o0;
    public AbstractC1476hu<? super C2122zs> OooO0oO;

    @Override // com.google.android.exoplayer2.util.AbstractC2017wx
    public Object OooO00o(T t, AbstractC1476hu<? super C2122zs> huVar) {
        this.OooO0o0 = t;
        this.OooO0Oo = 3;
        this.OooO0oO = huVar;
        Object OooO0OO = C1726ou.OooO0OO();
        C1726ou.OooO0OO();
        C2014wu.OooO0OO(huVar);
        C1726ou.OooO0OO();
        return OooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2017wx
    public Object OooO0OO(Iterator<? extends T> it, AbstractC1476hu<? super C2122zs> huVar) {
        if (!it.hasNext()) {
            return C2122zs.OooO00o;
        }
        this.OooO0o = it;
        this.OooO0Oo = 2;
        this.OooO0oO = huVar;
        Object OooO0OO = C1726ou.OooO0OO();
        C1726ou.OooO0OO();
        C2014wu.OooO0OO(huVar);
        C1726ou.OooO0OO();
        return OooO0OO;
    }

    public final Throwable OooO0o0() {
        int i = this.OooO0Oo;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.OooO0Oo);
    }

    public final T OooO0oO() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    public final void OooO0oo(AbstractC1476hu<? super C2122zs> huVar) {
        this.OooO0oO = huVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        return C1617lu.OooO0Oo;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i = this.OooO0Oo;
            if (i != 0) {
                if (i == 1) {
                    Iterator<? extends T> it = this.OooO0o;
                    C1907tw.OooO0OO(it);
                    if (it.hasNext()) {
                        this.OooO0Oo = 2;
                        return true;
                    }
                    this.OooO0o = null;
                } else if (i == 2 || i == 3) {
                    return true;
                } else {
                    if (i == 4) {
                        return false;
                    }
                    throw OooO0o0();
                }
            }
            this.OooO0Oo = 5;
            AbstractC1476hu<? super C2122zs> huVar = this.OooO0oO;
            C1907tw.OooO0OO(huVar);
            this.OooO0oO = null;
            C2122zs zsVar = C2122zs.OooO00o;
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            C1831rs.OooO00o(zsVar);
            huVar.resumeWith(zsVar);
        }
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.OooO0Oo;
        if (i == 0 || i == 1) {
            return OooO0oO();
        }
        if (i == 2) {
            this.OooO0Oo = 1;
            Iterator<? extends T> it = this.OooO0o;
            C1907tw.OooO0OO(it);
            return it.next();
        } else if (i == 3) {
            this.OooO0Oo = 0;
            T t = this.OooO0o0;
            this.OooO0o0 = null;
            return t;
        } else {
            throw OooO0o0();
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public void resumeWith(Object obj) {
        C1868ss.OooO0O0(obj);
        this.OooO0Oo = 4;
    }
}
