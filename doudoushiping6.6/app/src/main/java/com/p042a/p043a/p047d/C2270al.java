package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.al */
/* loaded from: classes2.dex */
public class C2270al extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4224a;

    /* renamed from: b */
    private final long f4225b;

    /* renamed from: c */
    private long f4226c = 0;

    public C2270al(C2249f.AbstractC2251b bVar, long j) {
        this.f4224a = bVar;
        this.f4225b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f4224a.hasNext() && this.f4226c != this.f4225b) {
            this.f4224a.mo68056a();
            this.f4226c++;
        }
        return this.f4224a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        return this.f4224a.mo68056a();
    }
}
