package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, C> {

    /* renamed from: c */
    public final int f35918c;

    /* renamed from: d */
    public final int f35919d;

    /* renamed from: e */
    public final Callable<C> f35920e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super C> subscriber) {
        int i = this.f35918c;
        int i2 = this.f35919d;
        if (i == i2) {
            this.f35855b.m5745a((FlowableSubscriber) new PublisherBufferExactSubscriber(subscriber, i, this.f35920e));
        } else if (i2 > i) {
            this.f35855b.m5745a((FlowableSubscriber) new PublisherBufferSkipSubscriber(subscriber, i, i2, this.f35920e));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new PublisherBufferOverlappingSubscriber(subscriber, i, i2, this.f35920e));
        }
    }

    /* loaded from: classes2.dex */
    static final class PublisherBufferExactSubscriber<T, C extends Collection<? super T>> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super C> f35921a;

        /* renamed from: b */
        public final Callable<C> f35922b;

        /* renamed from: c */
        public final int f35923c;

        /* renamed from: d */
        public C f35924d;

        /* renamed from: e */
        public Subscription f35925e;

        /* renamed from: f */
        public boolean f35926f;

        /* renamed from: g */
        public int f35927g;

        public PublisherBufferExactSubscriber(Subscriber<? super C> subscriber, int i, Callable<C> callable) {
            this.f35921a = subscriber;
            this.f35923c = i;
            this.f35922b = callable;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35925e, subscription)) {
                this.f35925e = subscription;
                this.f35921a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                this.f35925e.mo287c(BackpressureHelper.m4692b(j, this.f35923c));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f35925e.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f35926f) {
                this.f35926f = true;
                C c = this.f35924d;
                if (c != null && !c.isEmpty()) {
                    this.f35921a.mo291a((Subscriber<? super C>) c);
                }
                this.f35921a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f35926f) {
                C c = this.f35924d;
                if (c == null) {
                    try {
                        C call = this.f35922b.call();
                        ObjectHelper.m5573a(call, "The bufferSupplier returned a null buffer");
                        c = call;
                        this.f35924d = c;
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        cancel();
                        mo290a(th);
                        return;
                    }
                }
                c.add(t);
                int i = this.f35927g + 1;
                if (i == this.f35923c) {
                    this.f35927g = 0;
                    this.f35924d = null;
                    this.f35921a.mo291a((Subscriber<? super C>) c);
                    return;
                }
                this.f35927g = i;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35926f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35926f = true;
            this.f35921a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements FlowableSubscriber<T>, Subscription, BooleanSupplier {

        /* renamed from: a */
        public final Subscriber<? super C> f35928a;

        /* renamed from: b */
        public final Callable<C> f35929b;

        /* renamed from: c */
        public final int f35930c;

        /* renamed from: d */
        public final int f35931d;

        /* renamed from: g */
        public Subscription f35934g;

        /* renamed from: h */
        public boolean f35935h;

        /* renamed from: i */
        public int f35936i;

        /* renamed from: j */
        public volatile boolean f35937j;

        /* renamed from: k */
        public long f35938k;

        /* renamed from: f */
        public final AtomicBoolean f35933f = new AtomicBoolean();

        /* renamed from: e */
        public final ArrayDeque<C> f35932e = new ArrayDeque<>();

        public PublisherBufferOverlappingSubscriber(Subscriber<? super C> subscriber, int i, int i2, Callable<C> callable) {
            this.f35928a = subscriber;
            this.f35930c = i;
            this.f35931d = i2;
            this.f35929b = callable;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35934g, subscription)) {
                this.f35934g = subscription;
                this.f35928a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && !QueueDrainHelper.m4625b(j, this.f35928a, this.f35932e, this, this)) {
                if (this.f35933f.get() || !this.f35933f.compareAndSet(false, true)) {
                    this.f35934g.mo287c(BackpressureHelper.m4692b(this.f35931d, j));
                    return;
                }
                this.f35934g.mo287c(BackpressureHelper.m4694a(this.f35930c, BackpressureHelper.m4692b(this.f35931d, j - 1)));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f35937j = true;
            this.f35934g.cancel();
        }

        @Override // io.reactivex.functions.BooleanSupplier
        public boolean getAsBoolean() {
            return this.f35937j;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f35935h) {
                ArrayDeque<C> arrayDeque = this.f35932e;
                int i = this.f35936i;
                int i2 = i + 1;
                if (i == 0) {
                    try {
                        C call = this.f35929b.call();
                        ObjectHelper.m5573a(call, "The bufferSupplier returned a null buffer");
                        arrayDeque.offer(call);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        cancel();
                        mo290a(th);
                        return;
                    }
                }
                C peek = arrayDeque.peek();
                if (peek != null && peek.size() + 1 == this.f35930c) {
                    arrayDeque.poll();
                    peek.add(t);
                    this.f35938k++;
                    this.f35928a.mo291a((Subscriber<? super C>) peek);
                }
                Iterator<C> it = arrayDeque.iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
                if (i2 == this.f35931d) {
                    i2 = 0;
                }
                this.f35936i = i2;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f35935h) {
                this.f35935h = true;
                long j = this.f35938k;
                if (j != 0) {
                    BackpressureHelper.m4690c(this, j);
                }
                QueueDrainHelper.m4629a(this.f35928a, this.f35932e, this, this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35935h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35935h = true;
            this.f35932e.clear();
            this.f35928a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super C> f35939a;

        /* renamed from: b */
        public final Callable<C> f35940b;

        /* renamed from: c */
        public final int f35941c;

        /* renamed from: d */
        public final int f35942d;

        /* renamed from: e */
        public C f35943e;

        /* renamed from: f */
        public Subscription f35944f;

        /* renamed from: g */
        public boolean f35945g;

        /* renamed from: h */
        public int f35946h;

        public PublisherBufferSkipSubscriber(Subscriber<? super C> subscriber, int i, int i2, Callable<C> callable) {
            this.f35939a = subscriber;
            this.f35941c = i;
            this.f35942d = i2;
            this.f35940b = callable;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35944f, subscription)) {
                this.f35944f = subscription;
                this.f35939a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (!SubscriptionHelper.m4703b(j)) {
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.f35944f.mo287c(BackpressureHelper.m4692b(this.f35942d, j));
                return;
            }
            this.f35944f.mo287c(BackpressureHelper.m4694a(BackpressureHelper.m4692b(j, this.f35941c), BackpressureHelper.m4692b(this.f35942d - this.f35941c, j - 1)));
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f35944f.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f35945g) {
                C c = this.f35943e;
                int i = this.f35946h;
                int i2 = i + 1;
                if (i == 0) {
                    try {
                        C call = this.f35940b.call();
                        ObjectHelper.m5573a(call, "The bufferSupplier returned a null buffer");
                        c = call;
                        this.f35943e = c;
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        cancel();
                        mo290a(th);
                        return;
                    }
                }
                if (c != null) {
                    c.add(t);
                    if (c.size() == this.f35941c) {
                        this.f35943e = null;
                        this.f35939a.mo291a((Subscriber<? super C>) c);
                    }
                }
                if (i2 == this.f35942d) {
                    i2 = 0;
                }
                this.f35946h = i2;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f35945g) {
                this.f35945g = true;
                C c = this.f35943e;
                this.f35943e = null;
                if (c != null) {
                    this.f35939a.mo291a((Subscriber<? super C>) c);
                }
                this.f35939a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35945g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35945g = true;
            this.f35943e = null;
            this.f35939a.mo290a(th);
        }
    }
}
