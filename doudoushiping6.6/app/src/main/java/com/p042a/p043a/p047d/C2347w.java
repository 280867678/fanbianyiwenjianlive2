package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2164v;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.w */
/* loaded from: classes2.dex */
public class C2347w extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final C2249f.AbstractC2251b f4417d;

    /* renamed from: e */
    private final AbstractC2164v f4418e;

    public C2347w(C2249f.AbstractC2251b bVar, AbstractC2164v vVar) {
        this.f4417d = bVar;
        this.f4418e = vVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        if (!this.f4188c) {
            do {
                boolean hasNext = this.f4417d.hasNext();
                this.f4187b = hasNext;
                if (hasNext) {
                    this.f4186a = this.f4417d.next().intValue();
                }
            } while (this.f4418e.mo68331a(this.f4186a));
            return;
        }
        this.f4187b = this.f4187b && this.f4417d.hasNext();
        if (this.f4187b) {
            this.f4186a = this.f4417d.next().intValue();
        }
    }
}
