package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.bo */
/* loaded from: classes.dex */
public class ErrorStateAbstractAbstract extends AbstractCanDeleteStateAbstract {
    public ErrorStateAbstractAbstract(int i, CityObject agVar) {
        super(i, agVar);
    }

    @Override // com.amap.api.p213a.p214a.ICityState
    /* renamed from: h */
    public void mo15936h() {
        this.f8756b.m16174e();
    }

    @Override // com.amap.api.p213a.p214a.AbstractCityStateImp
    /* renamed from: c */
    public void mo15938c() {
        m15943b(this.f8756b.f8613b);
        this.f8756b.m16180a(this.f8756b.f8613b);
        this.f8756b.m16175d();
        this.f8756b.m16176c().mo15936h();
    }
}
