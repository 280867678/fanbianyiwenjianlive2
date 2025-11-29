package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2064ah;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.av */
/* loaded from: classes2.dex */
public class C2280av extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final AbstractC2064ah f4250a;

    /* renamed from: b */
    private long f4251b;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }

    public C2280av(long j, AbstractC2064ah ahVar) {
        this.f4250a = ahVar;
        this.f4251b = j;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        long j = this.f4251b;
        this.f4251b = this.f4250a.mo68411a(j);
        return j;
    }
}
