package org.jdeferred.android;

import org.jdeferred.DeferredFutureTask;
import org.jdeferred.Promise;
import org.jdeferred.impl.DefaultDeferredManager;

/* loaded from: classes3.dex */
public class AndroidDeferredManager extends DefaultDeferredManager {

    /* renamed from: d */
    public static Void[] f44350d = new Void[0];

    @Override // org.jdeferred.impl.AbstractDeferredManager
    /* renamed from: a */
    public <D, P> Promise<D, Throwable, P> mo348a(DeferredFutureTask<D, P> deferredFutureTask) {
        return (Promise<D, Throwable, P>) new AndroidDeferredObject(super.mo348a((DeferredFutureTask) deferredFutureTask)).mo333a();
    }
}
