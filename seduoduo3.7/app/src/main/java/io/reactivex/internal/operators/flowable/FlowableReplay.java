package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableReplay<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {

    /* renamed from: b */
    public static final Callable f36819b = new DefaultUnboundedFactory();

    /* renamed from: c */
    public final Flowable<T> f36820c;

    /* renamed from: d */
    public final AtomicReference<ReplaySubscriber<T>> f36821d;

    /* renamed from: e */
    public final Callable<? extends ReplayBuffer<T>> f36822e;

    /* renamed from: f */
    public final Publisher<T> f36823f;

    /* loaded from: classes2.dex */
    static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {

        /* renamed from: a */
        public Node f36824a;

        /* renamed from: b */
        public int f36825b;

        /* renamed from: c */
        public long f36826c;

        public BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.f36824a = node;
            set(node);
        }

        /* renamed from: a */
        public Object mo5325a(Object obj) {
            return obj;
        }

        /* renamed from: a */
        public final void m5336a(Node node) {
            this.f36824a.set(node);
            this.f36824a = node;
            this.f36825b++;
        }

        /* renamed from: b */
        public final void m5335b(Node node) {
            set(node);
        }

        /* renamed from: c */
        public Object mo5323c(Object obj) {
            return obj;
        }

        /* renamed from: c */
        public final void m5334c() {
            Node node = get().get();
            if (node != null) {
                this.f36825b--;
                m5335b(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        /* renamed from: d */
        public final void m5333d() {
            Node node = get();
            if (node.f36838a != null) {
                Node node2 = new Node(null, 0L);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: e */
        public final void mo5317e() {
            Object a = mo5325a(NotificationLite.m4654c());
            long j = this.f36826c + 1;
            this.f36826c = j;
            m5336a(new Node(a, j));
            mo5322g();
        }

        /* renamed from: f */
        public void mo5321f() {
        }

        /* renamed from: g */
        public void mo5322g() {
            m5333d();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: b */
        public final void mo5318b(T t) {
            NotificationLite.m4651e(t);
            Object a = mo5325a(t);
            long j = this.f36826c + 1;
            this.f36826c = j;
            m5336a(new Node(a, j));
            mo5321f();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: a */
        public final void mo5319a(Throwable th) {
            Object a = mo5325a(NotificationLite.m4659a(th));
            long j = this.f36826c + 1;
            this.f36826c = j;
            m5336a(new Node(a, j));
            mo5322g();
        }

        /* renamed from: b */
        public Node mo5324b() {
            return get();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: a */
        public final void mo5320a(InnerSubscription<T> innerSubscription) {
            Node node;
            synchronized (innerSubscription) {
                if (innerSubscription.f36833e) {
                    innerSubscription.f36834f = true;
                    return;
                }
                innerSubscription.f36833e = true;
                while (!innerSubscription.mo123d()) {
                    long j = innerSubscription.get();
                    boolean z = j == Long.MAX_VALUE;
                    Node node2 = (Node) innerSubscription.m5330b();
                    if (node2 == null) {
                        node2 = mo5324b();
                        innerSubscription.f36831c = node2;
                        BackpressureHelper.m4693a(innerSubscription.f36832d, node2.f36839b);
                    }
                    long j2 = 0;
                    while (j != 0 && (node = node2.get()) != null) {
                        Object c = mo5323c(node.f36838a);
                        try {
                            if (NotificationLite.m4660a(c, innerSubscription.f36830b)) {
                                innerSubscription.f36831c = null;
                                return;
                            }
                            j2++;
                            j--;
                            if (innerSubscription.mo123d()) {
                                innerSubscription.f36831c = null;
                                return;
                            }
                            node2 = node;
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            innerSubscription.f36831c = null;
                            innerSubscription.mo124a();
                            if (!NotificationLite.m4652d(c) && !NotificationLite.m4653c(c)) {
                                innerSubscription.f36830b.mo290a(th);
                                return;
                            }
                            return;
                        }
                    }
                    if (j2 != 0) {
                        innerSubscription.f36831c = node2;
                        if (!z) {
                            innerSubscription.m5331a(j2);
                        }
                    }
                    synchronized (innerSubscription) {
                        if (!innerSubscription.f36834f) {
                            innerSubscription.f36833e = false;
                            return;
                        }
                        innerSubscription.f36834f = false;
                    }
                }
                innerSubscription.f36831c = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ConnectableFlowableReplay<T> extends ConnectableFlowable<T> {

        /* renamed from: b */
        public final ConnectableFlowable<T> f36827b;

        /* renamed from: c */
        public final Flowable<T> f36828c;

        @Override // io.reactivex.flowables.ConnectableFlowable
        /* renamed from: a */
        public void mo5332a(Consumer<? super Disposable> consumer) {
            this.f36827b.mo5332a(consumer);
        }

        @Override // io.reactivex.Flowable
        /* renamed from: b */
        public void mo4536b(Subscriber<? super T> subscriber) {
            this.f36828c.mo292a(subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class DefaultUnboundedFactory implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InnerSubscription<T> extends AtomicLong implements Subscription, Disposable {

        /* renamed from: a */
        public final ReplaySubscriber<T> f36829a;

        /* renamed from: b */
        public final Subscriber<? super T> f36830b;

        /* renamed from: c */
        public Object f36831c;

        /* renamed from: d */
        public final AtomicLong f36832d = new AtomicLong();

        /* renamed from: e */
        public boolean f36833e;

        /* renamed from: f */
        public boolean f36834f;

        public InnerSubscription(ReplaySubscriber<T> replaySubscriber, Subscriber<? super T> subscriber) {
            this.f36829a = replaySubscriber;
            this.f36830b = subscriber;
        }

        /* renamed from: a */
        public long m5331a(long j) {
            return BackpressureHelper.m4689d(this, j);
        }

        /* renamed from: b */
        public <U> U m5330b() {
            return (U) this.f36831c;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && BackpressureHelper.m4691b(this, j) != Long.MIN_VALUE) {
                BackpressureHelper.m4693a(this.f36832d, j);
                this.f36829a.m5327b();
                this.f36829a.f36845c.mo5320a(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            mo124a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == Long.MIN_VALUE;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f36829a.m5326b(this);
                this.f36829a.m5327b();
                this.f36831c = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class MulticastFlowable<R, U> extends Flowable<R> {

        /* renamed from: b */
        public final Callable<? extends ConnectableFlowable<U>> f36835b;

        /* renamed from: c */
        public final Function<? super Flowable<U>, ? extends Publisher<R>> f36836c;

        /* loaded from: classes2.dex */
        final class DisposableConsumer implements Consumer<Disposable> {

            /* renamed from: a */
            public final SubscriberResourceWrapper<R> f36837a;

            public DisposableConsumer(SubscriberResourceWrapper<R> subscriberResourceWrapper) {
                this.f36837a = subscriberResourceWrapper;
            }

            /* renamed from: a */
            public void accept(Disposable disposable) {
                this.f36837a.m4722a(disposable);
            }
        }

        @Override // io.reactivex.Flowable
        /* renamed from: b */
        public void mo4536b(Subscriber<? super R> subscriber) {
            try {
                ConnectableFlowable<U> call = this.f36835b.call();
                ObjectHelper.m5573a(call, "The connectableFactory returned null");
                ConnectableFlowable<U> connectableFlowable = call;
                try {
                    Publisher<R> apply = this.f36836c.apply(connectableFlowable);
                    ObjectHelper.m5573a(apply, "The selector returned a null Publisher");
                    Publisher<R> publisher = apply;
                    SubscriberResourceWrapper subscriberResourceWrapper = new SubscriberResourceWrapper(subscriber);
                    publisher.mo292a(subscriberResourceWrapper);
                    connectableFlowable.mo5332a(new DisposableConsumer(subscriberResourceWrapper));
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    EmptySubscription.m4718a(th, subscriber);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                EmptySubscription.m4718a(th2, subscriber);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node extends AtomicReference<Node> {

        /* renamed from: a */
        public final Object f36838a;

        /* renamed from: b */
        public final long f36839b;

        public Node(Object obj, long j) {
            this.f36838a = obj;
            this.f36839b = j;
        }
    }

    /* loaded from: classes2.dex */
    interface ReplayBuffer<T> {
        /* renamed from: a */
        void mo5320a(InnerSubscription<T> innerSubscription);

        /* renamed from: a */
        void mo5319a(Throwable th);

        /* renamed from: b */
        void mo5318b(T t);

        /* renamed from: e */
        void mo5317e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {

        /* renamed from: a */
        public final int f36840a;

        public ReplayBufferTask(int i) {
            this.f36840a = i;
        }

        @Override // java.util.concurrent.Callable
        public ReplayBuffer<T> call() {
            return new SizeBoundReplayBuffer(this.f36840a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplayPublisher<T> implements Publisher<T> {

        /* renamed from: a */
        public final AtomicReference<ReplaySubscriber<T>> f36841a;

        /* renamed from: b */
        public final Callable<? extends ReplayBuffer<T>> f36842b;

        public ReplayPublisher(AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends ReplayBuffer<T>> callable) {
            this.f36841a = atomicReference;
            this.f36842b = callable;
        }

        @Override // org.reactivestreams.Publisher
        /* renamed from: a */
        public void mo292a(Subscriber<? super T> subscriber) {
            ReplaySubscriber<T> replaySubscriber;
            while (true) {
                replaySubscriber = this.f36841a.get();
                if (replaySubscriber != null) {
                    break;
                }
                try {
                    ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.f36842b.call());
                    if (this.f36841a.compareAndSet(null, replaySubscriber2)) {
                        replaySubscriber = replaySubscriber2;
                        break;
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    EmptySubscription.m4718a(th, subscriber);
                    return;
                }
            }
            InnerSubscription<T> innerSubscription = new InnerSubscription<>(replaySubscriber, subscriber);
            subscriber.mo289a((Subscription) innerSubscription);
            replaySubscriber.m5328a((InnerSubscription) innerSubscription);
            if (innerSubscription.mo123d()) {
                replaySubscriber.m5326b(innerSubscription);
                return;
            }
            replaySubscriber.m5327b();
            replaySubscriber.f36845c.mo5320a(innerSubscription);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ScheduledReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {

        /* renamed from: a */
        public final int f36852a;

        /* renamed from: b */
        public final long f36853b;

        /* renamed from: c */
        public final TimeUnit f36854c;

        /* renamed from: d */
        public final Scheduler f36855d;

        public ScheduledReplayBufferTask(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f36852a = i;
            this.f36853b = j;
            this.f36854c = timeUnit;
            this.f36855d = scheduler;
        }

        @Override // java.util.concurrent.Callable
        public ReplayBuffer<T> call() {
            return new SizeAndTimeBoundReplayBuffer(this.f36852a, this.f36853b, this.f36854c, this.f36855d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* renamed from: d */
        public final Scheduler f36856d;

        /* renamed from: e */
        public final long f36857e;

        /* renamed from: f */
        public final TimeUnit f36858f;

        /* renamed from: g */
        public final int f36859g;

        public SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f36856d = scheduler;
            this.f36859g = i;
            this.f36857e = j;
            this.f36858f = timeUnit;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* renamed from: a */
        public Object mo5325a(Object obj) {
            return new Timed(obj, this.f36856d.mo4527a(this.f36858f), this.f36858f);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* renamed from: b */
        public Node mo5324b() {
            Node node;
            long a = this.f36856d.mo4527a(this.f36858f) - this.f36857e;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                node2 = node3;
                node = node2;
                if (node2 != null) {
                    Timed timed = (Timed) node2.f36838a;
                    if (NotificationLite.m4653c(timed.m4520b()) || NotificationLite.m4652d(timed.m4520b()) || timed.m4521a() > a) {
                        break;
                    }
                    node3 = node2.get();
                } else {
                    break;
                }
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* renamed from: c */
        public Object mo5323c(Object obj) {
            return ((Timed) obj).m4520b();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* renamed from: f */
        public void mo5321f() {
            Node node;
            long a = this.f36856d.mo4527a(this.f36858f) - this.f36857e;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                node2 = node3;
                node = node2;
                if (node2 != null) {
                    int i2 = this.f36825b;
                    if (i2 <= this.f36859g) {
                        if (((Timed) node2.f36838a).m4521a() > a) {
                            break;
                        }
                        i++;
                        this.f36825b--;
                        node3 = node2.get();
                    } else {
                        i++;
                        this.f36825b = i2 - 1;
                        node3 = node2.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                m5335b(node);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
            m5335b(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
            return;
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo5322g() {
            /*
                r10 = this;
                io.reactivex.Scheduler r0 = r10.f36856d
                java.util.concurrent.TimeUnit r1 = r10.f36858f
                long r0 = r0.mo4527a(r1)
                long r2 = r10.f36857e
                long r0 = r0 - r2
                java.lang.Object r2 = r10.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r2 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r2
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r3 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r3
                r4 = 0
            L18:
                r9 = r3
                r3 = r2
                r2 = r9
                if (r2 == 0) goto L3c
                int r5 = r10.f36825b
                r6 = 1
                if (r5 <= r6) goto L3c
                java.lang.Object r5 = r2.f36838a
                io.reactivex.schedulers.Timed r5 = (io.reactivex.schedulers.Timed) r5
                long r7 = r5.m4521a()
                int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r5 > 0) goto L3c
                int r4 = r4 + 1
                int r3 = r10.f36825b
                int r3 = r3 - r6
                r10.f36825b = r3
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r3 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r3
                goto L18
            L3c:
                if (r4 == 0) goto L41
                r10.m5335b(r3)
            L41:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.SizeAndTimeBoundReplayBuffer.mo5322g():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* renamed from: d */
        public final int f36860d;

        public SizeBoundReplayBuffer(int i) {
            this.f36860d = i;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* renamed from: f */
        public void mo5321f() {
            if (this.f36825b > this.f36860d) {
                m5334c();
            }
        }
    }

    public FlowableReplay(Publisher<T> publisher, Flowable<T> flowable, AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends ReplayBuffer<T>> callable) {
        this.f36823f = publisher;
        this.f36820c = flowable;
        this.f36821d = atomicReference;
        this.f36822e = callable;
    }

    /* renamed from: a */
    public static <T> ConnectableFlowable<T> m5341a(Flowable<? extends T> flowable) {
        return m5337a(flowable, f36819b);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f36823f.mo292a(subscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public static final InnerSubscription[] f36843a = new InnerSubscription[0];

        /* renamed from: b */
        public static final InnerSubscription[] f36844b = new InnerSubscription[0];

        /* renamed from: c */
        public final ReplayBuffer<T> f36845c;

        /* renamed from: d */
        public boolean f36846d;

        /* renamed from: h */
        public long f36850h;

        /* renamed from: i */
        public long f36851i;

        /* renamed from: g */
        public final AtomicInteger f36849g = new AtomicInteger();

        /* renamed from: e */
        public final AtomicReference<InnerSubscription<T>[]> f36847e = new AtomicReference<>(f36843a);

        /* renamed from: f */
        public final AtomicBoolean f36848f = new AtomicBoolean();

        public ReplaySubscriber(ReplayBuffer<T> replayBuffer) {
            this.f36845c = replayBuffer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36847e.set(f36844b);
            SubscriptionHelper.m4709a(this);
        }

        /* renamed from: b */
        public void m5326b(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription<T>[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = this.f36847e.get();
                int length = innerSubscriptionArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerSubscriptionArr[i2].equals(innerSubscription)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerSubscriptionArr2 = f36843a;
                        } else {
                            InnerSubscription<T>[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                            System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i);
                            System.arraycopy(innerSubscriptionArr, i + 1, innerSubscriptionArr3, i, (length - i) - 1);
                            innerSubscriptionArr2 = innerSubscriptionArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f36847e.compareAndSet(innerSubscriptionArr, innerSubscriptionArr2));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36846d) {
                this.f36846d = true;
                this.f36845c.mo5317e();
                for (InnerSubscription<T> innerSubscription : this.f36847e.getAndSet(f36844b)) {
                    this.f36845c.mo5320a(innerSubscription);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36847e.get() == f36844b;
        }

        /* renamed from: a */
        public boolean m5328a(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription<T>[] innerSubscriptionArr2;
            if (innerSubscription != null) {
                do {
                    innerSubscriptionArr = this.f36847e.get();
                    if (innerSubscriptionArr == f36844b) {
                        return false;
                    }
                    int length = innerSubscriptionArr.length;
                    innerSubscriptionArr2 = new InnerSubscription[length + 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                    innerSubscriptionArr2[length] = innerSubscription;
                } while (!this.f36847e.compareAndSet(innerSubscriptionArr, innerSubscriptionArr2));
                return true;
            }
            throw new NullPointerException();
        }

        /* renamed from: b */
        public void m5327b() {
            if (this.f36849g.getAndIncrement() == 0) {
                int i = 1;
                while (!mo123d()) {
                    InnerSubscription<T>[] innerSubscriptionArr = this.f36847e.get();
                    long j = this.f36850h;
                    long j2 = j;
                    for (InnerSubscription<T> innerSubscription : innerSubscriptionArr) {
                        j2 = Math.max(j2, innerSubscription.f36832d.get());
                    }
                    long j3 = this.f36851i;
                    Subscription subscription = get();
                    long j4 = j2 - j;
                    if (j4 != 0) {
                        this.f36850h = j2;
                        if (subscription == null) {
                            long j5 = j3 + j4;
                            if (j5 < 0) {
                                j5 = Long.MAX_VALUE;
                            }
                            this.f36851i = j5;
                        } else if (j3 != 0) {
                            this.f36851i = 0L;
                            subscription.mo287c(j3 + j4);
                        } else {
                            subscription.mo287c(j4);
                        }
                    } else if (!(j3 == 0 || subscription == null)) {
                        this.f36851i = 0L;
                        subscription.mo287c(j3);
                    }
                    i = this.f36849g.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this, subscription)) {
                m5327b();
                for (InnerSubscription<T> innerSubscription : this.f36847e.get()) {
                    this.f36845c.mo5320a(innerSubscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36846d) {
                this.f36845c.mo5318b(t);
                for (InnerSubscription<T> innerSubscription : this.f36847e.get()) {
                    this.f36845c.mo5320a(innerSubscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f36846d) {
                this.f36846d = true;
                this.f36845c.mo5319a(th);
                for (InnerSubscription<T> innerSubscription : this.f36847e.getAndSet(f36844b)) {
                    this.f36845c.mo5320a(innerSubscription);
                }
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {

        /* renamed from: a */
        public volatile int f36861a;

        public UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: a */
        public void mo5319a(Throwable th) {
            add(NotificationLite.m4659a(th));
            this.f36861a++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: b */
        public void mo5318b(T t) {
            NotificationLite.m4651e(t);
            add(t);
            this.f36861a++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: e */
        public void mo5317e() {
            add(NotificationLite.m4654c());
            this.f36861a++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* renamed from: a */
        public void mo5320a(InnerSubscription<T> innerSubscription) {
            synchronized (innerSubscription) {
                if (innerSubscription.f36833e) {
                    innerSubscription.f36834f = true;
                    return;
                }
                innerSubscription.f36833e = true;
                Subscriber<? super T> subscriber = innerSubscription.f36830b;
                while (!innerSubscription.mo123d()) {
                    int i = this.f36861a;
                    Integer num = (Integer) innerSubscription.m5330b();
                    int intValue = num != null ? num.intValue() : 0;
                    long j = innerSubscription.get();
                    long j2 = j;
                    long j3 = 0;
                    while (j2 != 0 && intValue < i) {
                        Object obj = get(intValue);
                        try {
                            if (!NotificationLite.m4660a(obj, subscriber) && !innerSubscription.mo123d()) {
                                intValue++;
                                j2--;
                                j3++;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            innerSubscription.mo124a();
                            if (!NotificationLite.m4652d(obj) && !NotificationLite.m4653c(obj)) {
                                subscriber.mo290a(th);
                                return;
                            }
                            return;
                        }
                    }
                    if (j3 != 0) {
                        innerSubscription.f36831c = Integer.valueOf(intValue);
                        if (j != Long.MAX_VALUE) {
                            innerSubscription.m5331a(j3);
                        }
                    }
                    synchronized (innerSubscription) {
                        if (!innerSubscription.f36834f) {
                            innerSubscription.f36833e = false;
                            return;
                        }
                        innerSubscription.f36834f = false;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static <T> ConnectableFlowable<T> m5340a(Flowable<T> flowable, int i) {
        if (i == Integer.MAX_VALUE) {
            return m5341a((Flowable) flowable);
        }
        return m5337a(flowable, new ReplayBufferTask(i));
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    /* renamed from: b */
    public void mo4982b(Disposable disposable) {
        this.f36821d.compareAndSet((ReplaySubscriber) disposable, null);
    }

    /* renamed from: a */
    public static <T> ConnectableFlowable<T> m5339a(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return m5338a(flowable, j, timeUnit, scheduler, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static <T> ConnectableFlowable<T> m5338a(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return m5337a(flowable, new ScheduledReplayBufferTask(i, j, timeUnit, scheduler));
    }

    /* renamed from: a */
    public static <T> ConnectableFlowable<T> m5337a(Flowable<T> flowable, Callable<? extends ReplayBuffer<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.m4593a((ConnectableFlowable) new FlowableReplay(new ReplayPublisher(atomicReference, callable), flowable, atomicReference, callable));
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    /* renamed from: a */
    public void mo5332a(Consumer<? super Disposable> consumer) {
        ReplaySubscriber<T> replaySubscriber;
        while (true) {
            replaySubscriber = this.f36821d.get();
            if (replaySubscriber != null && !replaySubscriber.mo123d()) {
                break;
            }
            try {
                ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.f36822e.call());
                if (this.f36821d.compareAndSet(replaySubscriber, replaySubscriber2)) {
                    replaySubscriber = replaySubscriber2;
                    break;
                }
            } finally {
                Exceptions.m5628b(th);
                RuntimeException b = ExceptionHelper.m4673b(th);
            }
        }
        boolean z = !replaySubscriber.f36848f.get() && replaySubscriber.f36848f.compareAndSet(false, true);
        try {
            consumer.accept(replaySubscriber);
            if (z) {
                this.f36820c.m5745a((FlowableSubscriber) replaySubscriber);
            }
        } catch (Throwable th) {
            if (z) {
                replaySubscriber.f36848f.compareAndSet(true, false);
            }
            throw ExceptionHelper.m4673b(th);
        }
    }
}
