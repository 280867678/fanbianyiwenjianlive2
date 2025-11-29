package com;

import arm.j7;
import arm.t7;
import arm.xa;

/* compiled from: ۖۖۖۖۖۢۖۢۖۢۖۢۖۢۖۖۖۖۢۖۢۖۢۢۖۢۢۖۖۢ */
/* renamed from: com.gX */
/* loaded from: classes6.dex */
public class C5193gX implements t7.a<Object> {

    /* renamed from: a */
    public final /* synthetic */ C11437rQ f15446a;

    /* renamed from: b */
    public final /* synthetic */ C7571hW f15447b;

    public C5193gX(C7571hW hWVar, C11437rQ rQVar) {
        this.f15447b = hWVar;
        this.f15446a = rQVar;
    }

    /* renamed from: a */
    public void m52370a(Object obj) {
        C7571hW hWVar = this.f15447b;
        xa.a<?> aVar = this.f15446a;
        xa.a<?> aVar2 = hWVar.f25313f;
        if (aVar2 != null && aVar2 == aVar) {
            C7571hW hWVar2 = this.f15447b;
            C11437rQ rQVar = this.f15446a;
            AbstractC11198ov ovVar = hWVar2.f25308a.f27471p;
            if (obj == null || !ovVar.mo34262a(rQVar.f39161c.m68464d())) {
                AbstractC7570hV hVVar = hWVar2.f25309b;
                j7 j7Var = rQVar.f39159a;
                t7<Data> t7Var = rQVar.f39161c;
                hVVar.mo44554a(j7Var, obj, t7Var, t7Var.m68464d(), hWVar2.f25314g);
                return;
            }
            hWVar2.f25312e = obj;
            hWVar2.f25309b.mo44553b();
        }
    }

    /* renamed from: a */
    public void m52371a(Exception exc) {
        C7571hW hWVar = this.f15447b;
        xa.a<?> aVar = this.f15446a;
        xa.a<?> aVar2 = hWVar.f25313f;
        if (aVar2 != null && aVar2 == aVar) {
            C7571hW hWVar2 = this.f15447b;
            C11437rQ rQVar = this.f15446a;
            AbstractC7570hV hVVar = hWVar2.f25309b;
            j7 j7Var = hWVar2.f25314g;
            t7<Data> t7Var = rQVar.f39161c;
            hVVar.mo44555a(j7Var, exc, t7Var, t7Var.m68464d());
        }
    }
}
