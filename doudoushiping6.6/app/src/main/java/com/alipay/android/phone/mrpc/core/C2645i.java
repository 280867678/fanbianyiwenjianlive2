package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
/* loaded from: classes2.dex */
final class C2645i implements AbstractC2643g {

    /* renamed from: a */
    final /* synthetic */ C2632aa f5171a;

    /* renamed from: b */
    final /* synthetic */ C2644h f5172b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2645i(C2644h hVar, C2632aa aaVar) {
        this.f5172b = hVar;
        this.f5171a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2643g
    /* renamed from: a */
    public final String mo67164a() {
        return this.f5171a.m67182a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2643g
    /* renamed from: b */
    public final AbstractC2633ab mo67163b() {
        Context context;
        context = this.f5172b.f5170a;
        return C2649l.m67153a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2643g
    /* renamed from: c */
    public final C2632aa mo67162c() {
        return this.f5171a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2643g
    /* renamed from: d */
    public final boolean mo67161d() {
        return this.f5171a.m67179c();
    }
}
