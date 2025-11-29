package com;

/* compiled from: ۖۢۢۖۢۢۖۖۖۖۢۢۢۢۢۢۖۢۢۖۖۢۖۢۢۖۢۖۖۢ */
/* renamed from: com.gH */
/* loaded from: classes6.dex */
public final class C5177gH {

    /* renamed from: a */
    public final C4490dd f15409a;

    /* renamed from: b */
    public final String f15410b;

    /* renamed from: c */
    public final C3966cg f15411c;

    /* renamed from: d */
    public final AbstractC7607hr f15412d;

    /* renamed from: e */
    public final Object f15413e;

    /* renamed from: f */
    public volatile C8061le f15414f;

    public C5177gH(C5176gG gGVar) {
        this.f15409a = gGVar.f15404a;
        this.f15410b = gGVar.f15405b;
        C3965cf cfVar = gGVar.f15406c;
        if (cfVar != null) {
            this.f15411c = new C3966cg(cfVar);
            this.f15412d = gGVar.f15407d;
            Object obj = gGVar.f15408e;
            this.f15413e = obj == null ? this : obj;
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public C8061le m52382a() {
        C8061le leVar = this.f15414f;
        if (leVar != null) {
            return leVar;
        }
        C8061le a = C8061le.m43519a(this.f15411c);
        this.f15414f = a;
        return a;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Request{method=");
        a.append(this.f15410b);
        a.append(", url=");
        a.append(this.f15409a);
        a.append(", tag=");
        Object obj = this.f15413e;
        if (obj == this) {
            obj = null;
        }
        a.append(obj);
        a.append('}');
        return a.toString();
    }
}
