package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: classes2.dex */
final class C2650m extends FutureTask<C2658u> {

    /* renamed from: a */
    final /* synthetic */ CallableC2654q f5188a;

    /* renamed from: b */
    final /* synthetic */ C2649l f5189b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2650m(C2649l lVar, Callable callable, CallableC2654q qVar) {
        super(callable);
        this.f5189b = lVar;
        this.f5188a = qVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        C2652o a = this.f5188a.m67133a();
        if (a.m67116f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.m67114h()) {
                a.m67115g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (CancellationException unused) {
            a.m67115g();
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
