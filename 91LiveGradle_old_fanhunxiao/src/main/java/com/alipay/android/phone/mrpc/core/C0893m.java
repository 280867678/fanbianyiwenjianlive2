package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
final class C0893m extends FutureTask<C0901u> {

    /* renamed from: a */
    final /* synthetic */ CallableC0897q f808a;

    /* renamed from: b */
    final /* synthetic */ C0892l f809b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C0893m(C0892l lVar, Callable callable, CallableC0897q qVar) {
        super(callable);
        this.f809b = lVar;
        this.f808a = qVar;
    }

    /* access modifiers changed from: protected */
    public final void done() {
        C0895o a = this.f808a.mo12578a();
        if (a.mo12580f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.mo12582h()) {
                a.mo12581g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (ExecutionException e2) {
            if (e2.getCause() == null || !(e2.getCause() instanceof HttpException)) {
                new StringBuilder().append(e2);
                return;
            }
            HttpException httpException = (HttpException) e2.getCause();
            httpException.getCode();
            httpException.getMsg();
        } catch (CancellationException unused) {
            a.mo12581g();
        } catch (Throwable th) {
            throw new RuntimeException("An error occured while executing http request", th);
        }
    }
}
