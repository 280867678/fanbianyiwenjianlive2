package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2153r;
import com.p042a.p043a.p046c.AbstractC2243c;
import com.p042a.p043a.p046c.C2241a;

/* renamed from: com.a.a.d.cn */
/* loaded from: classes2.dex */
public class C2326cn<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final C2241a<? extends T> f4366d;

    /* renamed from: e */
    private final AbstractC2153r<? super T> f4367e;

    public C2326cn(C2241a<? extends T> aVar, AbstractC2153r<? super T> rVar) {
        this.f4366d = aVar;
        this.f4367e = rVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        boolean z;
        if (this.f4366d.hasNext()) {
            AbstractC2153r<? super T> rVar = this.f4367e;
            int a = this.f4366d.m68190a();
            T next = this.f4366d.next();
            this.f4180a = next;
            if (rVar.mo68343a(a, next)) {
                z = true;
                this.f4181b = z;
            }
        }
        z = false;
        this.f4181b = z;
    }
}
