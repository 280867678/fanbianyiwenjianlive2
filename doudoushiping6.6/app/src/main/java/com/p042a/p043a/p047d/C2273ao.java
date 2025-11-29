package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2164v;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ao */
/* loaded from: classes2.dex */
public class C2273ao extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final C2249f.AbstractC2251b f4232d;

    /* renamed from: e */
    private final AbstractC2164v f4233e;

    public C2273ao(C2249f.AbstractC2251b bVar, AbstractC2164v vVar) {
        this.f4232d = bVar;
        this.f4233e = vVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        boolean z;
        if (this.f4232d.hasNext()) {
            AbstractC2164v vVar = this.f4233e;
            int intValue = this.f4232d.next().intValue();
            this.f4186a = intValue;
            if (vVar.mo68331a(intValue)) {
                z = true;
                this.f4187b = z;
            }
        }
        z = false;
        this.f4187b = z;
    }
}
