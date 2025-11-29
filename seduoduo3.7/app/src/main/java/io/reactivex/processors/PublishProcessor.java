package io.reactivex.processors;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class PublishProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public static final PublishSubscription[] f39952b = new PublishSubscription[0];

    /* renamed from: c */
    public static final PublishSubscription[] f39953c = new PublishSubscription[0];

    /* renamed from: d */
    public final AtomicReference<PublishSubscription<T>[]> f39954d = new AtomicReference<>(f39953c);

    /* renamed from: e */
    public Throwable f39955e;

    /* renamed from: a */
    public boolean m4557a(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription<T>[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.f39954d.get();
            if (publishSubscriptionArr == f39952b) {
                return false;
            }
            int length = publishSubscriptionArr.length;
            publishSubscriptionArr2 = new PublishSubscription[length + 1];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
        } while (!this.f39954d.compareAndSet(publishSubscriptionArr, publishSubscriptionArr2));
        return true;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        PublishSubscription<T> publishSubscription = new PublishSubscription<>(subscriber, this);
        subscriber.mo289a((Subscription) publishSubscription);
        if (!m4557a((PublishSubscription) publishSubscription)) {
            Throwable th = this.f39955e;
            if (th != null) {
                subscriber.mo290a(th);
            } else {
                subscriber.mo288c();
            }
        } else if (publishSubscription.m4553b()) {
            m4556b(publishSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        PublishSubscription<T>[] publishSubscriptionArr = this.f39954d.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = f39952b;
        if (publishSubscriptionArr != publishSubscriptionArr2) {
            for (PublishSubscription<T> publishSubscription : this.f39954d.getAndSet(publishSubscriptionArr2)) {
                publishSubscription.m4552c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class PublishSubscription<T> extends AtomicLong implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39956a;

        /* renamed from: b */
        public final PublishProcessor<T> f39957b;

        public PublishSubscription(Subscriber<? super T> subscriber, PublishProcessor<T> publishProcessor) {
            this.f39956a = subscriber;
            this.f39957b = publishProcessor;
        }

        /* renamed from: a */
        public void m4555a(T t) {
            long j = get();
            if (j != Long.MIN_VALUE) {
                if (j != 0) {
                    this.f39956a.mo291a((Subscriber<? super T>) t);
                    BackpressureHelper.m4689d(this, 1L);
                    return;
                }
                cancel();
                this.f39956a.mo290a((Throwable) new MissingBackpressureException("Could not emit value due to lack of requests"));
            }
        }

        /* renamed from: b */
        public boolean m4553b() {
            return get() == Long.MIN_VALUE;
        }

        /* renamed from: c */
        public void m4552c() {
            if (get() != Long.MIN_VALUE) {
                this.f39956a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f39957b.m4556b(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4691b(this, j);
            }
        }

        /* renamed from: a */
        public void m4554a(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f39956a.mo290a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (this.f39954d.get() == f39952b) {
            subscription.cancel();
        } else {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    /* renamed from: b */
    public void m4556b(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription<T>[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.f39954d.get();
            if (publishSubscriptionArr != f39952b && publishSubscriptionArr != f39953c) {
                int length = publishSubscriptionArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (publishSubscriptionArr[i2] == publishSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        publishSubscriptionArr2 = f39953c;
                    } else {
                        PublishSubscription<T>[] publishSubscriptionArr3 = new PublishSubscription[length - 1];
                        System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr3, 0, i);
                        System.arraycopy(publishSubscriptionArr, i + 1, publishSubscriptionArr3, i, (length - i) - 1);
                        publishSubscriptionArr2 = publishSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f39954d.compareAndSet(publishSubscriptionArr, publishSubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubscription<T> publishSubscription : this.f39954d.get()) {
            publishSubscription.m4555a((PublishSubscription<T>) t);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishSubscription<T>[] publishSubscriptionArr = this.f39954d.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = f39952b;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39955e = th;
        for (PublishSubscription<T> publishSubscription : this.f39954d.getAndSet(publishSubscriptionArr2)) {
            publishSubscription.m4554a(th);
        }
    }
}
