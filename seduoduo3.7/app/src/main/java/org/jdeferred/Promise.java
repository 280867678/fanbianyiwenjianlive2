package org.jdeferred;

/* loaded from: classes3.dex */
public interface Promise<D, F, P> {

    /* loaded from: classes3.dex */
    public enum State {
        PENDING,
        REJECTED,
        RESOLVED
    }

    /* renamed from: a */
    Promise<D, F, P> mo329a(DoneCallback<D> doneCallback);

    /* renamed from: a */
    Promise<D, F, P> mo328a(FailCallback<F> failCallback);

    /* renamed from: a */
    Promise<D, F, P> mo327a(ProgressCallback<P> progressCallback);

    /* renamed from: b */
    Promise<D, F, P> mo326b(DoneCallback<D> doneCallback);
}
