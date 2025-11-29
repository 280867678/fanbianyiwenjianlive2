package com.p042a.p043a.p047d;

import com.p042a.p043a.C2358h;
import com.p042a.p043a.p044a.AbstractC2049ac;
import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.at */
/* loaded from: classes2.dex */
public class C2278at extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final C2249f.AbstractC2252c f4246a;

    /* renamed from: b */
    private final AbstractC2049ac<? extends C2358h> f4247b;

    /* renamed from: c */
    private C2249f.AbstractC2252c f4248c;

    public C2278at(C2249f.AbstractC2252c cVar, AbstractC2049ac<? extends C2358h> acVar) {
        this.f4246a = cVar;
        this.f4247b = acVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        C2249f.AbstractC2252c cVar = this.f4248c;
        if (cVar != null && cVar.hasNext()) {
            return true;
        }
        while (this.f4246a.hasNext()) {
            C2358h a = this.f4247b.mo68424a(this.f4246a.mo68005a());
            if (a != null && a.m68031b().hasNext()) {
                this.f4248c = a.m68031b();
                return true;
            }
        }
        return false;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        C2249f.AbstractC2252c cVar = this.f4248c;
        if (cVar != null) {
            return cVar.mo68005a();
        }
        throw new NoSuchElementException();
    }
}
