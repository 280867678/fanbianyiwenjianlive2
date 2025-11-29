package io.reactivex.internal.util;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.schedulers.AbstractC18493h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.CountDownLatch;

/* renamed from: io.reactivex.internal.util.c */
/* loaded from: classes.dex */
public final class C18522c {
    private C18522c() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static void m16571a(CountDownLatch countDownLatch, AbstractC17789b bVar) {
        if (countDownLatch.getCount() != 0) {
            try {
                m16572a();
                countDownLatch.await();
            } catch (InterruptedException e) {
                bVar.dispose();
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e);
            }
        }
    }

    /* renamed from: a */
    public static void m16572a() {
        if (!C17793a.m17079c()) {
            return;
        }
        if ((Thread.currentThread() instanceof AbstractC18493h) || C17793a.m17115C()) {
            throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
        }
    }
}
