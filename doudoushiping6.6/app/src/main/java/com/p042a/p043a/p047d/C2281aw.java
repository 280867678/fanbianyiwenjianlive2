package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.aw */
/* loaded from: classes2.dex */
public class C2281aw extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4252a;

    /* renamed from: b */
    private final long f4253b;

    /* renamed from: c */
    private long f4254c = 0;

    public C2281aw(C2249f.AbstractC2252c cVar, long j) {
        this.f4252a = cVar;
        this.f4253b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4254c < this.f4253b && this.f4252a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        this.f4254c++;
        return this.f4252a.mo68005a();
    }
}
