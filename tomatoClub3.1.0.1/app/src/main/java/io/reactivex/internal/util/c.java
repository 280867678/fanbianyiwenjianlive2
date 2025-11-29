package io.reactivex.internal.util;

import io.reactivex.disposables.b;
import io.reactivex.internal.schedulers.f;
import java.util.concurrent.CountDownLatch;

/* compiled from: BlockingHelper.java */
/* loaded from: classes2.dex */
public final class c {
    public static void a(CountDownLatch countDownLatch, b bVar) {
        if (countDownLatch.getCount() != 0) {
            try {
                a();
                countDownLatch.await();
            } catch (InterruptedException e) {
                bVar.dispose();
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e);
            }
        }
    }

    public static void a() {
        if (!ht.a()) {
            return;
        }
        if ((Thread.currentThread() instanceof f) || ht.b()) {
            throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
        }
    }
}
