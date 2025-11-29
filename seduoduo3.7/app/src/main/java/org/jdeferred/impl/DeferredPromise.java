package org.jdeferred.impl;

import org.jdeferred.DoneCallback;
import org.jdeferred.FailCallback;
import org.jdeferred.ProgressCallback;
import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class DeferredPromise<D, F, P> implements Promise<D, F, P> {

    /* renamed from: a */
    public final Promise<D, F, P> f44379a;

    @Override // org.jdeferred.Promise
    /* renamed from: a */
    public Promise<D, F, P> mo329a(DoneCallback<D> doneCallback) {
        return this.f44379a.mo329a(doneCallback);
    }

    @Override // org.jdeferred.Promise
    /* renamed from: b */
    public Promise<D, F, P> mo326b(DoneCallback<D> doneCallback) {
        return this.f44379a.mo326b(doneCallback);
    }

    @Override // org.jdeferred.Promise
    /* renamed from: a */
    public Promise<D, F, P> mo328a(FailCallback<F> failCallback) {
        return this.f44379a.mo328a(failCallback);
    }

    @Override // org.jdeferred.Promise
    /* renamed from: a */
    public Promise<D, F, P> mo327a(ProgressCallback<P> progressCallback) {
        return this.f44379a.mo327a(progressCallback);
    }
}
