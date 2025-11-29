package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.aq */
/* loaded from: classes2.dex */
public class C2275aq extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4236a;

    /* renamed from: b */
    private final C2249f.AbstractC2252c f4237b;

    /* renamed from: c */
    private boolean f4238c = true;

    public C2275aq(C2249f.AbstractC2252c cVar, C2249f.AbstractC2252c cVar2) {
        this.f4236a = cVar;
        this.f4237b = cVar2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f4238c) {
            if (this.f4236a.hasNext()) {
                return true;
            }
            this.f4238c = false;
        }
        return this.f4237b.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        return (this.f4238c ? this.f4236a : this.f4237b).mo68005a();
    }
}
