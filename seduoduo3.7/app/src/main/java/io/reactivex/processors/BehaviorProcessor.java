package io.reactivex.processors;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class BehaviorProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public static final Object[] f39917b = new Object[0];

    /* renamed from: c */
    public static final BehaviorSubscription[] f39918c = new BehaviorSubscription[0];

    /* renamed from: d */
    public static final BehaviorSubscription[] f39919d = new BehaviorSubscription[0];

    /* renamed from: k */
    public long f39926k;

    /* renamed from: i */
    public final AtomicReference<Object> f39924i = new AtomicReference<>();

    /* renamed from: f */
    public final ReadWriteLock f39921f = new ReentrantReadWriteLock();

    /* renamed from: g */
    public final Lock f39922g = this.f39921f.readLock();

    /* renamed from: h */
    public final Lock f39923h = this.f39921f.writeLock();

    /* renamed from: e */
    public final AtomicReference<BehaviorSubscription<T>[]> f39920e = new AtomicReference<>(f39918c);

    /* renamed from: j */
    public final AtomicReference<Throwable> f39925j = new AtomicReference<>();

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (this.f39925j.get() != null) {
            subscription.cancel();
        } else {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        BehaviorSubscription<T> behaviorSubscription = new BehaviorSubscription<>(subscriber, this);
        subscriber.mo289a((Subscription) behaviorSubscription);
        if (!m4571a((BehaviorSubscription) behaviorSubscription)) {
            Throwable th = this.f39925j.get();
            if (th == ExceptionHelper.f39818a) {
                subscriber.mo288c();
            } else {
                subscriber.mo290a(th);
            }
        } else if (behaviorSubscription.f39933g) {
            m4570b(behaviorSubscription);
        } else {
            behaviorSubscription.m4566b();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (this.f39925j.compareAndSet(null, ExceptionHelper.f39818a)) {
            Object c = NotificationLite.m4654c();
            for (BehaviorSubscription<T> behaviorSubscription : m4568f(c)) {
                behaviorSubscription.m4567a(c, this.f39926k);
            }
        }
    }

    /* renamed from: e */
    public void m4569e(Object obj) {
        Lock lock = this.f39923h;
        lock.lock();
        this.f39926k++;
        this.f39924i.lazySet(obj);
        lock.unlock();
    }

    /* renamed from: f */
    public BehaviorSubscription<T>[] m4568f(Object obj) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr = this.f39920e.get();
        BehaviorSubscription<T>[] behaviorSubscriptionArr2 = f39919d;
        if (!(behaviorSubscriptionArr == behaviorSubscriptionArr2 || (behaviorSubscriptionArr = this.f39920e.getAndSet(behaviorSubscriptionArr2)) == f39919d)) {
            m4569e(obj);
        }
        return behaviorSubscriptionArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class BehaviorSubscription<T> extends AtomicLong implements Subscription, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {

        /* renamed from: a */
        public final Subscriber<? super T> f39927a;

        /* renamed from: b */
        public final BehaviorProcessor<T> f39928b;

        /* renamed from: c */
        public boolean f39929c;

        /* renamed from: d */
        public boolean f39930d;

        /* renamed from: e */
        public AppendOnlyLinkedArrayList<Object> f39931e;

        /* renamed from: f */
        public boolean f39932f;

        /* renamed from: g */
        public volatile boolean f39933g;

        /* renamed from: h */
        public long f39934h;

        public BehaviorSubscription(Subscriber<? super T> subscriber, BehaviorProcessor<T> behaviorProcessor) {
            this.f39927a = subscriber;
            this.f39928b = behaviorProcessor;
        }

        /* renamed from: a */
        public void m4567a(Object obj, long j) {
            if (!this.f39933g) {
                if (!this.f39932f) {
                    synchronized (this) {
                        if (!this.f39933g) {
                            if (this.f39934h != j) {
                                if (this.f39930d) {
                                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39931e;
                                    if (appendOnlyLinkedArrayList == null) {
                                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                                        this.f39931e = appendOnlyLinkedArrayList;
                                    }
                                    appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) obj);
                                    return;
                                }
                                this.f39929c = true;
                                this.f39932f = true;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                test(obj);
            }
        }

        /* renamed from: b */
        public void m4566b() {
            if (!this.f39933g) {
                synchronized (this) {
                    if (!this.f39933g) {
                        if (!this.f39929c) {
                            BehaviorProcessor<T> behaviorProcessor = this.f39928b;
                            Lock lock = behaviorProcessor.f39922g;
                            lock.lock();
                            this.f39934h = behaviorProcessor.f39926k;
                            Object obj = behaviorProcessor.f39924i.get();
                            lock.unlock();
                            this.f39930d = obj != null;
                            this.f39929c = true;
                            if (obj != null && !test(obj)) {
                                m4565c();
                            }
                        }
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39933g) {
                this.f39933g = true;
                this.f39928b.m4570b(this);
            }
        }

        @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            if (this.f39933g) {
                return true;
            }
            if (NotificationLite.m4653c(obj)) {
                this.f39927a.mo288c();
                return true;
            } else if (NotificationLite.m4652d(obj)) {
                this.f39927a.mo290a(NotificationLite.m4662a(obj));
                return true;
            } else {
                long j = get();
                if (j != 0) {
                    Subscriber<? super T> subscriber = this.f39927a;
                    NotificationLite.m4657b(obj);
                    subscriber.mo291a((Subscriber<? super T>) obj);
                    if (j == Long.MAX_VALUE) {
                        return false;
                    }
                    decrementAndGet();
                    return false;
                }
                cancel();
                this.f39927a.mo290a((Throwable) new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
        }

        /* renamed from: c */
        public void m4565c() {
            AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
            while (!this.f39933g) {
                synchronized (this) {
                    appendOnlyLinkedArrayList = this.f39931e;
                    if (appendOnlyLinkedArrayList == null) {
                        this.f39930d = false;
                        return;
                    }
                    this.f39931e = null;
                }
                appendOnlyLinkedArrayList.m4700a((AppendOnlyLinkedArrayList.NonThrowingPredicate<? super Object>) this);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f39925j.get() == null) {
            NotificationLite.m4651e(t);
            m4569e(t);
            for (BehaviorSubscription<T> behaviorSubscription : this.f39920e.get()) {
                behaviorSubscription.m4567a(t, this.f39926k);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f39925j.compareAndSet(null, th)) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        Object a = NotificationLite.m4659a(th);
        for (BehaviorSubscription<T> behaviorSubscription : m4568f(a)) {
            behaviorSubscription.m4567a(a, this.f39926k);
        }
    }

    /* renamed from: b */
    public void m4570b(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription<T>[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.f39920e.get();
            int length = behaviorSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (behaviorSubscriptionArr[i2] == behaviorSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        behaviorSubscriptionArr2 = f39918c;
                    } else {
                        BehaviorSubscription<T>[] behaviorSubscriptionArr3 = new BehaviorSubscription[length - 1];
                        System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr3, 0, i);
                        System.arraycopy(behaviorSubscriptionArr, i + 1, behaviorSubscriptionArr3, i, (length - i) - 1);
                        behaviorSubscriptionArr2 = behaviorSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f39920e.compareAndSet(behaviorSubscriptionArr, behaviorSubscriptionArr2));
    }

    /* renamed from: a */
    public boolean m4571a(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription<T>[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.f39920e.get();
            if (behaviorSubscriptionArr == f39919d) {
                return false;
            }
            int length = behaviorSubscriptionArr.length;
            behaviorSubscriptionArr2 = new BehaviorSubscription[length + 1];
            System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr2, 0, length);
            behaviorSubscriptionArr2[length] = behaviorSubscription;
        } while (!this.f39920e.compareAndSet(behaviorSubscriptionArr, behaviorSubscriptionArr2));
        return true;
    }
}
