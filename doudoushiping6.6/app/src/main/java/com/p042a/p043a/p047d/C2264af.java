package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2161u;
import com.p042a.p043a.p046c.AbstractC2244d;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.af */
/* loaded from: classes2.dex */
public class C2264af<R> extends AbstractC2244d<R> {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4210a;

    /* renamed from: b */
    private final AbstractC2161u<? extends R> f4211b;

    public C2264af(C2249f.AbstractC2251b bVar, AbstractC2161u<? extends R> uVar) {
        this.f4210a = bVar;
        this.f4211b = uVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4210a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public R mo68126a() {
        return this.f4211b.mo67813b(this.f4210a.mo68056a());
    }
}
