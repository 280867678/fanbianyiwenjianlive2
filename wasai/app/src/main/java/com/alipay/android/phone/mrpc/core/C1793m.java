package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: classes.dex */
final class C1793m extends FutureTask<C1801u> {

    /* renamed from: a */
    final /* synthetic */ CallableC1797q f8010a;

    /* renamed from: b */
    final /* synthetic */ C1792l f8011b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1793m(C1792l lVar, Callable callable, CallableC1797q qVar) {
        super(callable);
        this.f8011b = lVar;
        this.f8010a = qVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        C1795o a = this.f8010a.m16758a();
        if (a.m16741f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.m16739h()) {
                a.m16740g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (CancellationException unused) {
            a.m16740g();
        } catch (ExecutionException e2) {
            if (e2.getCause() == null || !(e2.getCause() instanceof HttpException)) {
                new StringBuilder().append(e2);
                return;
            }
            HttpException httpException = (HttpException) e2.getCause();
            httpException.getCode();
            httpException.getMsg();
        } catch (Throwable th) {
            throw new RuntimeException("An error occured while executing http request", th);
        }
    }
}
