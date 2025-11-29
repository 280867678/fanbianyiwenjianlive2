package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.Iterator;

/* renamed from: com.a.a.d.bz */
/* loaded from: classes2.dex */
public class C2311bz<T, R> extends AbstractC2244d<R> {

    /* renamed from: a */
    private final Iterator<? extends T> f4331a;

    /* renamed from: b */
    private final AbstractC2138m<? super T, ? extends R> f4332b;

    public C2311bz(Iterator<? extends T> it2, AbstractC2138m<? super T, ? extends R> mVar) {
        this.f4331a = it2;
        this.f4332b = mVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4331a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public R mo68126a() {
        return this.f4332b.mo61126a((T) this.f4331a.next());
    }
}
