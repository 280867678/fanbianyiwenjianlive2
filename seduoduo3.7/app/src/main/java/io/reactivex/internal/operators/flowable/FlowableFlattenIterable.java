package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFlattenIterable<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends Iterable<? extends R>> f36385c;

    /* renamed from: d */
    public final int f36386d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        Flowable<T> flowable = this.f35855b;
        if (flowable instanceof Callable) {
            try {
                Object call = ((Callable) flowable).call();
                if (call == null) {
                    EmptySubscription.m4717a(subscriber);
                    return;
                }
                try {
                    FlowableFromIterable.m5430a(subscriber, this.f36385c.apply(call).iterator());
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    EmptySubscription.m4718a(th, subscriber);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                EmptySubscription.m4718a(th2, subscriber);
            }
        } else {
            flowable.m5745a((FlowableSubscriber) new FlattenIterableSubscriber(subscriber, this.f36385c, this.f36386d));
        }
    }

    /* loaded from: classes2.dex */
    static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super R> f36387a;

        /* renamed from: b */
        public final Function<? super T, ? extends Iterable<? extends R>> f36388b;

        /* renamed from: c */
        public final int f36389c;

        /* renamed from: d */
        public final int f36390d;

        /* renamed from: f */
        public Subscription f36392f;

        /* renamed from: g */
        public SimpleQueue<T> f36393g;

        /* renamed from: h */
        public volatile boolean f36394h;

        /* renamed from: i */
        public volatile boolean f36395i;

        /* renamed from: k */
        public Iterator<? extends R> f36397k;

        /* renamed from: l */
        public int f36398l;

        /* renamed from: m */
        public int f36399m;

        /* renamed from: j */
        public final AtomicReference<Throwable> f36396j = new AtomicReference<>();

        /* renamed from: e */
        public final AtomicLong f36391e = new AtomicLong();

        public FlattenIterableSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
            this.f36387a = subscriber;
            this.f36388b = function;
            this.f36389c = i;
            this.f36390d = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36392f, subscription)) {
                this.f36392f = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(3);
                    if (a == 1) {
                        this.f36399m = a;
                        this.f36393g = queueSubscription;
                        this.f36394h = true;
                        this.f36387a.mo289a((Subscription) this);
                        return;
                    } else if (a == 2) {
                        this.f36399m = a;
                        this.f36393g = queueSubscription;
                        this.f36387a.mo289a((Subscription) this);
                        subscription.mo287c(this.f36389c);
                        return;
                    }
                }
                this.f36393g = new SpscArrayQueue(this.f36389c);
                this.f36387a.mo289a((Subscription) this);
                subscription.mo287c(this.f36389c);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x00f7, code lost:
            if (r13 != r9) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00f9, code lost:
            r5 = r18.f36394h;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ff, code lost:
            if (r3.isEmpty() == false) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0101, code lost:
            if (r6 != null) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0103, code lost:
            r15 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0105, code lost:
            r15 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x010a, code lost:
            if (m5434a(r5, r15, r2, r3) == false) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x010f, code lost:
            if (r13 == 0) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0118, code lost:
            if (r9 == Long.MAX_VALUE) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x011a, code lost:
            r18.f36391e.addAndGet(-r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0120, code lost:
            if (r6 != null) goto L68;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5433b() {
            /*
                Method dump skipped, instructions count: 302
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlattenIterable.FlattenIterableSubscriber.m5433b():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36394h) {
                this.f36394h = true;
                m5433b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36395i) {
                this.f36395i = true;
                this.f36392f.cancel();
                if (getAndIncrement() == 0) {
                    this.f36393g.clear();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36397k = null;
            this.f36393g.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36397k == null && this.f36393g.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f36397k;
            while (true) {
                if (it == null) {
                    T poll = this.f36393g.poll();
                    if (poll != null) {
                        it = this.f36388b.apply(poll).iterator();
                        if (it.hasNext()) {
                            this.f36397k = it;
                            break;
                        }
                        it = null;
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            R next = it.next();
            ObjectHelper.m5573a(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f36397k = null;
            }
            return next;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36391e, j);
                m5433b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36394h) {
                if (this.f36399m != 0 || this.f36393g.offer(t)) {
                    m5433b();
                } else {
                    mo290a((Throwable) new MissingBackpressureException("Queue is full?!"));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36394h || !ExceptionHelper.m4674a(this.f36396j, th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36394h = true;
            m5433b();
        }

        /* renamed from: a */
        public void m5435a(boolean z) {
            if (z) {
                int i = this.f36398l + 1;
                if (i == this.f36390d) {
                    this.f36398l = 0;
                    this.f36392f.mo287c(i);
                    return;
                }
                this.f36398l = i;
            }
        }

        /* renamed from: a */
        public boolean m5434a(boolean z, boolean z2, Subscriber<?> subscriber, SimpleQueue<?> simpleQueue) {
            if (this.f36395i) {
                this.f36397k = null;
                simpleQueue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (this.f36396j.get() != null) {
                    Throwable a = ExceptionHelper.m4675a(this.f36396j);
                    this.f36397k = null;
                    simpleQueue.clear();
                    subscriber.mo290a(a);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    subscriber.mo288c();
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return ((i & 1) == 0 || this.f36399m != 1) ? 0 : 1;
        }
    }
}
