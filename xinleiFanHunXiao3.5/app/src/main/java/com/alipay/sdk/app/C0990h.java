package com.alipay.sdk.app;

import com.alipay.sdk.util.C1042e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.h */
/* loaded from: classes.dex */
public class C0990h implements C1042e.AbstractC1043a {

    /* renamed from: a */
    final /* synthetic */ PayTask f305a;

    @Override // com.alipay.sdk.util.C1042e.AbstractC1043a
    /* renamed from: a */
    public void mo2010a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0990h(PayTask payTask) {
        this.f305a = payTask;
    }

    @Override // com.alipay.sdk.util.C1042e.AbstractC1043a
    /* renamed from: b */
    public void mo2009b() {
        this.f305a.dismissLoading();
    }
}
