package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.n */
/* loaded from: classes2.dex */
public class C2338n extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4395a;

    /* renamed from: b */
    private final int f4396b;

    public C2338n(C2249f.AbstractC2250a aVar, int i) {
        this.f4395a = aVar;
        this.f4396b = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4395a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        double a = this.f4395a.mo68125a();
        for (int i = 1; i < this.f4396b && this.f4395a.hasNext(); i++) {
            this.f4395a.mo68125a();
        }
        return a;
    }
}
