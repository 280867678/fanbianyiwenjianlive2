package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2045ab;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bb */
/* loaded from: classes2.dex */
public class C2287bb extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4266a;

    /* renamed from: b */
    private final AbstractC2045ab f4267b;

    public C2287bb(C2249f.AbstractC2252c cVar, AbstractC2045ab abVar) {
        this.f4266a = cVar;
        this.f4267b = abVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4266a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        long a = this.f4266a.mo68005a();
        this.f4267b.mo68234a(a);
        return a;
    }
}
