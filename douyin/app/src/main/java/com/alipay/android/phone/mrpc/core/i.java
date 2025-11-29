package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* loaded from: classes.dex */
final class i implements g {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ aa f3051a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ h f3052b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h hVar, aa aaVar) {
        this.f3052b = hVar;
        this.f3051a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final String a() {
        return this.f3051a.a();
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final ab b() {
        Context context;
        context = this.f3052b.f3050a;
        return l.a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final aa c() {
        return this.f3051a;
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final boolean d() {
        return this.f3051a.c();
    }
}
