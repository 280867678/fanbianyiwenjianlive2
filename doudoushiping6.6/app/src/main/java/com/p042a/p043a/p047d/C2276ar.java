package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2052ad;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ar */
/* loaded from: classes2.dex */
public class C2276ar extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final C2249f.AbstractC2252c f4239d;

    /* renamed from: e */
    private final AbstractC2052ad f4240e;

    public C2276ar(C2249f.AbstractC2252c cVar, AbstractC2052ad adVar) {
        this.f4239d = cVar;
        this.f4240e = adVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        if (!this.f4191c) {
            do {
                boolean hasNext = this.f4239d.hasNext();
                this.f4190b = hasNext;
                if (hasNext) {
                    this.f4189a = this.f4239d.next().longValue();
                }
            } while (this.f4240e.mo68417a(this.f4189a));
            return;
        }
        this.f4190b = this.f4190b && this.f4239d.hasNext();
        if (this.f4190b) {
            this.f4189a = this.f4239d.next().longValue();
        }
    }
}
