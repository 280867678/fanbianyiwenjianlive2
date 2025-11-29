package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.bm */
/* loaded from: classes2.dex */
public class C2298bm<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4294d;

    /* renamed from: e */
    private final Iterator<? extends T> f4295e;

    /* renamed from: f */
    private boolean f4296f = true;

    public C2298bm(Iterator<? extends T> it2, Iterator<? extends T> it3) {
        this.f4294d = it2;
        this.f4295e = it3;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        if (this.f4296f) {
            if (this.f4294d.hasNext()) {
                this.f4180a = this.f4294d.next();
                this.f4181b = true;
                return;
            }
            this.f4296f = false;
        }
        if (this.f4295e.hasNext()) {
            this.f4180a = this.f4295e.next();
            this.f4181b = true;
            return;
        }
        this.f4181b = false;
    }
}
