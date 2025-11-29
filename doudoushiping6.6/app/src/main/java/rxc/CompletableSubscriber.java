package rxc;

import rxc.annotations.Experimental;

@Experimental
/* loaded from: classes6.dex */
public interface CompletableSubscriber {
    void onCompleted();

    void onError(Throwable th);

    void onSubscribe(Subscription subscription);
}
