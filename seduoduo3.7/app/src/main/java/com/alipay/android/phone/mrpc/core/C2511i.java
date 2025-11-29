package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
/* loaded from: classes.dex */
public final class C2511i implements AbstractC2509g {

    /* renamed from: a */
    public final /* synthetic */ C2498aa f8642a;

    /* renamed from: b */
    public final /* synthetic */ C2510h f8643b;

    public C2511i(C2510h hVar, C2498aa aaVar) {
        this.f8643b = hVar;
        this.f8642a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2509g
    /* renamed from: a */
    public final String mo35881a() {
        return this.f8642a.m35899a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2509g
    /* renamed from: b */
    public final AbstractC2499ab mo35880b() {
        Context context;
        context = this.f8643b.f8641a;
        return C2515l.m35870a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2509g
    /* renamed from: c */
    public final C2498aa mo35879c() {
        return this.f8642a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2509g
    /* renamed from: d */
    public final boolean mo35878d() {
        return this.f8642a.m35896c();
    }
}
