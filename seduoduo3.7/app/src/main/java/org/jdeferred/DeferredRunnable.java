package org.jdeferred;

import org.jdeferred.DeferredManager;
import org.jdeferred.impl.DeferredObject;

/* loaded from: classes3.dex */
public abstract class DeferredRunnable<P> implements Runnable {

    /* renamed from: a */
    public final Deferred<Void, Throwable, P> f44344a = new DeferredObject();

    /* renamed from: b */
    public final DeferredManager.StartPolicy f44345b = DeferredManager.StartPolicy.DEFAULT;
}
