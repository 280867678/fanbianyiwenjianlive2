package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2115e;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.o */
/* loaded from: classes2.dex */
public class C2339o extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final C2249f.AbstractC2250a f4397d;

    /* renamed from: e */
    private final AbstractC2115e f4398e;

    public C2339o(C2249f.AbstractC2250a aVar, AbstractC2115e eVar) {
        this.f4397d = aVar;
        this.f4398e = eVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        this.f4184b = this.f4397d.hasNext();
        if (this.f4184b) {
            double a = this.f4397d.mo68125a();
            if (this.f4185c) {
                this.f4183a = this.f4398e.mo68139a(this.f4183a, a);
            } else {
                this.f4183a = a;
            }
        }
    }
}
