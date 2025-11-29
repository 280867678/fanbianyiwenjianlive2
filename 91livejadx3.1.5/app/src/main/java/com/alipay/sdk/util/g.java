package com.alipay.sdk.util;

import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.j;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class g implements AlipayResultActivity.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ CountDownLatch f388a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ e f389b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(e eVar, CountDownLatch countDownLatch) {
        this.f389b = eVar;
        this.f388a = countDownLatch;
    }

    @Override // com.alipay.sdk.app.AlipayResultActivity.a
    public void a(int i, String str, String str2) {
        this.f389b.j = j.a(i, str, str2);
        this.f388a.countDown();
    }
}
