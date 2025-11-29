package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2101bd;
import com.p042a.p043a.p046c.C2249f;
import java.util.Iterator;

/* renamed from: com.a.a.d.cb */
/* loaded from: classes2.dex */
public class C2314cb<T> extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final Iterator<? extends T> f4337a;

    /* renamed from: b */
    private final AbstractC2101bd<? super T> f4338b;

    public C2314cb(Iterator<? extends T> it2, AbstractC2101bd<? super T> bdVar) {
        this.f4337a = it2;
        this.f4338b = bdVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4337a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        return this.f4338b.mo68137a((T) this.f4337a.next());
    }
}
