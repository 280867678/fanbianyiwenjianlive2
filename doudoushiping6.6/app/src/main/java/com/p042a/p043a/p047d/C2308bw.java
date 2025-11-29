package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p046c.AbstractC2244d;

/* renamed from: com.a.a.d.bw */
/* loaded from: classes2.dex */
public class C2308bw<T> extends AbstractC2244d<T> {

    /* renamed from: a */
    private final AbstractC2078am<T> f4325a;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }

    public C2308bw(AbstractC2078am<T> amVar) {
        this.f4325a = amVar;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public T mo68126a() {
        return this.f4325a.mo68267b();
    }
}
