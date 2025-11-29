package com;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: ۖۢۖۢۖۖۢۖۖۢۖۢۢۖۖۖۖۖۢۖۢۢۖۢۢۖۖۖۖۢ */
/* renamed from: com.hB */
/* loaded from: classes6.dex */
public final class C7550hB<T> implements Iterator<T> {

    /* renamed from: a */
    public final int f25260a;

    /* renamed from: b */
    public int f25261b;

    /* renamed from: c */
    public int f25262c;

    /* renamed from: d */
    public boolean f25263d = false;

    /* renamed from: e */
    public final /* synthetic */ AbstractC4551eE f25264e;

    public C7550hB(AbstractC4551eE eEVar, int i) {
        this.f25264e = eEVar;
        this.f25260a = i;
        this.f25261b = eEVar.m55427c();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f25262c < this.f25261b;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            T t = (T) this.f25264e.m55437a(this.f25262c, this.f25260a);
            this.f25262c++;
            this.f25263d = true;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.f25263d) {
            int i = this.f25262c - 1;
            this.f25262c = i;
            this.f25261b--;
            this.f25263d = false;
            this.f25264e.m55438a(i);
            return;
        }
        throw new IllegalStateException();
    }
}
