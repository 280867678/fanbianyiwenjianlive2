package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36669c;

    /* renamed from: d */
    public final Action f36670d;

    /* renamed from: e */
    public final BackpressureOverflowStrategy f36671e;

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C51611 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36672a = new int[BackpressureOverflowStrategy.values().length];

        static {
            try {
                f36672a[BackpressureOverflowStrategy.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36672a[BackpressureOverflowStrategy.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new OnBackpressureBufferStrategySubscriber(subscriber, this.f36670d, this.f36671e, this.f36669c));
    }

    /* loaded from: classes2.dex */
    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36673a;

        /* renamed from: b */
        public final Action f36674b;

        /* renamed from: c */
        public final BackpressureOverflowStrategy f36675c;

        /* renamed from: d */
        public final long f36676d;

        /* renamed from: e */
        public final AtomicLong f36677e = new AtomicLong();

        /* renamed from: f */
        public final Deque<T> f36678f = new ArrayDeque();

        /* renamed from: g */
        public Subscription f36679g;

        /* renamed from: h */
        public volatile boolean f36680h;

        /* renamed from: i */
        public volatile boolean f36681i;

        /* renamed from: j */
        public Throwable f36682j;

        public OnBackpressureBufferStrategySubscriber(Subscriber<? super T> subscriber, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy, long j) {
            this.f36673a = subscriber;
            this.f36674b = action;
            this.f36675c = backpressureOverflowStrategy;
            this.f36676d = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36679g, subscription)) {
                this.f36679g = subscription;
                this.f36673a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
            if (r10 != 0) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
            if (r14.f36680h == false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0055, code lost:
            m5366a((java.util.Deque) r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0058, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0059, code lost:
            r4 = r14.f36681i;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x005b, code lost:
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x005c, code lost:
            r5 = r0.isEmpty();
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0060, code lost:
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0061, code lost:
            if (r4 == false) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0063, code lost:
            r4 = r14.f36682j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0065, code lost:
            if (r4 == null) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0067, code lost:
            m5366a((java.util.Deque) r0);
            r1.mo290a(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x006d, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x006e, code lost:
            if (r5 == false) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0070, code lost:
            r1.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0073, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0079, code lost:
            if (r8 == 0) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x007b, code lost:
            io.reactivex.internal.util.BackpressureHelper.m4690c(r14.f36677e, r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0080, code lost:
            r3 = addAndGet(-r3);
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5365b() {
            /*
                r14 = this;
                int r0 = r14.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                java.util.Deque<T> r0 = r14.f36678f
                org.reactivestreams.Subscriber<? super T> r1 = r14.f36673a
                r2 = 1
                r3 = 1
            Ld:
                java.util.concurrent.atomic.AtomicLong r4 = r14.f36677e
                long r4 = r4.get()
                r6 = 0
                r8 = r6
            L16:
                int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r10 == 0) goto L4f
                boolean r11 = r14.f36680h
                if (r11 == 0) goto L22
                r14.m5366a(r0)
                return
            L22:
                boolean r11 = r14.f36681i
                monitor-enter(r0)
                java.lang.Object r12 = r0.poll()     // Catch: java.lang.Throwable -> L4c
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L4c
                if (r12 != 0) goto L2e
                r13 = 1
                goto L2f
            L2e:
                r13 = 0
            L2f:
                if (r11 == 0) goto L42
                java.lang.Throwable r11 = r14.f36682j
                if (r11 == 0) goto L3c
                r14.m5366a(r0)
                r1.mo290a(r11)
                return
            L3c:
                if (r13 == 0) goto L42
                r1.mo288c()
                return
            L42:
                if (r13 == 0) goto L45
                goto L4f
            L45:
                r1.mo291a(r12)
                r10 = 1
                long r8 = r8 + r10
                goto L16
            L4c:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L4c
                throw r1
            L4f:
                if (r10 != 0) goto L77
                boolean r4 = r14.f36680h
                if (r4 == 0) goto L59
                r14.m5366a(r0)
                return
            L59:
                boolean r4 = r14.f36681i
                monitor-enter(r0)
                boolean r5 = r0.isEmpty()     // Catch: java.lang.Throwable -> L74
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L74
                if (r4 == 0) goto L77
                java.lang.Throwable r4 = r14.f36682j
                if (r4 == 0) goto L6e
                r14.m5366a(r0)
                r1.mo290a(r4)
                return
            L6e:
                if (r5 == 0) goto L77
                r1.mo288c()
                return
            L74:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L74
                throw r1
            L77:
                int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r4 == 0) goto L80
                java.util.concurrent.atomic.AtomicLong r4 = r14.f36677e
                io.reactivex.internal.util.BackpressureHelper.m4690c(r4, r8)
            L80:
                int r3 = -r3
                int r3 = r14.addAndGet(r3)
                if (r3 != 0) goto Ld
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy.OnBackpressureBufferStrategySubscriber.m5365b():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36681i = true;
            m5365b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36680h = true;
            this.f36679g.cancel();
            if (getAndIncrement() == 0) {
                m5366a((Deque) this.f36678f);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36677e, j);
                m5365b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            boolean z;
            boolean z2;
            if (!this.f36681i) {
                Deque<T> deque = this.f36678f;
                synchronized (deque) {
                    z = false;
                    z2 = true;
                    if (deque.size() == this.f36676d) {
                        int i = C51611.f36672a[this.f36675c.ordinal()];
                        if (i == 1) {
                            deque.pollLast();
                            deque.offer(t);
                        } else if (i == 2) {
                            deque.poll();
                            deque.offer(t);
                        }
                        z = true;
                    } else {
                        deque.offer(t);
                    }
                    z2 = false;
                }
                if (z) {
                    Action action = this.f36674b;
                    if (action != null) {
                        try {
                            action.run();
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            this.f36679g.cancel();
                            mo290a(th);
                        }
                    }
                } else if (z2) {
                    this.f36679g.cancel();
                    mo290a((Throwable) new MissingBackpressureException());
                } else {
                    m5365b();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36681i) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36682j = th;
            this.f36681i = true;
            m5365b();
        }

        /* renamed from: a */
        public void m5366a(Deque<T> deque) {
            synchronized (deque) {
                deque.clear();
            }
        }
    }
}
