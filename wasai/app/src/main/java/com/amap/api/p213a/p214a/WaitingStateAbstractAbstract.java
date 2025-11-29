package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.bu */
/* loaded from: classes.dex */
public class WaitingStateAbstractAbstract extends AbstractCanDeleteStateAbstract {
    public WaitingStateAbstractAbstract(int i, CityObject agVar) {
        super(i, agVar);
    }

    @Override // com.amap.api.p213a.p214a.ICityState
    /* renamed from: h */
    public void mo15936h() {
        this.f8756b.m16167l();
        this.f8756b.m16175d();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: c */
    public void mo15938c() {
        m15943b(this.f8756b.f8614c);
        this.f8756b.m16180a(this.f8756b.f8614c);
        this.f8756b.m16176c().mo15936h();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: e */
    public void mo15937e() {
        m15943b(this.f8756b.f8615d);
        this.f8756b.m16180a(this.f8756b.f8615d);
        this.f8756b.m16176c().mo15936h();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: a */
    public void mo15939a(int i) {
        m15943b(this.f8756b.m16177b(i));
        this.f8756b.m16180a(this.f8756b.m16177b(i));
        this.f8756b.m16176c().mo15936h();
    }
}
