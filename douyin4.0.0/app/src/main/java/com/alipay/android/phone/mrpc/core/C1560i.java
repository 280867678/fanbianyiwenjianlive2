package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
/* loaded from: classes.dex */
final class C1560i implements AbstractC1558g {

    /* renamed from: a */
    final /* synthetic */ C1547aa f10929a;

    /* renamed from: b */
    final /* synthetic */ C1559h f10930b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1560i(C1559h hVar, C1547aa aaVar) {
        this.f10930b = hVar;
        this.f10929a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1558g
    /* renamed from: a */
    public final String mo33118a() {
        return this.f10929a.m33136a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1558g
    /* renamed from: b */
    public final AbstractC1548ab mo33117b() {
        Context context;
        context = this.f10930b.f10928a;
        return C1564l.m33107a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1558g
    /* renamed from: c */
    public final C1547aa mo33116c() {
        return this.f10929a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1558g
    /* renamed from: d */
    public final boolean mo33115d() {
        return this.f10929a.m33133c();
    }
}
