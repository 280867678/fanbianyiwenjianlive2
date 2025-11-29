package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2153r;
import com.p042a.p043a.p046c.AbstractC2243c;
import com.p042a.p043a.p046c.C2241a;

/* renamed from: com.a.a.d.cl */
/* loaded from: classes2.dex */
public class C2324cl<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final C2241a<? extends T> f4362d;

    /* renamed from: e */
    private final AbstractC2153r<? super T> f4363e;

    public C2324cl(C2241a<? extends T> aVar, AbstractC2153r<? super T> rVar) {
        this.f4362d = aVar;
        this.f4363e = rVar;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        this.f4181b = this.f4362d.hasNext() && (!this.f4182c || !this.f4363e.mo68343a(this.f4362d.m68190a(), (T) this.f4180a));
        if (this.f4181b) {
            this.f4180a = this.f4362d.next();
        }
    }
}
