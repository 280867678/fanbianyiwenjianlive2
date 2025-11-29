package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2070al;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.cm */
/* loaded from: classes2.dex */
public class C2325cm<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4364d;

    /* renamed from: e */
    private final AbstractC2070al<? super T> f4365e;

    public C2325cm(Iterator<? extends T> it2, AbstractC2070al<? super T> alVar) {
        this.f4364d = it2;
        this.f4365e = alVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        boolean z;
        if (this.f4364d.hasNext()) {
            AbstractC2070al<? super T> alVar = this.f4365e;
            T next = this.f4364d.next();
            this.f4180a = next;
            if (alVar.mo61213a(next)) {
                z = true;
                this.f4181b = z;
            }
        }
        z = false;
        this.f4181b = z;
    }
}
