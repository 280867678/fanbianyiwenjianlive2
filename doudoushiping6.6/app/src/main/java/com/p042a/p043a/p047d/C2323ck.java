package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2070al;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.ck */
/* loaded from: classes2.dex */
public class C2323ck<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4360d;

    /* renamed from: e */
    private final AbstractC2070al<? super T> f4361e;

    public C2323ck(Iterator<? extends T> it2, AbstractC2070al<? super T> alVar) {
        this.f4360d = it2;
        this.f4361e = alVar;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        this.f4181b = this.f4360d.hasNext() && (!this.f4182c || !this.f4361e.mo61213a((T) this.f4180a));
        if (this.f4181b) {
            this.f4180a = this.f4360d.next();
        }
    }
}
