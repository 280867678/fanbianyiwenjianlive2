package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2153r;
import com.p042a.p043a.p046c.C2241a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.br */
/* loaded from: classes2.dex */
public class C2303br<T> implements Iterator<T> {

    /* renamed from: a */
    private final C2241a<? extends T> f4308a;

    /* renamed from: b */
    private final AbstractC2153r<? super T> f4309b;

    /* renamed from: c */
    private boolean f4310c;

    /* renamed from: d */
    private boolean f4311d;

    /* renamed from: e */
    private T f4312e;

    public C2303br(C2241a<? extends T> aVar, AbstractC2153r<? super T> rVar) {
        this.f4308a = aVar;
        this.f4309b = rVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f4311d) {
            m68131a();
            this.f4311d = true;
        }
        return this.f4310c;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.f4311d) {
            this.f4310c = hasNext();
        }
        if (this.f4310c) {
            this.f4311d = false;
            return this.f4312e;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    private void m68131a() {
        while (this.f4308a.hasNext()) {
            int a = this.f4308a.m68190a();
            this.f4312e = this.f4308a.next();
            if (this.f4309b.mo68343a(a, (T) this.f4312e)) {
                this.f4310c = true;
                return;
            }
        }
        this.f4310c = false;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}
