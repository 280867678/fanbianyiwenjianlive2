package com.alipay.sdk.util;

import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.C0992j;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.g */
/* loaded from: classes.dex */
public class C1045g implements AlipayResultActivity.AbstractC0979a {

    /* renamed from: a */
    final /* synthetic */ CountDownLatch f645a;

    /* renamed from: b */
    final /* synthetic */ C1042e f646b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1045g(C1042e eVar, CountDownLatch countDownLatch) {
        this.f646b = eVar;
        this.f645a = countDownLatch;
    }

    @Override // com.alipay.sdk.app.AlipayResultActivity.AbstractC0979a
    /* renamed from: a */
    public void mo2135a(int i, String str, String str2) {
        this.f646b.f642j = C0992j.m2389a(i, str, str2);
        this.f645a.countDown();
    }
}
