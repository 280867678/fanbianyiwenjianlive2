package com.p042a.p043a.p047d;

import com.p042a.p043a.C2358h;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;
import java.util.Iterator;

/* renamed from: com.a.a.d.bv */
/* loaded from: classes2.dex */
public class C2307bv<T> extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final Iterator<? extends T> f4322d;

    /* renamed from: e */
    private final AbstractC2138m<? super T, ? extends C2358h> f4323e;

    /* renamed from: f */
    private C2249f.AbstractC2252c f4324f;

    public C2307bv(Iterator<? extends T> it2, AbstractC2138m<? super T, ? extends C2358h> mVar) {
        this.f4322d = it2;
        this.f4323e = mVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        C2249f.AbstractC2252c cVar = this.f4324f;
        if (cVar == null || !cVar.hasNext()) {
            while (this.f4322d.hasNext()) {
                C2249f.AbstractC2252c cVar2 = this.f4324f;
                if (cVar2 == null || !cVar2.hasNext()) {
                    C2358h a = this.f4323e.mo61126a(this.f4322d.next());
                    if (a != null) {
                        this.f4324f = a.m68031b();
                    }
                }
                C2249f.AbstractC2252c cVar3 = this.f4324f;
                if (cVar3 != null && cVar3.hasNext()) {
                    this.f4189a = this.f4324f.next().longValue();
                    this.f4190b = true;
                    return;
                }
            }
            this.f4190b = false;
            return;
        }
        this.f4189a = this.f4324f.next().longValue();
        this.f4190b = true;
    }
}
