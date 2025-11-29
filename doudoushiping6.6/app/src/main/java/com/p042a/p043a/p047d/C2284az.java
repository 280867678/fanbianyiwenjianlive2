package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2063ag;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.az */
/* loaded from: classes2.dex */
public class C2284az extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4259a;

    /* renamed from: b */
    private final AbstractC2063ag f4260b;

    public C2284az(C2249f.AbstractC2252c cVar, AbstractC2063ag agVar) {
        this.f4259a = cVar;
        this.f4260b = agVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4259a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        return this.f4260b.m68413a(this.f4259a.mo68005a());
    }
}
