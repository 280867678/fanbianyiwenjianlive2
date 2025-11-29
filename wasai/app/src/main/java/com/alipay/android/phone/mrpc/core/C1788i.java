package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.i */
/* loaded from: classes.dex */
final class C1788i implements AbstractC1786g {

    /* renamed from: a */
    final /* synthetic */ C1775aa f7993a;

    /* renamed from: b */
    final /* synthetic */ C1787h f7994b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1788i(C1787h hVar, C1775aa aaVar) {
        this.f7994b = hVar;
        this.f7993a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1786g
    /* renamed from: a */
    public final String mo16789a() {
        return this.f7993a.m16807a();
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1786g
    /* renamed from: b */
    public final AbstractC1776ab mo16788b() {
        Context context;
        context = this.f7994b.f7992a;
        return C1792l.m16778a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1786g
    /* renamed from: c */
    public final C1775aa mo16787c() {
        return this.f7993a;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1786g
    /* renamed from: d */
    public final boolean mo16786d() {
        return this.f7993a.m16804c();
    }
}
