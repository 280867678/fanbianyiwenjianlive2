package org.jdeferred;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.jdeferred.DeferredManager;
import org.jdeferred.impl.DeferredObject;

/* loaded from: classes3.dex */
public class DeferredFutureTask<D, P> extends FutureTask<D> {

    /* renamed from: a */
    public final Deferred<D, Throwable, P> f44338a = new DeferredObject();

    /* renamed from: b */
    public final DeferredManager.StartPolicy f44339b = DeferredManager.StartPolicy.DEFAULT;

    public DeferredFutureTask(Runnable runnable) {
        super(runnable, null);
    }

    /* renamed from: a */
    public DeferredManager.StartPolicy m357a() {
        return this.f44339b;
    }

    /* renamed from: b */
    public Promise<D, Throwable, P> m356b() {
        return this.f44338a.mo333a();
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        try {
            if (isCancelled()) {
                this.f44338a.mo331b((Deferred<D, Throwable, P>) new CancellationException());
            }
            this.f44338a.mo332a((Deferred<D, Throwable, P>) get());
        } catch (InterruptedException unused) {
        } catch (ExecutionException e) {
            this.f44338a.mo331b((Deferred<D, Throwable, P>) e.getCause());
        }
    }
}
