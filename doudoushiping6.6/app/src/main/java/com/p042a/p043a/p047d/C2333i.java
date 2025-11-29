package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2135l;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.i */
/* loaded from: classes2.dex */
public class C2333i extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4385a;

    /* renamed from: b */
    private final AbstractC2135l f4386b;

    public C2333i(C2249f.AbstractC2250a aVar, AbstractC2135l lVar) {
        this.f4385a = aVar;
        this.f4386b = lVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4385a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        return this.f4386b.mo68355a(this.f4385a.mo68125a());
    }
}
