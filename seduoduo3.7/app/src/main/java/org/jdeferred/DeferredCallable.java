package org.jdeferred;

import java.util.concurrent.Callable;
import org.jdeferred.DeferredManager;
import org.jdeferred.impl.DeferredObject;

/* loaded from: classes3.dex */
public abstract class DeferredCallable<D, P> implements Callable<D> {

    /* renamed from: a */
    public final Deferred<D, Throwable, P> f44336a = new DeferredObject();

    /* renamed from: b */
    public final DeferredManager.StartPolicy f44337b = DeferredManager.StartPolicy.DEFAULT;
}
