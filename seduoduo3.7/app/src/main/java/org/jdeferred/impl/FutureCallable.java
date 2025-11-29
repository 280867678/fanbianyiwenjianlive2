package org.jdeferred.impl;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public class FutureCallable<V> implements Callable<V> {

    /* renamed from: a */
    public final Future<V> f44386a;

    @Override // java.util.concurrent.Callable
    public V call() throws Exception {
        try {
            return this.f44386a.get();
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
