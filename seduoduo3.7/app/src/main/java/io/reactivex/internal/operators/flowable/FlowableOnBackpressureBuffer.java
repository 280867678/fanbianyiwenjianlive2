package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureBuffer<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final int f36655c;

    /* renamed from: d */
    public final boolean f36656d;

    /* renamed from: e */
    public final boolean f36657e;

    /* renamed from: f */
    public final Action f36658f;

    public FlowableOnBackpressureBuffer(Flowable<T> flowable, int i, boolean z, boolean z2, Action action) {
        super(flowable);
        this.f36655c = i;
        this.f36656d = z;
        this.f36657e = z2;
        this.f36658f = action;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new BackpressureBufferSubscriber(subscriber, this.f36655c, this.f36656d, this.f36657e, this.f36658f));
    }

    /* loaded from: classes2.dex */
    static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36659a;

        /* renamed from: b */
        public final SimplePlainQueue<T> f36660b;

        /* renamed from: c */
        public final boolean f36661c;

        /* renamed from: d */
        public final Action f36662d;

        /* renamed from: e */
        public Subscription f36663e;

        /* renamed from: f */
        public volatile boolean f36664f;

        /* renamed from: g */
        public volatile boolean f36665g;

        /* renamed from: h */
        public Throwable f36666h;

        /* renamed from: i */
        public final AtomicLong f36667i = new AtomicLong();

        /* renamed from: j */
        public boolean f36668j;

        public BackpressureBufferSubscriber(Subscriber<? super T> subscriber, int i, boolean z, boolean z2, Action action) {
            SimplePlainQueue<T> simplePlainQueue;
            this.f36659a = subscriber;
            this.f36662d = action;
            this.f36661c = z2;
            if (z) {
                simplePlainQueue = new SpscLinkedArrayQueue<>(i);
            } else {
                simplePlainQueue = new SpscArrayQueue<>(i);
            }
            this.f36660b = simplePlainQueue;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36663e, subscription)) {
                this.f36663e = subscription;
                this.f36659a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5367b() {
            int i;
            if (getAndIncrement() == 0) {
                SimplePlainQueue<T> simplePlainQueue = this.f36660b;
                Subscriber<? super T> subscriber = this.f36659a;
                int i2 = 1;
                while (!m5368a(this.f36665g, simplePlainQueue.isEmpty(), subscriber)) {
                    long j = this.f36667i.get();
                    long j2 = 0;
                    while (true) {
                        i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                        if (i == 0) {
                            break;
                        }
                        boolean z = this.f36665g;
                        Object obj = (T) simplePlainQueue.poll();
                        boolean z2 = obj == null;
                        if (!m5368a(z, z2, subscriber)) {
                            if (z2) {
                                break;
                            }
                            subscriber.mo291a((Subscriber<? super T>) obj);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (i != 0 || !m5368a(this.f36665g, simplePlainQueue.isEmpty(), subscriber)) {
                        if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                            this.f36667i.addAndGet(-j2);
                        }
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36665g = true;
            if (this.f36668j) {
                this.f36659a.mo288c();
            } else {
                m5367b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36664f) {
                this.f36664f = true;
                this.f36663e.cancel();
                if (getAndIncrement() == 0) {
                    this.f36660b.clear();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36660b.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36660b.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            return this.f36660b.poll();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36660b.offer(t)) {
                this.f36663e.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.f36662d.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    missingBackpressureException.initCause(th);
                }
                mo290a((Throwable) missingBackpressureException);
            } else if (this.f36668j) {
                this.f36659a.mo291a((Subscriber<? super T>) null);
            } else {
                m5367b();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (!this.f36668j && SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36667i, j);
                m5367b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36666h = th;
            this.f36665g = true;
            if (this.f36668j) {
                this.f36659a.mo290a(th);
            } else {
                m5367b();
            }
        }

        /* renamed from: a */
        public boolean m5368a(boolean z, boolean z2, Subscriber<? super T> subscriber) {
            if (this.f36664f) {
                this.f36660b.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!this.f36661c) {
                    Throwable th = this.f36666h;
                    if (th != null) {
                        this.f36660b.clear();
                        subscriber.mo290a(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        subscriber.mo288c();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.f36666h;
                    if (th2 != null) {
                        subscriber.mo290a(th2);
                    } else {
                        subscriber.mo288c();
                    }
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f36668j = true;
            return 2;
        }
    }
}
