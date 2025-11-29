package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.bl */
/* loaded from: classes.dex */
public abstract class AbstractCityStateImp implements ICityState {

    /* renamed from: a */
    protected int f8755a;

    /* renamed from: b */
    protected CityObject f8756b;

    public AbstractCityStateImp(int i, CityObject agVar) {
        this.f8755a = i;
        this.f8756b = agVar;
    }

    /* renamed from: b */
    public int m15944b() {
        return this.f8755a;
    }

    /* renamed from: a */
    public boolean m15945a(AbstractCityStateImp blVar) {
        return blVar.m15944b() == m15944b();
    }

    /* renamed from: b */
    public void m15943b(AbstractCityStateImp blVar) {
        Utility.m15975a(m15944b() + " ==> " + blVar.m15944b() + "   " + getClass() + "==>" + blVar.getClass());
    }

    /* renamed from: c */
    public void mo15938c() {
        Utility.m15975a("Wrong call start()  State: " + m15944b() + "  " + getClass());
    }

    /* renamed from: d */
    public void mo15941d() {
        Utility.m15975a("Wrong call continueDownload()  State: " + m15944b() + "  " + getClass());
    }

    /* renamed from: e */
    public void mo15937e() {
        Utility.m15975a("Wrong call pause()  State: " + m15944b() + "  " + getClass());
    }

    /* renamed from: a */
    public void mo15946a() {
        Utility.m15975a("Wrong call delete()  State: " + m15944b() + "  " + getClass());
    }

    /* renamed from: a */
    public void mo15939a(int i) {
        Utility.m15975a("Wrong call fail()  State: " + m15944b() + "  " + getClass());
    }

    /* renamed from: f */
    public void mo15942f() {
        Utility.m15975a("Wrong call hasNew()  State: " + m15944b() + "  " + getClass());
    }

    /* renamed from: g */
    public void mo15940g() {
        Utility.m15975a("Wrong call complete()  State: " + m15944b() + "  " + getClass());
    }
}
