package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2094b;
import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.Iterator;

/* renamed from: com.a.a.d.co */
/* loaded from: classes2.dex */
public class C2327co<F, S, R> extends AbstractC2244d<R> {

    /* renamed from: a */
    private final Iterator<? extends F> f4368a;

    /* renamed from: b */
    private final Iterator<? extends S> f4369b;

    /* renamed from: c */
    private final AbstractC2094b<? super F, ? super S, ? extends R> f4370c;

    public C2327co(Iterator<? extends F> it2, Iterator<? extends S> it3, AbstractC2094b<? super F, ? super S, ? extends R> bVar) {
        this.f4368a = it2;
        this.f4369b = it3;
        this.f4370c = bVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4368a.hasNext() && this.f4369b.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public R mo68126a() {
        return this.f4370c.mo68377a((F) this.f4368a.next(), (S) this.f4369b.next());
    }
}
