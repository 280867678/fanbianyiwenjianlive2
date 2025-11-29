package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2156s;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ak */
/* loaded from: classes2.dex */
public class C2269ak extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final C2249f.AbstractC2251b f4221d;

    /* renamed from: e */
    private final int f4222e;

    /* renamed from: f */
    private final AbstractC2156s f4223f;

    public C2269ak(C2249f.AbstractC2251b bVar, int i, AbstractC2156s sVar) {
        this.f4221d = bVar;
        this.f4222e = i;
        this.f4223f = sVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        if (!this.f4188c) {
            this.f4187b = true;
            this.f4186a = this.f4222e;
            return;
        }
        this.f4187b = this.f4221d.hasNext();
        if (this.f4187b) {
            this.f4186a = this.f4223f.mo68055a(this.f4186a, this.f4221d.next().intValue());
        }
    }
}
