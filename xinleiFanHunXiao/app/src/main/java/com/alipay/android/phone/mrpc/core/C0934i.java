package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
/* loaded from: classes.dex */
final class C0934i implements AbstractC0932g {

    /* renamed from: a */
    final /* synthetic */ C0921aa f124a;

    /* renamed from: b */
    final /* synthetic */ C0933h f125b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0934i(C0933h hVar, C0921aa aaVar) {
        this.f125b = hVar;
        this.f124a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0932g
    /* renamed from: a */
    public final String mo2597a() {
        return this.f124a.m2615a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0932g
    /* renamed from: b */
    public final AbstractC0922ab mo2596b() {
        Context context;
        context = this.f125b.f123a;
        return C0938l.m2586a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0932g
    /* renamed from: c */
    public final C0921aa mo2595c() {
        return this.f124a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0932g
    /* renamed from: d */
    public final boolean mo2594d() {
        return this.f124a.m2612c();
    }
}
