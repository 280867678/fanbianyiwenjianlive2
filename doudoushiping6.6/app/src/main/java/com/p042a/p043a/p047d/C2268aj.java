package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2156s;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.aj */
/* loaded from: classes2.dex */
public class C2268aj extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final C2249f.AbstractC2251b f4219d;

    /* renamed from: e */
    private final AbstractC2156s f4220e;

    public C2268aj(C2249f.AbstractC2251b bVar, AbstractC2156s sVar) {
        this.f4219d = bVar;
        this.f4220e = sVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        this.f4187b = this.f4219d.hasNext();
        if (this.f4187b) {
            int intValue = this.f4219d.next().intValue();
            if (this.f4188c) {
                this.f4186a = this.f4220e.mo68055a(this.f4186a, intValue);
            } else {
                this.f4186a = intValue;
            }
        }
    }
}
