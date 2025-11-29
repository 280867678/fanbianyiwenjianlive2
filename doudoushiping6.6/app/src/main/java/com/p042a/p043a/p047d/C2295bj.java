package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2052ad;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bj */
/* loaded from: classes2.dex */
public class C2295bj extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final C2249f.AbstractC2252c f4286d;

    /* renamed from: e */
    private final AbstractC2052ad f4287e;

    public C2295bj(C2249f.AbstractC2252c cVar, AbstractC2052ad adVar) {
        this.f4286d = cVar;
        this.f4287e = adVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        boolean z;
        if (this.f4286d.hasNext()) {
            AbstractC2052ad adVar = this.f4287e;
            long longValue = this.f4286d.next().longValue();
            this.f4189a = longValue;
            if (adVar.mo68417a(longValue)) {
                z = true;
                this.f4190b = z;
            }
        }
        z = false;
        this.f4190b = z;
    }
}
