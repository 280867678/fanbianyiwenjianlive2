package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableScalarXMap {

    /* loaded from: classes2.dex */
    static final class ScalarXMapFlowable<T, R> extends Flowable<R> {

        /* renamed from: b */
        public final T f36901b;

        /* renamed from: c */
        public final Function<? super T, ? extends Publisher<? extends R>> f36902c;

        @Override // io.reactivex.Flowable
        /* renamed from: b */
        public void mo4536b(Subscriber<? super R> subscriber) {
            try {
                Publisher<? extends R> apply = this.f36902c.apply((T) this.f36901b);
                ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                Publisher<? extends R> publisher = apply;
                if (publisher instanceof Callable) {
                    try {
                        Object call = ((Callable) publisher).call();
                        if (call == null) {
                            EmptySubscription.m4717a(subscriber);
                        } else {
                            subscriber.mo289a((Subscription) new ScalarSubscription(subscriber, call));
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        EmptySubscription.m4718a(th, subscriber);
                    }
                } else {
                    publisher.mo292a(subscriber);
                }
            } catch (Throwable th2) {
                EmptySubscription.m4718a(th2, subscriber);
            }
        }
    }

    public FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, R> boolean m5305a(Publisher<T> publisher, Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function) {
        if (!(publisher instanceof Callable)) {
            return false;
        }
        try {
            Object obj = (Object) ((Callable) publisher).call();
            if (obj == 0) {
                EmptySubscription.m4717a(subscriber);
                return true;
            }
            try {
                Publisher<? extends R> apply = function.apply(obj);
                ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                Publisher<? extends R> publisher2 = apply;
                if (publisher2 instanceof Callable) {
                    try {
                        Object call = ((Callable) publisher2).call();
                        if (call == null) {
                            EmptySubscription.m4717a(subscriber);
                            return true;
                        }
                        subscriber.mo289a((Subscription) new ScalarSubscription(subscriber, call));
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        EmptySubscription.m4718a(th, subscriber);
                        return true;
                    }
                } else {
                    publisher2.mo292a(subscriber);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                EmptySubscription.m4718a(th2, subscriber);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.m5628b(th3);
            EmptySubscription.m4718a(th3, subscriber);
            return true;
        }
    }
}
