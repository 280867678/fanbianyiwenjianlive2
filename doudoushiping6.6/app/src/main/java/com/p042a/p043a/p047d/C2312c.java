package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2123h;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.c */
/* loaded from: classes2.dex */
public class C2312c extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final C2249f.AbstractC2250a f4333d;

    /* renamed from: e */
    private final AbstractC2123h f4334e;

    public C2312c(C2249f.AbstractC2250a aVar, AbstractC2123h hVar) {
        this.f4333d = aVar;
        this.f4334e = hVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        if (!this.f4185c) {
            do {
                boolean hasNext = this.f4333d.hasNext();
                this.f4184b = hasNext;
                if (hasNext) {
                    this.f4183a = this.f4333d.next().doubleValue();
                }
            } while (this.f4334e.mo68361a(this.f4183a));
            return;
        }
        this.f4184b = this.f4184b && this.f4333d.hasNext();
        if (this.f4184b) {
            this.f4183a = this.f4333d.next().doubleValue();
        }
    }
}
