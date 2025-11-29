package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ab */
/* loaded from: classes2.dex */
public class C2260ab extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4201a;

    /* renamed from: b */
    private final long f4202b;

    /* renamed from: c */
    private long f4203c = 0;

    public C2260ab(C2249f.AbstractC2251b bVar, long j) {
        this.f4201a = bVar;
        this.f4202b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4203c < this.f4202b && this.f4201a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        this.f4203c++;
        return this.f4201a.mo68056a();
    }
}
