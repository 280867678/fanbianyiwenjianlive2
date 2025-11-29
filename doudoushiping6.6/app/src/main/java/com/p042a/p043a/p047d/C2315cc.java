package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2102be;
import com.p042a.p043a.p046c.C2249f;
import java.util.Iterator;

/* renamed from: com.a.a.d.cc */
/* loaded from: classes2.dex */
public class C2315cc<T> extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final Iterator<? extends T> f4339a;

    /* renamed from: b */
    private final AbstractC2102be<? super T> f4340b;

    public C2315cc(Iterator<? extends T> it2, AbstractC2102be<? super T> beVar) {
        this.f4339a = it2;
        this.f4340b = beVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4339a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        return this.f4340b.mo68053a((T) this.f4339a.next());
    }
}
