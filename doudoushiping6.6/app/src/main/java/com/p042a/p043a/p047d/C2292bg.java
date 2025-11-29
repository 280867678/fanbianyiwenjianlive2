package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bg */
/* loaded from: classes2.dex */
public class C2292bg extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4278a;

    /* renamed from: b */
    private final long f4279b;

    /* renamed from: c */
    private long f4280c = 0;

    public C2292bg(C2249f.AbstractC2252c cVar, long j) {
        this.f4278a = cVar;
        this.f4279b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f4278a.hasNext() && this.f4280c != this.f4279b) {
            this.f4278a.mo68005a();
            this.f4280c++;
        }
        return this.f4278a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        return this.f4278a.mo68005a();
    }
}
