package com.microsoft.appcenter.utils.async;

import com.microsoft.appcenter.utils.HandlerUtils;
import java.util.Collection;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class DefaultAppCenterFuture<T> implements AppCenterFuture<T> {
    private Collection<AppCenterConsumer<T>> mConsumers;
    private final CountDownLatch mLatch = new CountDownLatch(1);
    private T mResult;

    /* JADX WARNING: Can't wrap try/catch for region: R(5:0|1|4|2|3) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:0:0x0000 */
    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:1:?, LOOP_START, SYNTHETIC, Splitter:B:0:0x0000] */
    @Override // com.microsoft.appcenter.utils.async.AppCenterFuture
    public T get() {
        while (true) {
            this.mLatch.await();
            return this.mResult;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:0|1|3|2) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:0:0x0000 */
    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:1:?, LOOP_START, SYNTHETIC, Splitter:B:0:0x0000] */
    @Override // com.microsoft.appcenter.utils.async.AppCenterFuture
    public boolean isDone() {
        while (true) {
            return this.mLatch.await(0, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.microsoft.appcenter.utils.async.AppCenterFuture
    public synchronized void thenAccept(final AppCenterConsumer<T> appCenterConsumer) {
        if (isDone()) {
            HandlerUtils.runOnUiThread(new Runnable() {
                /* class com.microsoft.appcenter.utils.async.DefaultAppCenterFuture.AnonymousClass1 */

                /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.microsoft.appcenter.utils.async.AppCenterConsumer */
                /* JADX WARN: Multi-variable type inference failed */
                public void run() {
                    appCenterConsumer.accept(DefaultAppCenterFuture.this.mResult);
                }
            });
        } else {
            if (this.mConsumers == null) {
                this.mConsumers = new LinkedList();
            }
            this.mConsumers.add(appCenterConsumer);
        }
    }

    public synchronized void complete(final T t) {
        if (!isDone()) {
            this.mResult = t;
            this.mLatch.countDown();
            if (this.mConsumers != null) {
                HandlerUtils.runOnUiThread(new Runnable() {
                    /* class com.microsoft.appcenter.utils.async.DefaultAppCenterFuture.AnonymousClass2 */

                    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: com.microsoft.appcenter.utils.async.AppCenterConsumer */
                    /* JADX WARN: Multi-variable type inference failed */
                    public void run() {
                        for (AppCenterConsumer appCenterConsumer : DefaultAppCenterFuture.this.mConsumers) {
                            appCenterConsumer.accept(t);
                        }
                        DefaultAppCenterFuture.this.mConsumers = null;
                    }
                });
            }
        }
    }
}
