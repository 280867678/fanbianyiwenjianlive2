package com.alipay.sdk.app;

import com.alipay.sdk.util.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class h implements e.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ PayTask f348a;

    @Override // com.alipay.sdk.util.e.a
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(PayTask payTask) {
        this.f348a = payTask;
    }

    @Override // com.alipay.sdk.util.e.a
    public void b() {
        this.f348a.dismissLoading();
    }
}
