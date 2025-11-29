package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2049ac;
import com.p042a.p043a.p046c.AbstractC2244d;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ba */
/* loaded from: classes2.dex */
public class C2286ba<R> extends AbstractC2244d<R> {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4264a;

    /* renamed from: b */
    private final AbstractC2049ac<? extends R> f4265b;

    public C2286ba(C2249f.AbstractC2252c cVar, AbstractC2049ac<? extends R> acVar) {
        this.f4264a = cVar;
        this.f4265b = acVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4264a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public R mo68126a() {
        return this.f4265b.mo68424a(this.f4264a.mo68005a());
    }
}
