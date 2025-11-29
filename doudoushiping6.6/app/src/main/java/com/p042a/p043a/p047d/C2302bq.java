package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2070al;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.bq */
/* loaded from: classes2.dex */
public class C2302bq<T> implements Iterator<T> {

    /* renamed from: a */
    private final Iterator<? extends T> f4303a;

    /* renamed from: b */
    private final AbstractC2070al<? super T> f4304b;

    /* renamed from: c */
    private boolean f4305c;

    /* renamed from: d */
    private boolean f4306d;

    /* renamed from: e */
    private T f4307e;

    public C2302bq(Iterator<? extends T> it2, AbstractC2070al<? super T> alVar) {
        this.f4303a = it2;
        this.f4304b = alVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f4306d) {
            m68132a();
            this.f4306d = true;
        }
        return this.f4305c;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.f4306d) {
            this.f4305c = hasNext();
        }
        if (this.f4305c) {
            this.f4306d = false;
            return this.f4307e;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    private void m68132a() {
        while (this.f4303a.hasNext()) {
            this.f4307e = this.f4303a.next();
            if (this.f4304b.mo61213a((T) this.f4307e)) {
                this.f4305c = true;
                return;
            }
        }
        this.f4305c = false;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}
