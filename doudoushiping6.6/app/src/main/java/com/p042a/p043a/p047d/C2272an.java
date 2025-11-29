package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2164v;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.an */
/* loaded from: classes2.dex */
public class C2272an extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final C2249f.AbstractC2251b f4230d;

    /* renamed from: e */
    private final AbstractC2164v f4231e;

    public C2272an(C2249f.AbstractC2251b bVar, AbstractC2164v vVar) {
        this.f4230d = bVar;
        this.f4231e = vVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        this.f4187b = this.f4230d.hasNext() && (!this.f4188c || !this.f4231e.mo68331a(this.f4186a));
        if (this.f4187b) {
            this.f4186a = this.f4230d.next().intValue();
        }
    }
}
