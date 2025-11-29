package com.alipay.sdk.app;

import com.alipay.sdk.util.C2789f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.h */
/* loaded from: classes2.dex */
public class C2741h implements C2789f.AbstractC2790a {

    /* renamed from: a */
    final /* synthetic */ PayTask f5541a;

    @Override // com.alipay.sdk.util.C2789f.AbstractC2790a
    /* renamed from: a */
    public void mo66559a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2741h(PayTask payTask) {
        this.f5541a = payTask;
    }

    @Override // com.alipay.sdk.util.C2789f.AbstractC2790a
    /* renamed from: b */
    public void mo66558b() {
        this.f5541a.dismissLoading();
    }
}
