package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2111d;
import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.Iterator;

/* renamed from: com.a.a.d.ce */
/* loaded from: classes2.dex */
public class C2317ce<T> extends AbstractC2244d<T> {

    /* renamed from: a */
    private final Iterator<? extends T> f4343a;

    /* renamed from: b */
    private final AbstractC2111d<? super T> f4344b;

    public C2317ce(Iterator<? extends T> it2, AbstractC2111d<? super T> dVar) {
        this.f4343a = it2;
        this.f4344b = dVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4343a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public T mo68126a() {
        T next = this.f4343a.next();
        this.f4344b.mo61113a(next);
        return next;
    }
}
