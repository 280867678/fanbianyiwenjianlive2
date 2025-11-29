package com.alipay.sdk.util;

import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.C2743j;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.h */
/* loaded from: classes2.dex */
public class C2792h implements AlipayResultActivity.AbstractC2722a {

    /* renamed from: a */
    final /* synthetic */ CountDownLatch f5760a;

    /* renamed from: b */
    final /* synthetic */ C2789f f5761b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2792h(C2789f fVar, CountDownLatch countDownLatch) {
        this.f5761b = fVar;
        this.f5760a = countDownLatch;
    }

    @Override // com.alipay.sdk.app.AlipayResultActivity.AbstractC2722a
    /* renamed from: a */
    public void mo66557a(int i, String str, String str2) {
        this.f5761b.f5757j = C2743j.m66791a(i, str, str2);
        this.f5760a.countDown();
    }
}
