package com.p042a.p043a.p047d;

import com.p042a.p043a.C2253d;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;
import java.util.Iterator;

/* renamed from: com.a.a.d.bt */
/* loaded from: classes2.dex */
public class C2305bt<T> extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final Iterator<? extends T> f4316d;

    /* renamed from: e */
    private final AbstractC2138m<? super T, ? extends C2253d> f4317e;

    /* renamed from: f */
    private C2249f.AbstractC2250a f4318f;

    public C2305bt(Iterator<? extends T> it2, AbstractC2138m<? super T, ? extends C2253d> mVar) {
        this.f4316d = it2;
        this.f4317e = mVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        C2249f.AbstractC2250a aVar = this.f4318f;
        if (aVar == null || !aVar.hasNext()) {
            while (this.f4316d.hasNext()) {
                C2249f.AbstractC2250a aVar2 = this.f4318f;
                if (aVar2 == null || !aVar2.hasNext()) {
                    C2253d a = this.f4317e.mo61126a(this.f4316d.next());
                    if (a != null) {
                        this.f4318f = a.m68164b();
                    }
                }
                C2249f.AbstractC2250a aVar3 = this.f4318f;
                if (aVar3 != null && aVar3.hasNext()) {
                    this.f4183a = this.f4318f.next().doubleValue();
                    this.f4184b = true;
                    return;
                }
            }
            this.f4184b = false;
            return;
        }
        this.f4183a = this.f4318f.next().doubleValue();
        this.f4184b = true;
    }
}
