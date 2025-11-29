package com.p042a.p043a.p047d;

import com.p042a.p043a.C2253d;
import com.p042a.p043a.p044a.AbstractC2120g;
import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.d.e */
/* loaded from: classes2.dex */
public class C2329e extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final C2249f.AbstractC2250a f4376a;

    /* renamed from: b */
    private final AbstractC2120g<? extends C2253d> f4377b;

    /* renamed from: c */
    private C2249f.AbstractC2250a f4378c;

    public C2329e(C2249f.AbstractC2250a aVar, AbstractC2120g<? extends C2253d> gVar) {
        this.f4376a = aVar;
        this.f4377b = gVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        C2249f.AbstractC2250a aVar = this.f4378c;
        if (aVar != null && aVar.hasNext()) {
            return true;
        }
        while (this.f4376a.hasNext()) {
            C2253d a = this.f4377b.mo68368a(this.f4376a.mo68125a());
            if (a != null && a.m68164b().hasNext()) {
                this.f4378c = a.m68164b();
                return true;
            }
        }
        return false;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        C2249f.AbstractC2250a aVar = this.f4378c;
        if (aVar != null) {
            return aVar.mo68125a();
        }
        throw new NoSuchElementException();
    }
}
