package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2133j;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.j */
/* loaded from: classes2.dex */
public class C2334j extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4387a;

    /* renamed from: b */
    private final AbstractC2133j f4388b;

    public C2334j(C2249f.AbstractC2250a aVar, AbstractC2133j jVar) {
        this.f4387a = aVar;
        this.f4388b = jVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4387a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        return this.f4388b.m68358a(this.f4387a.mo68125a());
    }
}
