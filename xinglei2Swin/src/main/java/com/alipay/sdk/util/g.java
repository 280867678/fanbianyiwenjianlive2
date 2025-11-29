package com.alipay.sdk.util;

import com.alipay.sdk.app.AlipayResultActivity.a;
import com.alipay.sdk.app.j;
import java.util.concurrent.CountDownLatch;

class g implements a {
    final /* synthetic */ CountDownLatch a;
    final /* synthetic */ e b;

    g(e eVar, CountDownLatch countDownLatch) {
        this.b = eVar;
        this.a = countDownLatch;
    }

    public void a(int i, String str, String str2) {
        this.b.j = j.a(i, str, str2);
        this.a.countDown();
    }
}
