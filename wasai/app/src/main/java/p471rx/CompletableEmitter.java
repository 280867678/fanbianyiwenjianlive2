package p471rx;

import p471rx.functions.Cancellable;

/* renamed from: rx.CompletableEmitter */
/* loaded from: classes2.dex */
public interface CompletableEmitter {
    void onCompleted();

    void onError(Throwable th);

    void setCancellation(Cancellable cancellable);

    void setSubscription(Subscription subscription);
}
