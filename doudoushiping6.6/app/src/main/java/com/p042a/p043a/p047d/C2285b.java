package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.b */
/* loaded from: classes2.dex */
public class C2285b extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4261a;

    /* renamed from: b */
    private final C2249f.AbstractC2250a f4262b;

    /* renamed from: c */
    private boolean f4263c = true;

    public C2285b(C2249f.AbstractC2250a aVar, C2249f.AbstractC2250a aVar2) {
        this.f4261a = aVar;
        this.f4262b = aVar2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f4263c) {
            if (this.f4261a.hasNext()) {
                return true;
            }
            this.f4263c = false;
        }
        return this.f4262b.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        return (this.f4263c ? this.f4261a : this.f4262b).mo68125a();
    }
}
