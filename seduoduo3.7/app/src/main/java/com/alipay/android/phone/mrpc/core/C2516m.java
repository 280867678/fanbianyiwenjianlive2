package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: classes.dex */
public final class C2516m extends FutureTask<C2524u> {

    /* renamed from: a */
    public final /* synthetic */ CallableC2520q f8659a;

    /* renamed from: b */
    public final /* synthetic */ C2515l f8660b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2516m(C2515l lVar, Callable callable, CallableC2520q qVar) {
        super(callable);
        this.f8660b = lVar;
        this.f8659a = qVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C2518o a = this.f8659a.m35850a();
        if (a.m35833f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.m35831h()) {
                a.m35832g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (CancellationException unused) {
            a.m35832g();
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
