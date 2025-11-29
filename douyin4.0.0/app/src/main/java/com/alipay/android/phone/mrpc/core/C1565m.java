package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: classes.dex */
final class C1565m extends FutureTask<C1573u> {

    /* renamed from: a */
    final /* synthetic */ CallableC1569q f10946a;

    /* renamed from: b */
    final /* synthetic */ C1564l f10947b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1565m(C1564l lVar, Callable callable, CallableC1569q qVar) {
        super(callable);
        this.f10947b = lVar;
        this.f10946a = qVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        C1567o a = this.f10946a.m33087a();
        if (a.m33070f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.m33068h()) {
                a.m33069g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (CancellationException unused) {
            a.m33069g();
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
