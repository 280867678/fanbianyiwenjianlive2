package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
/* loaded from: classes.dex */
final class C1348i implements AbstractC1346g {

    /* renamed from: a */
    final /* synthetic */ C1335aa f9399a;

    /* renamed from: b */
    final /* synthetic */ C1347h f9400b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1348i(C1347h hVar, C1335aa aaVar) {
        this.f9400b = hVar;
        this.f9399a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1346g
    /* renamed from: a */
    public final String mo29274a() {
        return this.f9399a.m29292a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1346g
    /* renamed from: b */
    public final AbstractC1336ab mo29273b() {
        Context context;
        context = this.f9400b.f9398a;
        return C1352l.m29263a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1346g
    /* renamed from: c */
    public final C1335aa mo29272c() {
        return this.f9399a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1346g
    /* renamed from: d */
    public final boolean mo29271d() {
        return this.f9399a.m29289c();
    }
}
