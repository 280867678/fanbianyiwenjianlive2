package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* loaded from: classes2.dex */
final class i implements g {

    /* renamed from: a */
    final /* synthetic */ aa f274a;

    /* renamed from: b */
    final /* synthetic */ h f275b;

    public i(h hVar, aa aaVar) {
        this.f275b = hVar;
        this.f274a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final String a() {
        return this.f274a.a();
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final ab b() {
        Context context;
        context = this.f275b.f273a;
        return l.a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final aa c() {
        return this.f274a;
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final boolean d() {
        return this.f274a.c();
    }
}
