package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2044aa;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bf */
/* loaded from: classes2.dex */
public class C2291bf extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final C2249f.AbstractC2252c f4275d;

    /* renamed from: e */
    private final long f4276e;

    /* renamed from: f */
    private final AbstractC2044aa f4277f;

    public C2291bf(C2249f.AbstractC2252c cVar, long j, AbstractC2044aa aaVar) {
        this.f4275d = cVar;
        this.f4276e = j;
        this.f4277f = aaVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        if (!this.f4191c) {
            this.f4190b = true;
            this.f4189a = this.f4276e;
            return;
        }
        this.f4190b = this.f4275d.hasNext();
        if (this.f4190b) {
            this.f4189a = this.f4277f.mo68004a(this.f4189a, this.f4275d.next().longValue());
        }
    }
}
