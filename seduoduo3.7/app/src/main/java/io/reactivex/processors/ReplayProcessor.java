package io.reactivex.processors;

import io.reactivex.Scheduler;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ReplayProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public static final Object[] f39958b = new Object[0];

    /* renamed from: c */
    public static final ReplaySubscription[] f39959c = new ReplaySubscription[0];

    /* renamed from: d */
    public static final ReplaySubscription[] f39960d = new ReplaySubscription[0];

    /* renamed from: e */
    public final ReplayBuffer<T> f39961e;

    /* renamed from: f */
    public boolean f39962f;

    /* renamed from: g */
    public final AtomicReference<ReplaySubscription<T>[]> f39963g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node<T> extends AtomicReference<Node<T>> {

        /* renamed from: a */
        public final T f39964a;

        public Node(T t) {
            this.f39964a = t;
        }
    }

    /* loaded from: classes2.dex */
    interface ReplayBuffer<T> {
        /* renamed from: a */
        void mo4544a(ReplaySubscription<T> replaySubscription);

        /* renamed from: a */
        void mo4543a(Throwable th);

        /* renamed from: b */
        void mo4542b(T t);

        /* renamed from: e */
        void mo4541e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39965a;

        /* renamed from: b */
        public final ReplayProcessor<T> f39966b;

        /* renamed from: c */
        public Object f39967c;

        /* renamed from: d */
        public final AtomicLong f39968d = new AtomicLong();

        /* renamed from: e */
        public volatile boolean f39969e;

        /* renamed from: f */
        public long f39970f;

        public ReplaySubscription(Subscriber<? super T> subscriber, ReplayProcessor<T> replayProcessor) {
            this.f39965a = subscriber;
            this.f39966b = replayProcessor;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f39968d, j);
                this.f39966b.f39961e.mo4544a(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39969e) {
                this.f39969e = true;
                this.f39966b.m4550b(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {

        /* renamed from: a */
        public final T f39986a;

        /* renamed from: b */
        public final long f39987b;

        public TimedNode(T t, long j) {
            this.f39986a = t;
            this.f39987b = j;
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (this.f39962f) {
            subscription.cancel();
        } else {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        ReplaySubscription<T> replaySubscription = new ReplaySubscription<>(subscriber, this);
        subscriber.mo289a((Subscription) replaySubscription);
        if (!m4551a((ReplaySubscription) replaySubscription) || !replaySubscription.f39969e) {
            this.f39961e.mo4544a(replaySubscription);
        } else {
            m4550b(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39962f) {
            this.f39962f = true;
            ReplayBuffer<T> replayBuffer = this.f39961e;
            replayBuffer.mo4541e();
            for (ReplaySubscription<T> replaySubscription : this.f39963g.getAndSet(f39960d)) {
                replayBuffer.mo4544a(replaySubscription);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T> {

        /* renamed from: a */
        public final List<T> f39988a;

        /* renamed from: b */
        public Throwable f39989b;

        /* renamed from: c */
        public volatile boolean f39990c;

        /* renamed from: d */
        public volatile int f39991d;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: a */
        public void mo4543a(Throwable th) {
            this.f39989b = th;
            this.f39990c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: b */
        public void mo4542b(T t) {
            this.f39988a.add(t);
            this.f39991d++;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: e */
        public void mo4541e() {
            this.f39990c = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
            if (r10 != 0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
            if (r14.f39969e == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
            r14.f39967c = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
            r7 = r13.f39990c;
            r8 = r13.f39991d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
            if (r7 == false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
            if (r3 != r8) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
            r14.f39967c = null;
            r14.f39969e = true;
            r14 = r13.f39989b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0072, code lost:
            if (r14 != null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
            r1.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
            r1.mo290a(r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
            r14.f39967c = java.lang.Integer.valueOf(r3);
            r14.f39970f = r4;
            r6 = r14.addAndGet(-r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
            return;
         */
        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo4544a(io.reactivex.processors.ReplayProcessor.ReplaySubscription<T> r14) {
            /*
                r13 = this;
                int r0 = r14.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                java.util.List<T> r0 = r13.f39988a
                org.reactivestreams.Subscriber<? super T> r1 = r14.f39965a
                java.lang.Object r2 = r14.f39967c
                java.lang.Integer r2 = (java.lang.Integer) r2
                r3 = 0
                if (r2 == 0) goto L17
                int r3 = r2.intValue()
                goto L1d
            L17:
                java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
                r14.f39967c = r2
            L1d:
                long r4 = r14.f39970f
                r2 = 1
                r6 = 1
            L21:
                java.util.concurrent.atomic.AtomicLong r7 = r14.f39968d
                long r7 = r7.get()
            L27:
                r9 = 0
                int r10 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r10 == 0) goto L5b
                boolean r11 = r14.f39969e
                if (r11 == 0) goto L33
                r14.f39967c = r9
                return
            L33:
                boolean r11 = r13.f39990c
                int r12 = r13.f39991d
                if (r11 == 0) goto L4b
                if (r3 != r12) goto L4b
                r14.f39967c = r9
                r14.f39969e = r2
                java.lang.Throwable r14 = r13.f39989b
                if (r14 != 0) goto L47
                r1.mo288c()
                goto L4a
            L47:
                r1.mo290a(r14)
            L4a:
                return
            L4b:
                if (r3 != r12) goto L4e
                goto L5b
            L4e:
                java.lang.Object r9 = r0.get(r3)
                r1.mo291a(r9)
                int r3 = r3 + 1
                r9 = 1
                long r4 = r4 + r9
                goto L27
            L5b:
                if (r10 != 0) goto L7c
                boolean r7 = r14.f39969e
                if (r7 == 0) goto L64
                r14.f39967c = r9
                return
            L64:
                boolean r7 = r13.f39990c
                int r8 = r13.f39991d
                if (r7 == 0) goto L7c
                if (r3 != r8) goto L7c
                r14.f39967c = r9
                r14.f39969e = r2
                java.lang.Throwable r14 = r13.f39989b
                if (r14 != 0) goto L78
                r1.mo288c()
                goto L7b
            L78:
                r1.mo290a(r14)
            L7b:
                return
            L7c:
                java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
                r14.f39967c = r7
                r14.f39970f = r4
                int r6 = -r6
                int r6 = r14.addAndGet(r6)
                if (r6 != 0) goto L21
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.ReplayProcessor.UnboundedReplayBuffer.mo4544a(io.reactivex.processors.ReplayProcessor$ReplaySubscription):void");
        }
    }

    /* loaded from: classes2.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T> {

        /* renamed from: a */
        public final int f39971a;

        /* renamed from: b */
        public final long f39972b;

        /* renamed from: c */
        public final TimeUnit f39973c;

        /* renamed from: d */
        public final Scheduler f39974d;

        /* renamed from: e */
        public int f39975e;

        /* renamed from: f */
        public volatile TimedNode<T> f39976f;

        /* renamed from: g */
        public TimedNode<T> f39977g;

        /* renamed from: h */
        public Throwable f39978h;

        /* renamed from: i */
        public volatile boolean f39979i;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: a */
        public void mo4543a(Throwable th) {
            m4547c();
            this.f39978h = th;
            this.f39979i = true;
        }

        /* renamed from: b */
        public void m4548b() {
            int i = this.f39975e;
            if (i > this.f39971a) {
                this.f39975e = i - 1;
                this.f39976f = this.f39976f.get();
            }
            long a = this.f39974d.mo4527a(this.f39973c) - this.f39972b;
            TimedNode<T> timedNode = this.f39976f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f39976f = timedNode;
                    return;
                } else if (timedNode2.f39987b > a) {
                    this.f39976f = timedNode;
                    return;
                } else {
                    timedNode = timedNode2;
                }
            }
        }

        /* renamed from: c */
        public void m4547c() {
            long a = this.f39974d.mo4527a(this.f39973c) - this.f39972b;
            TimedNode<T> timedNode = this.f39976f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    if (timedNode.f39986a != null) {
                        this.f39976f = new TimedNode<>(null, 0L);
                        return;
                    } else {
                        this.f39976f = timedNode;
                        return;
                    }
                } else if (timedNode2.f39987b <= a) {
                    timedNode = timedNode2;
                } else if (timedNode.f39986a != null) {
                    TimedNode<T> timedNode3 = new TimedNode<>(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.f39976f = timedNode3;
                    return;
                } else {
                    this.f39976f = timedNode;
                    return;
                }
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: e */
        public void mo4541e() {
            m4547c();
            this.f39979i = true;
        }

        /* renamed from: a */
        public TimedNode<T> m4549a() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f39976f;
            long a = this.f39974d.mo4527a(this.f39973c) - this.f39972b;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                timedNode2 = timedNode3;
                timedNode = timedNode2;
                if (timedNode2 == null || timedNode2.f39987b > a) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: a */
        public void mo4544a(ReplaySubscription<T> replaySubscription) {
            int i;
            if (replaySubscription.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = replaySubscription.f39965a;
                TimedNode<T> timedNode = (TimedNode) replaySubscription.f39967c;
                if (timedNode == null) {
                    timedNode = m4549a();
                }
                long j = replaySubscription.f39970f;
                int i2 = 1;
                do {
                    long j2 = replaySubscription.f39968d.get();
                    while (true) {
                        i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                        if (i == 0) {
                            break;
                        } else if (replaySubscription.f39969e) {
                            replaySubscription.f39967c = null;
                            return;
                        } else {
                            boolean z = this.f39979i;
                            TimedNode<T> timedNode2 = timedNode.get();
                            boolean z2 = timedNode2 == null;
                            if (z && z2) {
                                replaySubscription.f39967c = null;
                                replaySubscription.f39969e = true;
                                Throwable th = this.f39978h;
                                if (th == null) {
                                    subscriber.mo288c();
                                    return;
                                } else {
                                    subscriber.mo290a(th);
                                    return;
                                }
                            } else if (z2) {
                                break;
                            } else {
                                subscriber.mo291a((Subscriber<? super T>) ((T) timedNode2.f39986a));
                                j++;
                                timedNode = timedNode2;
                            }
                        }
                    }
                    if (i == 0) {
                        if (replaySubscription.f39969e) {
                            replaySubscription.f39967c = null;
                            return;
                        } else if (this.f39979i && timedNode.get() == null) {
                            replaySubscription.f39967c = null;
                            replaySubscription.f39969e = true;
                            Throwable th2 = this.f39978h;
                            if (th2 == null) {
                                subscriber.mo288c();
                                return;
                            } else {
                                subscriber.mo290a(th2);
                                return;
                            }
                        }
                    }
                    replaySubscription.f39967c = timedNode;
                    replaySubscription.f39970f = j;
                    i2 = replaySubscription.addAndGet(-i2);
                } while (i2 != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: b */
        public void mo4542b(T t) {
            TimedNode<T> timedNode = new TimedNode<>(t, this.f39974d.mo4527a(this.f39973c));
            TimedNode<T> timedNode2 = this.f39977g;
            this.f39977g = timedNode;
            this.f39975e++;
            timedNode2.set(timedNode);
            m4548b();
        }
    }

    /* loaded from: classes2.dex */
    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T> {

        /* renamed from: a */
        public final int f39980a;

        /* renamed from: b */
        public int f39981b;

        /* renamed from: c */
        public volatile Node<T> f39982c;

        /* renamed from: d */
        public Node<T> f39983d;

        /* renamed from: e */
        public Throwable f39984e;

        /* renamed from: f */
        public volatile boolean f39985f;

        /* renamed from: a */
        public void m4546a() {
            int i = this.f39981b;
            if (i > this.f39980a) {
                this.f39981b = i - 1;
                this.f39982c = this.f39982c.get();
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: b */
        public void mo4542b(T t) {
            Node<T> node = new Node<>(t);
            Node<T> node2 = this.f39983d;
            this.f39983d = node;
            this.f39981b++;
            node2.set(node);
            m4546a();
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: e */
        public void mo4541e() {
            m4545b();
            this.f39985f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: a */
        public void mo4543a(Throwable th) {
            this.f39984e = th;
            m4545b();
            this.f39985f = true;
        }

        /* renamed from: b */
        public void m4545b() {
            if (this.f39982c.f39964a != null) {
                Node<T> node = new Node<>(null);
                node.lazySet(this.f39982c.get());
                this.f39982c = node;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        /* renamed from: a */
        public void mo4544a(ReplaySubscription<T> replaySubscription) {
            int i;
            if (replaySubscription.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = replaySubscription.f39965a;
                Node<T> node = (Node) replaySubscription.f39967c;
                if (node == null) {
                    node = this.f39982c;
                }
                long j = replaySubscription.f39970f;
                int i2 = 1;
                do {
                    long j2 = replaySubscription.f39968d.get();
                    while (true) {
                        i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                        if (i == 0) {
                            break;
                        } else if (replaySubscription.f39969e) {
                            replaySubscription.f39967c = null;
                            return;
                        } else {
                            boolean z = this.f39985f;
                            Node<T> node2 = node.get();
                            boolean z2 = node2 == null;
                            if (z && z2) {
                                replaySubscription.f39967c = null;
                                replaySubscription.f39969e = true;
                                Throwable th = this.f39984e;
                                if (th == null) {
                                    subscriber.mo288c();
                                    return;
                                } else {
                                    subscriber.mo290a(th);
                                    return;
                                }
                            } else if (z2) {
                                break;
                            } else {
                                subscriber.mo291a((Subscriber<? super T>) ((T) node2.f39964a));
                                j++;
                                node = node2;
                            }
                        }
                    }
                    if (i == 0) {
                        if (replaySubscription.f39969e) {
                            replaySubscription.f39967c = null;
                            return;
                        } else if (this.f39985f && node.get() == null) {
                            replaySubscription.f39967c = null;
                            replaySubscription.f39969e = true;
                            Throwable th2 = this.f39984e;
                            if (th2 == null) {
                                subscriber.mo288c();
                                return;
                            } else {
                                subscriber.mo290a(th2);
                                return;
                            }
                        }
                    }
                    replaySubscription.f39967c = node;
                    replaySubscription.f39970f = j;
                    i2 = replaySubscription.addAndGet(-i2);
                } while (i2 != 0);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f39962f) {
            ReplayBuffer<T> replayBuffer = this.f39961e;
            replayBuffer.mo4542b(t);
            for (ReplaySubscription<T> replaySubscription : this.f39963g.get()) {
                replayBuffer.mo4544a(replaySubscription);
            }
        }
    }

    /* renamed from: b */
    public void m4550b(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription<T>[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.f39963g.get();
            if (replaySubscriptionArr != f39960d && replaySubscriptionArr != f39959c) {
                int length = replaySubscriptionArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (replaySubscriptionArr[i2] == replaySubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        replaySubscriptionArr2 = f39959c;
                    } else {
                        ReplaySubscription<T>[] replaySubscriptionArr3 = new ReplaySubscription[length - 1];
                        System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i);
                        System.arraycopy(replaySubscriptionArr, i + 1, replaySubscriptionArr3, i, (length - i) - 1);
                        replaySubscriptionArr2 = replaySubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f39963g.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f39962f) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39962f = true;
        ReplayBuffer<T> replayBuffer = this.f39961e;
        replayBuffer.mo4543a(th);
        for (ReplaySubscription<T> replaySubscription : this.f39963g.getAndSet(f39960d)) {
            replayBuffer.mo4544a(replaySubscription);
        }
    }

    /* renamed from: a */
    public boolean m4551a(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription<T>[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.f39963g.get();
            if (replaySubscriptionArr == f39960d) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replaySubscriptionArr2 = new ReplaySubscription[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
        } while (!this.f39963g.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
        return true;
    }
}
