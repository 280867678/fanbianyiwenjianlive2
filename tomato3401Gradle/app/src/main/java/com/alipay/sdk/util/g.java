package com.alipay.sdk.util;

import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.j;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class g implements AlipayResultActivity.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ CountDownLatch f404a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ e f405b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(e eVar, CountDownLatch countDownLatch) {
        this.f405b = eVar;
        this.f404a = countDownLatch;
    }

    @Override // com.alipay.sdk.app.AlipayResultActivity.a
    public void a(int i, String str, String str2) {
        this.f405b.j = j.a(i, str, str2);
        this.f404a.countDown();
    }
}
