package rxc;

import rxc.AsyncEmitter;
import rxc.annotations.Experimental;

@Experimental
/* loaded from: classes6.dex */
public interface CompletableEmitter {
    void onCompleted();

    void onError(Throwable th);

    void setCancellation(AsyncEmitter.Cancellable cancellable);

    void setSubscription(Subscription subscription);
}
