package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2064ah;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ax */
/* loaded from: classes2.dex */
public class C2282ax extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4255a;

    /* renamed from: b */
    private final AbstractC2064ah f4256b;

    public C2282ax(C2249f.AbstractC2252c cVar, AbstractC2064ah ahVar) {
        this.f4255a = cVar;
        this.f4256b = ahVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4255a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        return this.f4256b.mo68411a(this.f4255a.mo68005a());
    }
}
