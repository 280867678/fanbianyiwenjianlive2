package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
final class C0888i implements AbstractC0886g {

    /* renamed from: a */
    final /* synthetic */ C0875aa f791a;

    /* renamed from: b */
    final /* synthetic */ C0887h f792b;

    C0888i(C0887h hVar, C0875aa aaVar) {
        this.f792b = hVar;
        this.f791a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0886g
    /* renamed from: a */
    public final String mo12548a() {
        return this.f791a.mo12523a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0886g
    /* renamed from: b */
    public final AbstractC0876ab mo12549b() {
        return C0892l.m891a(C0887h.m879a(this.f792b).getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0886g
    /* renamed from: c */
    public final C0875aa mo12550c() {
        return this.f791a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0886g
    /* renamed from: d */
    public final boolean mo12551d() {
        return this.f791a.mo12526c();
    }
}
