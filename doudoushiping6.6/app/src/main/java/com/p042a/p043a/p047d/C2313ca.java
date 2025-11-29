package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2150q;
import com.p042a.p043a.p046c.AbstractC2244d;
import com.p042a.p043a.p046c.C2241a;

/* renamed from: com.a.a.d.ca */
/* loaded from: classes2.dex */
public class C2313ca<T, R> extends AbstractC2244d<R> {

    /* renamed from: a */
    private final C2241a<? extends T> f4335a;

    /* renamed from: b */
    private final AbstractC2150q<? super T, ? extends R> f4336b;

    public C2313ca(C2241a<? extends T> aVar, AbstractC2150q<? super T, ? extends R> qVar) {
        this.f4335a = aVar;
        this.f4336b = qVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4335a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public R mo68126a() {
        return this.f4336b.mo67816b(this.f4335a.m68190a(), (T) this.f4335a.next());
    }
}
