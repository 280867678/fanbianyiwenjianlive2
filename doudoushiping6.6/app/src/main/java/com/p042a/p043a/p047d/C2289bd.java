package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bd */
/* loaded from: classes2.dex */
public class C2289bd extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4271a;

    /* renamed from: b */
    private final int f4272b;

    public C2289bd(C2249f.AbstractC2252c cVar, int i) {
        this.f4271a = cVar;
        this.f4272b = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4271a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        long a = this.f4271a.mo68005a();
        for (int i = 1; i < this.f4272b && this.f4271a.hasNext(); i++) {
            this.f4271a.mo68005a();
        }
        return a;
    }
}
