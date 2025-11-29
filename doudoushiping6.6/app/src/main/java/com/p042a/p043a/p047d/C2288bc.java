package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.bc */
/* loaded from: classes2.dex */
public class C2288bc extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final long f4268a;

    /* renamed from: b */
    private long f4269b;

    /* renamed from: c */
    private boolean f4270c;

    public C2288bc(long j, long j2) {
        this.f4268a = j2;
        this.f4269b = j;
        this.f4270c = this.f4269b <= j2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4270c;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        long j = this.f4269b;
        long j2 = this.f4268a;
        if (j >= j2) {
            this.f4270c = false;
            return j2;
        }
        this.f4269b = 1 + j;
        return j;
    }
}
