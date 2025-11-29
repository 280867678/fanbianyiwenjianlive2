package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2134k;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.k */
/* loaded from: classes2.dex */
public class C2335k extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4389a;

    /* renamed from: b */
    private final AbstractC2134k f4390b;

    public C2335k(C2249f.AbstractC2250a aVar, AbstractC2134k kVar) {
        this.f4389a = aVar;
        this.f4390b = kVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4389a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        return this.f4390b.m68357a(this.f4389a.mo68125a());
    }
}
