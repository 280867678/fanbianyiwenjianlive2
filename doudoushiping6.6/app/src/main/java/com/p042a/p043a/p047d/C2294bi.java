package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2052ad;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bi */
/* loaded from: classes2.dex */
public class C2294bi extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final C2249f.AbstractC2252c f4284d;

    /* renamed from: e */
    private final AbstractC2052ad f4285e;

    public C2294bi(C2249f.AbstractC2252c cVar, AbstractC2052ad adVar) {
        this.f4284d = cVar;
        this.f4285e = adVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        this.f4190b = this.f4284d.hasNext() && (!this.f4191c || !this.f4285e.mo68417a(this.f4189a));
        if (this.f4190b) {
            this.f4189a = this.f4284d.next().longValue();
        }
    }
}
