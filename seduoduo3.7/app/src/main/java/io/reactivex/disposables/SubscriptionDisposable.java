package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SubscriptionDisposable extends ReferenceDisposable<Subscription> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo5637a(@NonNull Subscription subscription) {
        subscription.cancel();
    }
}
