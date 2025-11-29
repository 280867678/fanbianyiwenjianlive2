package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class CompletableConcat extends Completable {

    /* renamed from: a */
    public final Publisher<? extends CompletableSource> f35693a;

    /* renamed from: b */
    public final int f35694b;

    /* loaded from: classes2.dex */
    static final class CompletableConcatSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35695a;

        /* renamed from: b */
        public final int f35696b;

        /* renamed from: c */
        public final int f35697c;

        /* renamed from: d */
        public final ConcatInnerObserver f35698d = new ConcatInnerObserver(this);

        /* renamed from: e */
        public final AtomicBoolean f35699e = new AtomicBoolean();

        /* renamed from: f */
        public int f35700f;

        /* renamed from: g */
        public int f35701g;

        /* renamed from: h */
        public SimpleQueue<CompletableSource> f35702h;

        /* renamed from: i */
        public Subscription f35703i;

        /* renamed from: j */
        public volatile boolean f35704j;

        /* renamed from: k */
        public volatile boolean f35705k;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final CompletableConcatSubscriber f35706a;

            public ConcatInnerObserver(CompletableConcatSubscriber completableConcatSubscriber) {
                this.f35706a = completableConcatSubscriber;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f35706a.m5548e();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f35706a.m5549b(th);
            }
        }

        public CompletableConcatSubscriber(CompletableObserver completableObserver, int i) {
            this.f35695a = completableObserver;
            this.f35696b = i;
            this.f35697c = i - (i >> 2);
        }

        /* renamed from: b */
        public void m5550b() {
            if (getAndIncrement() == 0) {
                while (!mo123d()) {
                    if (!this.f35705k) {
                        boolean z = this.f35704j;
                        try {
                            CompletableSource poll = this.f35702h.poll();
                            boolean z2 = poll == null;
                            if (!z || !z2) {
                                if (!z2) {
                                    this.f35705k = true;
                                    poll.mo5750a(this.f35698d);
                                    m5547f();
                                }
                            } else if (this.f35699e.compareAndSet(false, true)) {
                                this.f35695a.mo4503c();
                                return;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            m5549b(th);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f35704j = true;
            m5550b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f35698d.get());
        }

        /* renamed from: e */
        public void m5548e() {
            this.f35705k = false;
            m5550b();
        }

        /* renamed from: f */
        public void m5547f() {
            if (this.f35700f != 1) {
                int i = this.f35701g + 1;
                if (i == this.f35697c) {
                    this.f35701g = 0;
                    this.f35703i.mo287c(i);
                    return;
                }
                this.f35701g = i;
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35703i, subscription)) {
                this.f35703i = subscription;
                int i = this.f35696b;
                long j = i == Integer.MAX_VALUE ? Long.MAX_VALUE : i;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(3);
                    if (a == 1) {
                        this.f35700f = a;
                        this.f35702h = queueSubscription;
                        this.f35704j = true;
                        this.f35695a.mo4508a(this);
                        m5550b();
                        return;
                    } else if (a == 2) {
                        this.f35700f = a;
                        this.f35702h = queueSubscription;
                        this.f35695a.mo4508a(this);
                        subscription.mo287c(j);
                        return;
                    }
                }
                int i2 = this.f35696b;
                if (i2 == Integer.MAX_VALUE) {
                    this.f35702h = new SpscLinkedArrayQueue(Flowable.m5733e());
                } else {
                    this.f35702h = new SpscArrayQueue(i2);
                }
                this.f35695a.mo4508a(this);
                subscription.mo287c(j);
            }
        }

        /* renamed from: b */
        public void m5549b(Throwable th) {
            if (this.f35699e.compareAndSet(false, true)) {
                this.f35703i.cancel();
                this.f35695a.mo4506a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void mo291a(CompletableSource completableSource) {
            if (this.f35700f != 0 || this.f35702h.offer(completableSource)) {
                m5550b();
            } else {
                mo290a((Throwable) new MissingBackpressureException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35699e.compareAndSet(false, true)) {
                DisposableHelper.m5617a(this.f35698d);
                this.f35695a.mo4506a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35703i.cancel();
            DisposableHelper.m5617a(this.f35698d);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35693a.mo292a(new CompletableConcatSubscriber(completableObserver, this.f35694b));
    }
}
