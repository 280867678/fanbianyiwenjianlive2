package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableMap;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableCombineLatest<T, R> extends Flowable<R> {
    @Nullable

    /* renamed from: b */
    public final Publisher<? extends T>[] f36050b;
    @Nullable

    /* renamed from: c */
    public final Iterable<? extends Publisher<? extends T>> f36051c;

    /* renamed from: d */
    public final Function<? super Object[], ? extends R> f36052d;

    /* renamed from: e */
    public final int f36053e;

    /* renamed from: f */
    public final boolean f36054f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final CombineLatestCoordinator<T, ?> f36068a;

        /* renamed from: b */
        public final int f36069b;

        /* renamed from: c */
        public final int f36070c;

        /* renamed from: d */
        public final int f36071d;

        /* renamed from: e */
        public int f36072e;

        public CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i, int i2) {
            this.f36068a = combineLatestCoordinator;
            this.f36069b = i;
            this.f36070c = i2;
            this.f36071d = i2 - (i2 >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, this.f36070c);
        }

        /* renamed from: b */
        public void m5496b() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36068a.m5500b(this.f36069b);
        }

        /* renamed from: d */
        public void m5495d() {
            int i = this.f36072e + 1;
            if (i == this.f36071d) {
                this.f36072e = 0;
                get().mo287c(i);
                return;
            }
            this.f36072e = i;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36068a.m5505a(this.f36069b, (int) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36068a.m5504a(this.f36069b, th);
        }
    }

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            return FlowableCombineLatest.this.f36052d.apply(new Object[]{t});
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        int i;
        Publisher<? extends T>[] publisherArr = this.f36050b;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator<? extends Publisher<? extends T>> it = this.f36051c.iterator();
                ObjectHelper.m5573a(it, "The iterator returned is null");
                Iterator<? extends Publisher<? extends T>> it2 = it;
                i = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            Publisher<? extends T> next = it2.next();
                            ObjectHelper.m5573a(next, "The publisher returned by the iterator is null");
                            Publisher<? extends T> publisher = next;
                            if (i == publisherArr.length) {
                                Publisher<? extends T>[] publisherArr2 = new Publisher[(i >> 2) + i];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, i);
                                publisherArr = publisherArr2;
                            }
                            i++;
                            publisherArr[i] = publisher;
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            EmptySubscription.m4718a(th, subscriber);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        EmptySubscription.m4718a(th2, subscriber);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                EmptySubscription.m4718a(th3, subscriber);
                return;
            }
        } else {
            i = publisherArr.length;
        }
        if (i == 0) {
            EmptySubscription.m4717a(subscriber);
        } else if (i == 1) {
            publisherArr[0].mo292a(new FlowableMap.MapSubscriber(subscriber, new SingletonArrayFunc()));
        } else {
            CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(subscriber, this.f36052d, i, this.f36053e, this.f36054f);
            subscriber.mo289a((Subscription) combineLatestCoordinator);
            combineLatestCoordinator.m5502a(publisherArr, i);
        }
    }

    /* loaded from: classes2.dex */
    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {

        /* renamed from: a */
        public final Subscriber<? super R> f36055a;

        /* renamed from: b */
        public final Function<? super Object[], ? extends R> f36056b;

        /* renamed from: c */
        public final CombineLatestInnerSubscriber<T>[] f36057c;

        /* renamed from: d */
        public final SpscLinkedArrayQueue<Object> f36058d;

        /* renamed from: e */
        public final Object[] f36059e;

        /* renamed from: f */
        public final boolean f36060f;

        /* renamed from: g */
        public boolean f36061g;

        /* renamed from: h */
        public int f36062h;

        /* renamed from: i */
        public int f36063i;

        /* renamed from: j */
        public volatile boolean f36064j;

        /* renamed from: k */
        public final AtomicLong f36065k;

        /* renamed from: l */
        public volatile boolean f36066l;

        /* renamed from: m */
        public final AtomicReference<Throwable> f36067m;

        public CombineLatestCoordinator(Subscriber<? super R> subscriber, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.f36055a = subscriber;
            this.f36056b = function;
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                combineLatestInnerSubscriberArr[i3] = new CombineLatestInnerSubscriber<>(this, i3, i2);
            }
            this.f36057c = combineLatestInnerSubscriberArr;
            this.f36059e = new Object[i];
            this.f36058d = new SpscLinkedArrayQueue<>(i2);
            this.f36065k = new AtomicLong();
            this.f36067m = new AtomicReference<>();
            this.f36060f = z;
        }

        /* renamed from: a */
        public void m5502a(Publisher<? extends T>[] publisherArr, int i) {
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = this.f36057c;
            for (int i2 = 0; i2 < i && !this.f36066l && !this.f36064j; i2++) {
                publisherArr[i2].mo292a(combineLatestInnerSubscriberArr[i2]);
            }
        }

        /* renamed from: b */
        public void m5500b(int i) {
            synchronized (this) {
                Object[] objArr = this.f36059e;
                if (objArr[i] != null) {
                    int i2 = this.f36063i + 1;
                    if (i2 == objArr.length) {
                        this.f36066l = true;
                    } else {
                        this.f36063i = i2;
                        return;
                    }
                } else {
                    this.f36066l = true;
                }
                m5501b();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36065k, j);
                m5501b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36064j = true;
            m5499d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36058d.clear();
        }

        /* renamed from: d */
        public void m5499d() {
            for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : this.f36057c) {
                combineLatestInnerSubscriber.m5496b();
            }
        }

        /* renamed from: e */
        public void m5498e() {
            int i;
            Subscriber<? super R> subscriber = this.f36055a;
            SpscLinkedArrayQueue<?> spscLinkedArrayQueue = this.f36058d;
            int i2 = 1;
            do {
                long j = this.f36065k.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z = this.f36066l;
                    Object poll = spscLinkedArrayQueue.poll();
                    boolean z2 = poll == null;
                    if (!m5503a(z, z2, subscriber, spscLinkedArrayQueue)) {
                        if (z2) {
                            break;
                        }
                        try {
                            Object obj = (R) this.f36056b.apply((Object[]) spscLinkedArrayQueue.poll());
                            ObjectHelper.m5573a(obj, "The combiner returned a null value");
                            subscriber.mo291a((Subscriber<? super R>) obj);
                            ((CombineLatestInnerSubscriber) poll).m5495d();
                            j2++;
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            m5499d();
                            ExceptionHelper.m4674a(this.f36067m, th);
                            subscriber.mo290a(ExceptionHelper.m4675a(this.f36067m));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (i != 0 || !m5503a(this.f36066l, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                        this.f36065k.addAndGet(-j2);
                    }
                    i2 = addAndGet(-i2);
                } else {
                    return;
                }
            } while (i2 != 0);
        }

        /* renamed from: f */
        public void m5497f() {
            Subscriber<? super R> subscriber = this.f36055a;
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f36058d;
            int i = 1;
            while (!this.f36064j) {
                Throwable th = this.f36067m.get();
                if (th != null) {
                    spscLinkedArrayQueue.clear();
                    subscriber.mo290a(th);
                    return;
                }
                boolean z = this.f36066l;
                boolean isEmpty = spscLinkedArrayQueue.isEmpty();
                if (!isEmpty) {
                    subscriber.mo291a((Subscriber<? super R>) null);
                }
                if (!z || !isEmpty) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    subscriber.mo288c();
                    return;
                }
            }
            spscLinkedArrayQueue.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36058d.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Object poll = this.f36058d.poll();
            if (poll == null) {
                return null;
            }
            R apply = this.f36056b.apply((Object[]) this.f36058d.poll());
            ObjectHelper.m5573a(apply, "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) poll).m5495d();
            return apply;
        }

        /* renamed from: a */
        public void m5505a(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.f36059e;
                int i2 = this.f36062h;
                if (objArr[i] == null) {
                    i2++;
                    this.f36062h = i2;
                }
                objArr[i] = t;
                if (objArr.length == i2) {
                    this.f36058d.m4801a(this.f36057c[i], (CombineLatestInnerSubscriber<T>) objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                this.f36057c[i].m5495d();
            } else {
                m5501b();
            }
        }

        /* renamed from: b */
        public void m5501b() {
            if (getAndIncrement() == 0) {
                if (this.f36061g) {
                    m5497f();
                } else {
                    m5498e();
                }
            }
        }

        /* renamed from: a */
        public void m5504a(int i, Throwable th) {
            if (!ExceptionHelper.m4674a(this.f36067m, th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f36060f) {
                m5499d();
                this.f36066l = true;
                m5501b();
            } else {
                m5500b(i);
            }
        }

        /* renamed from: a */
        public boolean m5503a(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            if (this.f36064j) {
                m5499d();
                spscLinkedArrayQueue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!this.f36060f) {
                    Throwable a = ExceptionHelper.m4675a(this.f36067m);
                    if (a != null && a != ExceptionHelper.f39818a) {
                        m5499d();
                        spscLinkedArrayQueue.clear();
                        subscriber.mo290a(a);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        m5499d();
                        subscriber.mo288c();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    m5499d();
                    Throwable a2 = ExceptionHelper.m4675a(this.f36067m);
                    if (a2 == null || a2 == ExceptionHelper.f39818a) {
                        subscriber.mo288c();
                    } else {
                        subscriber.mo290a(a2);
                    }
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            boolean z = false;
            if ((i & 4) != 0) {
                return 0;
            }
            int i2 = i & 2;
            if (i2 != 0) {
                z = true;
            }
            this.f36061g = z;
            return i2;
        }
    }
}
