package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2176z;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ac */
/* loaded from: classes2.dex */
public class C2261ac extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4204a;

    /* renamed from: b */
    private final AbstractC2176z f4205b;

    public C2261ac(C2249f.AbstractC2251b bVar, AbstractC2176z zVar) {
        this.f4204a = bVar;
        this.f4205b = zVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4204a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        return this.f4205b.mo68325a(this.f4204a.mo68056a());
    }
}
