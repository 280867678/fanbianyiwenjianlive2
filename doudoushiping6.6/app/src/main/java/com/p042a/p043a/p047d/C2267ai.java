package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ai */
/* loaded from: classes2.dex */
public class C2267ai extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4217a;

    /* renamed from: b */
    private final int f4218b;

    public C2267ai(C2249f.AbstractC2251b bVar, int i) {
        this.f4217a = bVar;
        this.f4218b = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4217a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        int a = this.f4217a.mo68056a();
        for (int i = 1; i < this.f4218b && this.f4217a.hasNext(); i++) {
            this.f4217a.mo68056a();
        }
        return a;
    }
}
