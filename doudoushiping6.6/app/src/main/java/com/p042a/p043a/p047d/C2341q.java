package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.q */
/* loaded from: classes2.dex */
public class C2341q extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4402a;

    /* renamed from: b */
    private final long f4403b;

    /* renamed from: c */
    private long f4404c = 0;

    public C2341q(C2249f.AbstractC2250a aVar, long j) {
        this.f4402a = aVar;
        this.f4403b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f4402a.hasNext() && this.f4404c != this.f4403b) {
            this.f4402a.mo68125a();
            this.f4404c++;
        }
        return this.f4402a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        return this.f4402a.mo68125a();
    }
}
