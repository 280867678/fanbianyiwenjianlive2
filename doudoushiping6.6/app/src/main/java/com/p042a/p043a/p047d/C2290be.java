package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2044aa;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.be */
/* loaded from: classes2.dex */
public class C2290be extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final C2249f.AbstractC2252c f4273d;

    /* renamed from: e */
    private final AbstractC2044aa f4274e;

    public C2290be(C2249f.AbstractC2252c cVar, AbstractC2044aa aaVar) {
        this.f4273d = cVar;
        this.f4274e = aaVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        this.f4190b = this.f4273d.hasNext();
        if (this.f4190b) {
            long a = this.f4273d.mo68005a();
            if (this.f4191c) {
                this.f4189a = this.f4274e.mo68004a(this.f4189a, a);
            } else {
                this.f4189a = a;
            }
        }
    }
}
