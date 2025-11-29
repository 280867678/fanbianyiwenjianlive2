package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2123h;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.t */
/* loaded from: classes2.dex */
public class C2344t extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final C2249f.AbstractC2250a f4410d;

    /* renamed from: e */
    private final AbstractC2123h f4411e;

    public C2344t(C2249f.AbstractC2250a aVar, AbstractC2123h hVar) {
        this.f4410d = aVar;
        this.f4411e = hVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        boolean z;
        if (this.f4410d.hasNext()) {
            AbstractC2123h hVar = this.f4411e;
            double doubleValue = this.f4410d.next().doubleValue();
            this.f4183a = doubleValue;
            if (hVar.mo68361a(doubleValue)) {
                z = true;
                this.f4184b = z;
            }
        }
        z = false;
        this.f4184b = z;
    }
}
