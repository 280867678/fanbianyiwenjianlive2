package p471rx;

import p471rx.functions.Cancellable;

/* renamed from: rx.SingleEmitter */
/* loaded from: classes2.dex */
public interface SingleEmitter<T> {
    void onError(Throwable th);

    void onSuccess(T t);

    void setCancellation(Cancellable cancellable);

    void setSubscription(Subscription subscription);
}
