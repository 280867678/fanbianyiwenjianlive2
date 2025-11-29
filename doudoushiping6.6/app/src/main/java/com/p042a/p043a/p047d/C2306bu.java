package com.p042a.p043a.p047d;

import com.p042a.p043a.C2353g;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;
import java.util.Iterator;

/* renamed from: com.a.a.d.bu */
/* loaded from: classes2.dex */
public class C2306bu<T> extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final Iterator<? extends T> f4319d;

    /* renamed from: e */
    private final AbstractC2138m<? super T, ? extends C2353g> f4320e;

    /* renamed from: f */
    private C2249f.AbstractC2251b f4321f;

    public C2306bu(Iterator<? extends T> it2, AbstractC2138m<? super T, ? extends C2353g> mVar) {
        this.f4319d = it2;
        this.f4320e = mVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        C2249f.AbstractC2251b bVar = this.f4321f;
        if (bVar == null || !bVar.hasNext()) {
            while (this.f4319d.hasNext()) {
                C2249f.AbstractC2251b bVar2 = this.f4321f;
                if (bVar2 == null || !bVar2.hasNext()) {
                    C2353g a = this.f4320e.mo61126a(this.f4319d.next());
                    if (a != null) {
                        this.f4321f = a.m68082b();
                    }
                }
                C2249f.AbstractC2251b bVar3 = this.f4321f;
                if (bVar3 != null && bVar3.hasNext()) {
                    this.f4186a = this.f4321f.next().intValue();
                    this.f4187b = true;
                    return;
                }
            }
            this.f4187b = false;
            return;
        }
        this.f4186a = this.f4321f.next().intValue();
        this.f4187b = true;
    }
}
