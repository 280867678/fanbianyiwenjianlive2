package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.bt */
/* loaded from: classes.dex */
public class UnzipStateAbstract extends AbstractCityStateImp {
    public UnzipStateAbstract(int i, CityObject agVar) {
        super(i, agVar);
    }

    @Override // com.amap.api.p213a.p214a.ICityState
    /* renamed from: h */
    public void mo15936h() {
        this.f8756b.setCompleteCode(0);
        this.f8756b.m16175d();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: c */
    public void mo15938c() {
        this.f8756b.m16175d();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: g */
    public void mo15940g() {
        m15943b(this.f8756b.f8617f);
        this.f8756b.m16180a(this.f8756b.f8617f);
        this.f8756b.m16176c().mo15936h();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: a */
    public void mo15939a(int i) {
        m15943b(this.f8756b.f8619h);
        this.f8756b.m16180a(this.f8756b.f8619h);
        this.f8756b.m16176c().mo15936h();
    }
}
