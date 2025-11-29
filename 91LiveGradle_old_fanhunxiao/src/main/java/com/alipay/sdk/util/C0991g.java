package com.alipay.sdk.util;

import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.C0942j;
import java.util.concurrent.CountDownLatch;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.g */
public class C0991g implements AlipayResultActivity.AbstractC0931a {

    /* renamed from: a */
    final /* synthetic */ CountDownLatch f1077a;

    /* renamed from: b */
    final /* synthetic */ C0988e f1078b;

    C0991g(C0988e eVar, CountDownLatch countDownLatch) {
        this.f1078b = eVar;
        this.f1077a = countDownLatch;
    }

    @Override // com.alipay.sdk.app.AlipayResultActivity.AbstractC0931a
    /* renamed from: a */
    public void mo12617a(int i, String str, String str2) {
        this.f1078b.f1074j = C0942j.m1093a(i, str, str2);
        this.f1077a.countDown();
    }
}
