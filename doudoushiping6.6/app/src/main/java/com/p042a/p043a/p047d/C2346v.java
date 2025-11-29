package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.v */
/* loaded from: classes2.dex */
public class C2346v extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final C2249f.AbstractC2251b f4414a;

    /* renamed from: b */
    private final C2249f.AbstractC2251b f4415b;

    /* renamed from: c */
    private boolean f4416c = true;

    public C2346v(C2249f.AbstractC2251b bVar, C2249f.AbstractC2251b bVar2) {
        this.f4414a = bVar;
        this.f4415b = bVar2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f4416c) {
            if (this.f4414a.hasNext()) {
                return true;
            }
            this.f4416c = false;
        }
        return this.f4415b.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        return (this.f4416c ? this.f4414a : this.f4415b).mo68056a();
    }
}
