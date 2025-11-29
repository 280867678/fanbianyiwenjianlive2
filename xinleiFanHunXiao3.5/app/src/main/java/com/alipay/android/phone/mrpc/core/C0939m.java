package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: classes.dex */
final class C0939m extends FutureTask<C0947u> {

    /* renamed from: a */
    final /* synthetic */ CallableC0943q f141a;

    /* renamed from: b */
    final /* synthetic */ C0938l f142b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0939m(C0938l lVar, Callable callable, CallableC0943q qVar) {
        super(callable);
        this.f142b = lVar;
        this.f141a = qVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        C0941o a = this.f141a.m2439a();
        if (a.m2422f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.m2420h()) {
                a.m2421g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (CancellationException unused) {
            a.m2421g();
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
