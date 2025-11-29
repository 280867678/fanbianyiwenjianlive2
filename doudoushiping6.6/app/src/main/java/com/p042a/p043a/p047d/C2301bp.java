package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2153r;
import com.p042a.p043a.p046c.AbstractC2243c;
import com.p042a.p043a.p046c.C2241a;

/* renamed from: com.a.a.d.bp */
/* loaded from: classes2.dex */
public class C2301bp<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final C2241a<? extends T> f4301d;

    /* renamed from: e */
    private final AbstractC2153r<? super T> f4302e;

    public C2301bp(C2241a<? extends T> aVar, AbstractC2153r<? super T> rVar) {
        this.f4301d = aVar;
        this.f4302e = rVar;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        int a;
        if (!this.f4182c) {
            do {
                boolean hasNext = this.f4301d.hasNext();
                this.f4181b = hasNext;
                if (hasNext) {
                    a = this.f4301d.m68190a();
                    this.f4180a = this.f4301d.next();
                }
            } while (this.f4302e.mo68343a(a, (T) this.f4180a));
            return;
        }
        this.f4181b = this.f4181b && this.f4301d.hasNext();
        if (this.f4181b) {
            this.f4180a = this.f4301d.next();
        }
    }
}
