package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2062af;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ay */
/* loaded from: classes2.dex */
public class C2283ay extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4257a;

    /* renamed from: b */
    private final AbstractC2062af f4258b;

    public C2283ay(C2249f.AbstractC2252c cVar, AbstractC2062af afVar) {
        this.f4257a = cVar;
        this.f4258b = afVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4257a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        return this.f4258b.m68414a(this.f4257a.mo68005a());
    }
}
