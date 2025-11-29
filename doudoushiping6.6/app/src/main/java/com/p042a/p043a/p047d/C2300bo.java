package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2070al;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.bo */
/* loaded from: classes2.dex */
public class C2300bo<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4299d;

    /* renamed from: e */
    private final AbstractC2070al<? super T> f4300e;

    public C2300bo(Iterator<? extends T> it2, AbstractC2070al<? super T> alVar) {
        this.f4299d = it2;
        this.f4300e = alVar;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        if (!this.f4182c) {
            do {
                boolean hasNext = this.f4299d.hasNext();
                this.f4181b = hasNext;
                if (hasNext) {
                    this.f4180a = this.f4299d.next();
                }
            } while (this.f4300e.mo61213a((T) this.f4180a));
            return;
        }
        this.f4181b = this.f4181b && this.f4299d.hasNext();
        if (this.f4181b) {
            this.f4180a = this.f4299d.next();
        }
    }
}
