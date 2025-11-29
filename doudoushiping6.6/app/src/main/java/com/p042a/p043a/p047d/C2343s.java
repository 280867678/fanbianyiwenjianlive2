package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2123h;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.s */
/* loaded from: classes2.dex */
public class C2343s extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final C2249f.AbstractC2250a f4408d;

    /* renamed from: e */
    private final AbstractC2123h f4409e;

    public C2343s(C2249f.AbstractC2250a aVar, AbstractC2123h hVar) {
        this.f4408d = aVar;
        this.f4409e = hVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        this.f4184b = this.f4408d.hasNext() && (!this.f4185c || !this.f4409e.mo68361a(this.f4183a));
        if (this.f4184b) {
            this.f4183a = this.f4408d.next().doubleValue();
        }
    }
}
