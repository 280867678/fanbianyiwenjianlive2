package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2175y;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ae */
/* loaded from: classes2.dex */
public class C2263ae extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4208a;

    /* renamed from: b */
    private final AbstractC2175y f4209b;

    public C2263ae(C2249f.AbstractC2251b bVar, AbstractC2175y yVar) {
        this.f4208a = bVar;
        this.f4209b = yVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4208a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        return this.f4209b.m68327a(this.f4208a.mo68056a());
    }
}
