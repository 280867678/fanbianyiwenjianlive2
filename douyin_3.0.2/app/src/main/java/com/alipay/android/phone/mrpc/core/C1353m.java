package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: com.alipay.android.phone.mrpc.core.m */
/* loaded from: classes.dex */
final class C1353m extends FutureTask<C1361u> {

    /* renamed from: a */
    final /* synthetic */ CallableC1357q f9416a;

    /* renamed from: b */
    final /* synthetic */ C1352l f9417b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1353m(C1352l lVar, Callable callable, CallableC1357q qVar) {
        super(callable);
        this.f9417b = lVar;
        this.f9416a = qVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        C1355o a = this.f9416a.m29243a();
        if (a.m29226f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (isCancelled() || a.m29224h()) {
                a.m29225g();
                if (!isCancelled() || !isDone()) {
                    cancel(false);
                }
            }
        } catch (InterruptedException e) {
            new StringBuilder().append(e);
        } catch (CancellationException unused) {
            a.m29225g();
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
