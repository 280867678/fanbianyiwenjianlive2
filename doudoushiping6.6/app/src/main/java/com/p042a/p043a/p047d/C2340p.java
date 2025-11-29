package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2115e;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.p */
/* loaded from: classes2.dex */
public class C2340p extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final C2249f.AbstractC2250a f4399d;

    /* renamed from: e */
    private final double f4400e;

    /* renamed from: f */
    private final AbstractC2115e f4401f;

    public C2340p(C2249f.AbstractC2250a aVar, double d, AbstractC2115e eVar) {
        this.f4399d = aVar;
        this.f4400e = d;
        this.f4401f = eVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        if (!this.f4185c) {
            this.f4184b = true;
            this.f4183a = this.f4400e;
            return;
        }
        this.f4184b = this.f4399d.hasNext();
        if (this.f4184b) {
            this.f4183a = this.f4401f.mo68139a(this.f4183a, this.f4399d.next().doubleValue());
        }
    }
}
