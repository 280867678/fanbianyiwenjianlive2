package io.reactivex.parallel;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.subscriptions.EmptySubscription;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public abstract class ParallelFlowable<T> {
    /* renamed from: a */
    public abstract int mo4608a();

    /* renamed from: a */
    public abstract void mo4607a(@NonNull Subscriber<? super T>[] subscriberArr);

    /* renamed from: b */
    public final boolean m4606b(@NonNull Subscriber<?>[] subscriberArr) {
        int a = mo4608a();
        if (subscriberArr.length == a) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + a + ", subscribers = " + subscriberArr.length);
        for (Subscriber<?> subscriber : subscriberArr) {
            EmptySubscription.m4718a(illegalArgumentException, subscriber);
        }
        return false;
    }
}
