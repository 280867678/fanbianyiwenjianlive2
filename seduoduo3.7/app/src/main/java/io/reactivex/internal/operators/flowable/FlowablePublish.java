package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T> {

    /* renamed from: b */
    public final Flowable<T> f36708b;

    /* renamed from: c */
    public final AtomicReference<PublishSubscriber<T>> f36709c;

    /* renamed from: d */
    public final int f36710d;

    /* renamed from: e */
    public final Publisher<T> f36711e;

    /* loaded from: classes2.dex */
    static final class FlowablePublisher<T> implements Publisher<T> {

        /* renamed from: a */
        public final AtomicReference<PublishSubscriber<T>> f36712a;

        /* renamed from: b */
        public final int f36713b;

        @Override // org.reactivestreams.Publisher
        /* renamed from: a */
        public void mo292a(Subscriber<? super T> subscriber) {
            PublishSubscriber<T> publishSubscriber;
            InnerSubscriber<T> innerSubscriber = new InnerSubscriber<>(subscriber);
            subscriber.mo289a((Subscription) innerSubscriber);
            while (true) {
                publishSubscriber = this.f36712a.get();
                if (publishSubscriber == null || publishSubscriber.mo123d()) {
                    PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.f36712a, this.f36713b);
                    if (!this.f36712a.compareAndSet(publishSubscriber, publishSubscriber2)) {
                        continue;
                    } else {
                        publishSubscriber = publishSubscriber2;
                    }
                }
                if (publishSubscriber.m5362a((InnerSubscriber) innerSubscriber)) {
                    break;
                }
            }
            if (innerSubscriber.get() == Long.MIN_VALUE) {
                publishSubscriber.m5359b(innerSubscriber);
            } else {
                innerSubscriber.f36715b = publishSubscriber;
            }
            publishSubscriber.m5360b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InnerSubscriber<T> extends AtomicLong implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36714a;

        /* renamed from: b */
        public volatile PublishSubscriber<T> f36715b;

        /* renamed from: c */
        public long f36716c;

        public InnerSubscriber(Subscriber<? super T> subscriber) {
            this.f36714a = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4691b(this, j);
                PublishSubscriber<T> publishSubscriber = this.f36715b;
                if (publishSubscriber != null) {
                    publishSubscriber.m5360b();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            PublishSubscriber<T> publishSubscriber;
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (publishSubscriber = this.f36715b) != null) {
                publishSubscriber.m5359b(this);
                publishSubscriber.m5360b();
            }
        }
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    /* renamed from: a */
    public void mo5332a(Consumer<? super Disposable> consumer) {
        PublishSubscriber<T> publishSubscriber;
        while (true) {
            publishSubscriber = this.f36709c.get();
            if (publishSubscriber != null && !publishSubscriber.mo123d()) {
                break;
            }
            PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.f36709c, this.f36710d);
            if (this.f36709c.compareAndSet(publishSubscriber, publishSubscriber2)) {
                publishSubscriber = publishSubscriber2;
                break;
            }
        }
        boolean z = true;
        if (publishSubscriber.f36722f.get() || !publishSubscriber.f36722f.compareAndSet(false, true)) {
            z = false;
        }
        try {
            consumer.accept(publishSubscriber);
            if (z) {
                this.f36708b.m5745a((FlowableSubscriber) publishSubscriber);
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            throw ExceptionHelper.m4673b(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f36711e.mo292a(subscriber);
    }

    /* loaded from: classes2.dex */
    static final class PublishSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public static final InnerSubscriber[] f36717a = new InnerSubscriber[0];

        /* renamed from: b */
        public static final InnerSubscriber[] f36718b = new InnerSubscriber[0];

        /* renamed from: c */
        public final AtomicReference<PublishSubscriber<T>> f36719c;

        /* renamed from: d */
        public final int f36720d;

        /* renamed from: h */
        public volatile Object f36724h;

        /* renamed from: i */
        public int f36725i;

        /* renamed from: j */
        public volatile SimpleQueue<T> f36726j;

        /* renamed from: g */
        public final AtomicReference<Subscription> f36723g = new AtomicReference<>();

        /* renamed from: e */
        public final AtomicReference<InnerSubscriber<T>[]> f36721e = new AtomicReference<>(f36717a);

        /* renamed from: f */
        public final AtomicBoolean f36722f = new AtomicBoolean();

        public PublishSubscriber(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.f36719c = atomicReference;
            this.f36720d = i;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            InnerSubscriber<T>[] innerSubscriberArr = this.f36721e.get();
            InnerSubscriber<T>[] innerSubscriberArr2 = f36718b;
            if (innerSubscriberArr != innerSubscriberArr2 && this.f36721e.getAndSet(innerSubscriberArr2) != f36718b) {
                this.f36719c.compareAndSet(this, null);
                SubscriptionHelper.m4709a(this.f36723g);
            }
        }

        /* renamed from: b */
        public void m5359b(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber<T>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.f36721e.get();
                int length = innerSubscriberArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerSubscriberArr[i2].equals(innerSubscriber)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerSubscriberArr2 = f36717a;
                        } else {
                            InnerSubscriber<T>[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                            System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i);
                            System.arraycopy(innerSubscriberArr, i + 1, innerSubscriberArr3, i, (length - i) - 1);
                            innerSubscriberArr2 = innerSubscriberArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f36721e.compareAndSet(innerSubscriberArr, innerSubscriberArr2));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f36724h == null) {
                this.f36724h = NotificationLite.m4654c();
                m5360b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36721e.get() == f36718b;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this.f36723g, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f36725i = a;
                        this.f36726j = queueSubscription;
                        this.f36724h = NotificationLite.m4654c();
                        m5360b();
                        return;
                    } else if (a == 2) {
                        this.f36725i = a;
                        this.f36726j = queueSubscription;
                        subscription.mo287c(this.f36720d);
                        return;
                    }
                }
                this.f36726j = new SpscArrayQueue(this.f36720d);
                subscription.mo287c(this.f36720d);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0169, code lost:
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x013c, code lost:
            if (r8 == 0) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0141, code lost:
            if (r25.f36725i == 1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0143, code lost:
            r25.f36723g.get().mo287c(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0154, code lost:
            if (r14 == 0) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0156, code lost:
            if (r0 != false) goto L84;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5360b() {
            /*
                Method dump skipped, instructions count: 364
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber.m5360b():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f36725i != 0 || this.f36726j.offer(t)) {
                m5360b();
            } else {
                mo290a((Throwable) new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36724h == null) {
                this.f36724h = NotificationLite.m4659a(th);
                m5360b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public boolean m5362a(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber<T>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.f36721e.get();
                if (innerSubscriberArr == f36718b) {
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!this.f36721e.compareAndSet(innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        /* renamed from: a */
        public boolean m5361a(Object obj, boolean z) {
            int i = 0;
            if (obj != null) {
                if (!NotificationLite.m4653c(obj)) {
                    Throwable a = NotificationLite.m4662a(obj);
                    this.f36719c.compareAndSet(this, null);
                    InnerSubscriber<T>[] andSet = this.f36721e.getAndSet(f36718b);
                    if (andSet.length != 0) {
                        int length = andSet.length;
                        while (i < length) {
                            andSet[i].f36714a.mo290a(a);
                            i++;
                        }
                    } else {
                        RxJavaPlugins.m4582b(a);
                    }
                    return true;
                } else if (z) {
                    this.f36719c.compareAndSet(this, null);
                    InnerSubscriber<T>[] andSet2 = this.f36721e.getAndSet(f36718b);
                    int length2 = andSet2.length;
                    while (i < length2) {
                        andSet2[i].f36714a.mo288c();
                        i++;
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
