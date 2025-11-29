package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2174x;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ad */
/* loaded from: classes2.dex */
public class C2262ad extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4206a;

    /* renamed from: b */
    private final AbstractC2174x f4207b;

    public C2262ad(C2249f.AbstractC2251b bVar, AbstractC2174x xVar) {
        this.f4206a = bVar;
        this.f4207b = xVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4206a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        return this.f4207b.m68328a(this.f4206a.mo68056a());
    }
}
