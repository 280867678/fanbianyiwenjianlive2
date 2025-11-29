package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2120g;
import com.p042a.p043a.p046c.AbstractC2244d;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.l */
/* loaded from: classes2.dex */
public class C2336l<R> extends AbstractC2244d<R> {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4391a;

    /* renamed from: b */
    private final AbstractC2120g<? extends R> f4392b;

    public C2336l(C2249f.AbstractC2250a aVar, AbstractC2120g<? extends R> gVar) {
        this.f4391a = aVar;
        this.f4392b = gVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4391a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public R mo68126a() {
        return this.f4392b.mo68368a(this.f4391a.mo68125a());
    }
}
