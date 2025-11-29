package io.reactivex.processors;

import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class AsyncProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public static final AsyncSubscription[] f39911b = new AsyncSubscription[0];

    /* renamed from: c */
    public static final AsyncSubscription[] f39912c = new AsyncSubscription[0];

    /* renamed from: d */
    public final AtomicReference<AsyncSubscription<T>[]> f39913d = new AtomicReference<>(f39911b);

    /* renamed from: e */
    public Throwable f39914e;

    /* renamed from: f */
    public T f39915f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {

        /* renamed from: c */
        public final AsyncProcessor<T> f39916c;

        public AsyncSubscription(Subscriber<? super T> subscriber, AsyncProcessor<T> asyncProcessor) {
            super(subscriber);
            this.f39916c = asyncProcessor;
        }

        /* renamed from: a */
        public void m4573a(Throwable th) {
            if (m4721d()) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f39788a.mo290a(th);
            }
        }

        /* renamed from: c */
        public void m4572c() {
            if (!m4721d()) {
                this.f39788a.mo288c();
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (super.m4719e()) {
                this.f39916c.m4574b(this);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (this.f39913d.get() == f39912c) {
            subscription.cancel();
        } else {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        AsyncSubscription<T> asyncSubscription = new AsyncSubscription<>(subscriber, this);
        subscriber.mo289a((Subscription) asyncSubscription);
        if (!m4575a((AsyncSubscription) asyncSubscription)) {
            Throwable th = this.f39914e;
            if (th != null) {
                subscriber.mo290a(th);
                return;
            }
            T t = this.f39915f;
            if (t != null) {
                asyncSubscription.m4720d(t);
            } else {
                asyncSubscription.m4572c();
            }
        } else if (asyncSubscription.m4721d()) {
            m4574b(asyncSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f39913d.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f39912c;
        if (asyncSubscriptionArr != asyncSubscriptionArr2) {
            T t = this.f39915f;
            AsyncSubscription<T>[] andSet = this.f39913d.getAndSet(asyncSubscriptionArr2);
            int i = 0;
            if (t == null) {
                int length = andSet.length;
                while (i < length) {
                    andSet[i].m4572c();
                    i++;
                }
                return;
            }
            int length2 = andSet.length;
            while (i < length2) {
                andSet[i].m4720d(t);
                i++;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f39913d.get() != f39912c) {
            this.f39915f = t;
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f39913d.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f39912c;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39915f = null;
        this.f39914e = th;
        for (AsyncSubscription<T> asyncSubscription : this.f39913d.getAndSet(asyncSubscriptionArr2)) {
            asyncSubscription.m4573a(th);
        }
    }

    /* renamed from: b */
    public void m4574b(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription<T>[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.f39913d.get();
            int length = asyncSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (asyncSubscriptionArr[i2] == asyncSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        asyncSubscriptionArr2 = f39911b;
                    } else {
                        AsyncSubscription<T>[] asyncSubscriptionArr3 = new AsyncSubscription[length - 1];
                        System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr3, 0, i);
                        System.arraycopy(asyncSubscriptionArr, i + 1, asyncSubscriptionArr3, i, (length - i) - 1);
                        asyncSubscriptionArr2 = asyncSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f39913d.compareAndSet(asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    /* renamed from: a */
    public boolean m4575a(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription<T>[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.f39913d.get();
            if (asyncSubscriptionArr == f39912c) {
                return false;
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[length + 1];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!this.f39913d.compareAndSet(asyncSubscriptionArr, asyncSubscriptionArr2));
        return true;
    }
}
