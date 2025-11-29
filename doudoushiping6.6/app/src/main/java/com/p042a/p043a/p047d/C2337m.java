package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2116f;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.m */
/* loaded from: classes2.dex */
public class C2337m extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4393a;

    /* renamed from: b */
    private final AbstractC2116f f4394b;

    public C2337m(C2249f.AbstractC2250a aVar, AbstractC2116f fVar) {
        this.f4393a = aVar;
        this.f4394b = fVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4393a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        double a = this.f4393a.mo68125a();
        this.f4394b.mo68247a(a);
        return a;
    }
}
