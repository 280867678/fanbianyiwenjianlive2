package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2094b;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.cf */
/* loaded from: classes2.dex */
public class C2318cf<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4345d;

    /* renamed from: e */
    private final AbstractC2094b<T, T, T> f4346e;

    public C2318cf(Iterator<? extends T> it2, AbstractC2094b<T, T, T> bVar) {
        this.f4345d = it2;
        this.f4346e = bVar;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        this.f4181b = this.f4345d.hasNext();
        if (this.f4181b) {
            T next = this.f4345d.next();
            if (this.f4182c) {
                this.f4180a = this.f4346e.mo68377a(this.f4180a, next);
            } else {
                this.f4180a = next;
            }
        }
    }
}
