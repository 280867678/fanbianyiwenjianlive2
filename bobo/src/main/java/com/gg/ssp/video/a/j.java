package com.gg.ssp.video.a;

import java.util.concurrent.CountDownLatch;

/* access modifiers changed from: package-private */
/* compiled from: HttpProxyCacheServer */
public final class j implements Runnable {
    final /* synthetic */ f a;
    private final CountDownLatch b;

    public j(f fVar, CountDownLatch countDownLatch) {
        this.a = fVar;
        this.b = countDownLatch;
    }

    public void run() {
        this.b.countDown();
        this.a.c();
    }
}
