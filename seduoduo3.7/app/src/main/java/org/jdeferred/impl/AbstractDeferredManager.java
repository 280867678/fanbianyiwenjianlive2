package org.jdeferred.impl;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.jdeferred.DeferredCallable;
import org.jdeferred.DeferredFutureTask;
import org.jdeferred.DeferredManager;
import org.jdeferred.Promise;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes3.dex */
public abstract class AbstractDeferredManager implements DeferredManager {

    /* renamed from: a */
    public final Logger f44367a = LoggerFactory.m285a(AbstractDeferredManager.class);

    /* renamed from: org.jdeferred.impl.AbstractDeferredManager$1 */
    /* loaded from: classes3.dex */
    public class C53561 extends DeferredCallable<D, Void> {

        /* renamed from: c */
        public final /* synthetic */ Future f44368c;

        /* JADX WARN: Type inference failed for: r0v5, types: [D, java.lang.Object] */
        @Override // java.util.concurrent.Callable
        public D call() throws Exception {
            try {
                return this.f44368c.get();
            } catch (InterruptedException e) {
                throw e;
            } catch (ExecutionException e2) {
                if (e2.getCause() instanceof Exception) {
                    throw ((Exception) e2.getCause());
                }
                throw e2;
            }
        }
    }

    /* renamed from: a */
    public <D, P> Promise<D, Throwable, P> mo348a(DeferredFutureTask<D, P> deferredFutureTask) {
        if (deferredFutureTask.m357a() == DeferredManager.StartPolicy.AUTO || (deferredFutureTask.m357a() == DeferredManager.StartPolicy.DEFAULT && mo335a())) {
            mo334a((Runnable) deferredFutureTask);
        }
        return deferredFutureTask.m356b();
    }

    /* renamed from: a */
    public abstract void mo334a(Runnable runnable);

    /* renamed from: a */
    public abstract boolean mo335a();

    /* renamed from: b */
    public Promise<Void, Throwable, Void> m347b(Runnable runnable) {
        return mo348a(new DeferredFutureTask(runnable));
    }
}
