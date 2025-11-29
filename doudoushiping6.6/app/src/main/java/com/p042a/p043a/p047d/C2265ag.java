package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2157t;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ag */
/* loaded from: classes2.dex */
public class C2265ag extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4212a;

    /* renamed from: b */
    private final AbstractC2157t f4213b;

    public C2265ag(C2249f.AbstractC2251b bVar, AbstractC2157t tVar) {
        this.f4212a = bVar;
        this.f4213b = tVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4212a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        int a = this.f4212a.mo68056a();
        this.f4213b.mo68241a(a);
        return a;
    }
}
