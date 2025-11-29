package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFlatMapMaybe<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f36352c;

    /* renamed from: d */
    public final boolean f36353d;

    /* renamed from: e */
    public final int f36354e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new FlatMapMaybeSubscriber(subscriber, this.f36352c, this.f36353d, this.f36354e));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f36355a;

        /* renamed from: b */
        public final boolean f36356b;

        /* renamed from: c */
        public final int f36357c;

        /* renamed from: h */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f36362h;

        /* renamed from: j */
        public Subscription f36364j;

        /* renamed from: k */
        public volatile boolean f36365k;

        /* renamed from: d */
        public final AtomicLong f36358d = new AtomicLong();

        /* renamed from: e */
        public final CompositeDisposable f36359e = new CompositeDisposable();

        /* renamed from: g */
        public final AtomicThrowable f36361g = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicInteger f36360f = new AtomicInteger(1);

        /* renamed from: i */
        public final AtomicReference<SpscLinkedArrayQueue<R>> f36363i = new AtomicReference<>();

        /* loaded from: classes2.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
            public InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                FlatMapMaybeSubscriber.this.m5447a((FlatMapMaybeSubscriber<T, InnerObserver>.InnerObserver) this, (InnerObserver) r);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                FlatMapMaybeSubscriber.this.m5446a(this, th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                FlatMapMaybeSubscriber.this.m5448a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z, int i) {
            this.f36355a = subscriber;
            this.f36362h = function;
            this.f36356b = z;
            this.f36357c = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36364j, subscription)) {
                this.f36364j = subscription;
                this.f36355a.mo289a((Subscription) this);
                int i = this.f36357c;
                if (i == Integer.MAX_VALUE) {
                    subscription.mo287c(Long.MAX_VALUE);
                } else {
                    subscription.mo287c(i);
                }
            }
        }

        /* renamed from: b */
        public void m5445b() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f36363i.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36360f.decrementAndGet();
            m5444d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36365k = true;
            this.f36364j.cancel();
            this.f36359e.mo124a();
        }

        /* renamed from: d */
        public void m5444d() {
            if (getAndIncrement() == 0) {
                m5443e();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0077, code lost:
            if (r13 != 0) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
            if (r17.f36365k == false) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
            m5445b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
            if (r17.f36356b != false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x008d, code lost:
            if (r17.f36361g.get() == null) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x008f, code lost:
            r2 = r17.f36361g.m4695b();
            m5445b();
            r1.mo290a(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x009b, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
            if (r2.get() != 0) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00a2, code lost:
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a4, code lost:
            r6 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
            r7 = r3.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
            if (r7 == null) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00b1, code lost:
            if (r7.isEmpty() == false) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00b3, code lost:
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00b4, code lost:
            if (r6 == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00b6, code lost:
            if (r12 == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00b8, code lost:
            r2 = r17.f36361g.m4695b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00be, code lost:
            if (r2 == null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00c0, code lost:
            r1.mo290a(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00c4, code lost:
            r1.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00c7, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00ca, code lost:
            if (r10 == 0) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00cc, code lost:
            io.reactivex.internal.util.BackpressureHelper.m4690c(r17.f36358d, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00d6, code lost:
            if (r17.f36357c == Integer.MAX_VALUE) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00d8, code lost:
            r17.f36364j.mo287c(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00dd, code lost:
            r5 = addAndGet(-r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
            return;
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5443e() {
            /*
                Method dump skipped, instructions count: 229
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe.FlatMapMaybeSubscriber.m5443e():void");
        }

        /* renamed from: f */
        public SpscLinkedArrayQueue<R> m5442f() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue<R> spscLinkedArrayQueue2 = this.f36363i.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue<>(Flowable.m5733e());
            } while (!this.f36363i.compareAndSet(null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36358d, j);
                m5444d();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            try {
                MaybeSource<? extends R> apply = this.f36362h.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = apply;
                this.f36360f.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.f36365k && this.f36359e.mo5602b(innerObserver)) {
                    maybeSource.mo5723a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f36364j.cancel();
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36360f.decrementAndGet();
            if (this.f36361g.m4696a(th)) {
                if (!this.f36356b) {
                    this.f36359e.mo124a();
                }
                m5444d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5447a(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, R r) {
            this.f36359e.mo5601c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    if (this.f36360f.decrementAndGet() != 0) {
                        z = false;
                    }
                    if (this.f36358d.get() != 0) {
                        this.f36355a.mo291a((Subscriber<? super R>) r);
                        SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f36363i.get();
                        if (!z || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                            BackpressureHelper.m4690c(this.f36358d, 1L);
                            if (this.f36357c != Integer.MAX_VALUE) {
                                this.f36364j.mo287c(1L);
                            }
                        } else {
                            Throwable b = this.f36361g.m4695b();
                            if (b != null) {
                                this.f36355a.mo290a(b);
                                return;
                            } else {
                                this.f36355a.mo288c();
                                return;
                            }
                        }
                    } else {
                        SpscLinkedArrayQueue<R> f = m5442f();
                        synchronized (f) {
                            f.offer(r);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    m5443e();
                }
            }
            SpscLinkedArrayQueue<R> f2 = m5442f();
            synchronized (f2) {
                f2.offer(r);
            }
            this.f36360f.decrementAndGet();
            if (getAndIncrement() != 0) {
                return;
            }
            m5443e();
        }

        /* renamed from: a */
        public void m5446a(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, Throwable th) {
            this.f36359e.mo5601c(innerObserver);
            if (this.f36361g.m4696a(th)) {
                if (!this.f36356b) {
                    this.f36364j.cancel();
                    this.f36359e.mo124a();
                } else if (this.f36357c != Integer.MAX_VALUE) {
                    this.f36364j.mo287c(1L);
                }
                this.f36360f.decrementAndGet();
                m5444d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5448a(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver) {
            this.f36359e.mo5601c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    if (this.f36360f.decrementAndGet() != 0) {
                        z = false;
                    }
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f36363i.get();
                    if (!z || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                        if (this.f36357c != Integer.MAX_VALUE) {
                            this.f36364j.mo287c(1L);
                        }
                        if (decrementAndGet() != 0) {
                            m5443e();
                            return;
                        }
                        return;
                    }
                    Throwable b = this.f36361g.m4695b();
                    if (b != null) {
                        this.f36355a.mo290a(b);
                        return;
                    } else {
                        this.f36355a.mo288c();
                        return;
                    }
                }
            }
            this.f36360f.decrementAndGet();
            if (this.f36357c != Integer.MAX_VALUE) {
                this.f36364j.mo287c(1L);
            }
            m5444d();
        }
    }
}
