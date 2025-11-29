package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableBufferTimed<T, U extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final long f35984c;

    /* renamed from: d */
    public final long f35985d;

    /* renamed from: e */
    public final TimeUnit f35986e;

    /* renamed from: f */
    public final Scheduler f35987f;

    /* renamed from: g */
    public final Callable<U> f35988g;

    /* renamed from: h */
    public final int f35989h;

    /* renamed from: i */
    public final boolean f35990i;

    /* loaded from: classes2.dex */
    static final class BufferExactBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {

        /* renamed from: h */
        public final Callable<U> f35991h;

        /* renamed from: i */
        public final long f35992i;

        /* renamed from: j */
        public final TimeUnit f35993j;

        /* renamed from: k */
        public final int f35994k;

        /* renamed from: l */
        public final boolean f35995l;

        /* renamed from: m */
        public final Scheduler.Worker f35996m;

        /* renamed from: n */
        public U f35997n;

        /* renamed from: o */
        public Disposable f35998o;

        /* renamed from: p */
        public Subscription f35999p;

        /* renamed from: q */
        public long f36000q;

        /* renamed from: r */
        public long f36001r;

        public BufferExactBoundedSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, Scheduler.Worker worker) {
            super(subscriber, new MpscLinkedQueue());
            this.f35991h = callable;
            this.f35992i = j;
            this.f35993j = timeUnit;
            this.f35994k = i;
            this.f35995l = z;
            this.f35996m = worker;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo4637a(Subscriber subscriber, Object obj) {
            return m5513a((Subscriber<? super Subscriber>) subscriber, (Subscriber) ((Collection) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            U u;
            synchronized (this) {
                u = this.f35997n;
                this.f35997n = null;
            }
            this.f39768d.offer(u);
            this.f39770f = true;
            if (m4726f()) {
                QueueDrainHelper.m4630a((SimplePlainQueue) this.f39768d, (Subscriber) this.f39767c, false, (Disposable) this, (QueueDrain) this);
            }
            this.f35996m.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39769e) {
                this.f39769e = true;
                mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35996m.mo123d();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U call = this.f35991h.call();
                ObjectHelper.m5573a(call, "The supplied buffer is null");
                U u = call;
                synchronized (this) {
                    U u2 = this.f35997n;
                    if (u2 != null && this.f36000q == this.f36001r) {
                        this.f35997n = u;
                        m4727b(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                cancel();
                this.f39767c.mo290a(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35999p, subscription)) {
                this.f35999p = subscription;
                try {
                    U call = this.f35991h.call();
                    ObjectHelper.m5573a(call, "The supplied buffer is null");
                    this.f35997n = call;
                    this.f39767c.mo289a((Subscription) this);
                    Scheduler.Worker worker = this.f35996m;
                    long j = this.f35992i;
                    this.f35998o = worker.mo4779a(this, j, j, this.f35993j);
                    subscription.mo287c(Long.MAX_VALUE);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35996m.mo124a();
                    subscription.cancel();
                    EmptySubscription.m4718a(th, this.f39767c);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            synchronized (this) {
                U u = this.f35997n;
                if (u != null) {
                    u.add(t);
                    if (u.size() >= this.f35994k) {
                        this.f35997n = null;
                        this.f36000q++;
                        if (this.f35995l) {
                            this.f35998o.mo124a();
                        }
                        m4727b(u, false, this);
                        try {
                            U call = this.f35991h.call();
                            ObjectHelper.m5573a(call, "The supplied buffer is null");
                            U u2 = call;
                            synchronized (this) {
                                this.f35997n = u2;
                                this.f36001r++;
                            }
                            if (this.f35995l) {
                                Scheduler.Worker worker = this.f35996m;
                                long j = this.f35992i;
                                this.f35998o = worker.mo4779a(this, j, j, this.f35993j);
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            cancel();
                            this.f39767c.mo290a(th);
                        }
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            synchronized (this) {
                this.f35997n = null;
            }
            this.f39767c.mo290a(th);
            this.f35996m.mo124a();
        }

        /* renamed from: a */
        public boolean m5513a(Subscriber<? super U> subscriber, U u) {
            subscriber.mo291a((Subscriber<? super U>) u);
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            synchronized (this) {
                this.f35997n = null;
            }
            this.f35999p.cancel();
            this.f35996m.mo124a();
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferExactUnboundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {

        /* renamed from: h */
        public final Callable<U> f36002h;

        /* renamed from: i */
        public final long f36003i;

        /* renamed from: j */
        public final TimeUnit f36004j;

        /* renamed from: k */
        public final Scheduler f36005k;

        /* renamed from: l */
        public Subscription f36006l;

        /* renamed from: m */
        public U f36007m;

        /* renamed from: n */
        public final AtomicReference<Disposable> f36008n = new AtomicReference<>();

        public BufferExactUnboundedSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, new MpscLinkedQueue());
            this.f36002h = callable;
            this.f36003i = j;
            this.f36004j = timeUnit;
            this.f36005k = scheduler;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo4637a(Subscriber subscriber, Object obj) {
            return m5512a((Subscriber<? super Subscriber>) subscriber, (Subscriber) ((Collection) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            DisposableHelper.m5617a(this.f36008n);
            synchronized (this) {
                U u = this.f36007m;
                if (u != null) {
                    this.f36007m = null;
                    this.f39768d.offer(u);
                    this.f39770f = true;
                    if (m4726f()) {
                        QueueDrainHelper.m4630a((SimplePlainQueue) this.f39768d, (Subscriber) this.f39767c, false, (Disposable) null, (QueueDrain) this);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39769e = true;
            this.f36006l.cancel();
            DisposableHelper.m5617a(this.f36008n);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36008n.get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U call = this.f36002h.call();
                ObjectHelper.m5573a(call, "The supplied buffer is null");
                U u = call;
                synchronized (this) {
                    U u2 = this.f36007m;
                    if (u2 != null) {
                        this.f36007m = u;
                        m4729a(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                cancel();
                this.f39767c.mo290a(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36006l, subscription)) {
                this.f36006l = subscription;
                try {
                    U call = this.f36002h.call();
                    ObjectHelper.m5573a(call, "The supplied buffer is null");
                    this.f36007m = call;
                    this.f39767c.mo289a((Subscription) this);
                    if (!this.f39769e) {
                        subscription.mo287c(Long.MAX_VALUE);
                        Scheduler scheduler = this.f36005k;
                        long j = this.f36003i;
                        Disposable a = scheduler.mo4753a(this, j, j, this.f36004j);
                        if (!this.f36008n.compareAndSet(null, a)) {
                            a.mo124a();
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    EmptySubscription.m4718a(th, this.f39767c);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            synchronized (this) {
                U u = this.f36007m;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            DisposableHelper.m5617a(this.f36008n);
            synchronized (this) {
                this.f36007m = null;
            }
            this.f39767c.mo290a(th);
        }

        /* renamed from: a */
        public boolean m5512a(Subscriber<? super U> subscriber, U u) {
            this.f39767c.mo291a((Subscriber<? super V>) u);
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            cancel();
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferSkipBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable {

        /* renamed from: h */
        public final Callable<U> f36009h;

        /* renamed from: i */
        public final long f36010i;

        /* renamed from: j */
        public final long f36011j;

        /* renamed from: k */
        public final TimeUnit f36012k;

        /* renamed from: l */
        public final Scheduler.Worker f36013l;

        /* renamed from: m */
        public final List<U> f36014m = new LinkedList();

        /* renamed from: n */
        public Subscription f36015n;

        /* loaded from: classes2.dex */
        final class RemoveFromBuffer implements Runnable {

            /* renamed from: a */
            public final U f36016a;

            public RemoveFromBuffer(U u) {
                this.f36016a = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (BufferSkipBoundedSubscriber.this) {
                    BufferSkipBoundedSubscriber.this.f36014m.remove(this.f36016a);
                }
                BufferSkipBoundedSubscriber bufferSkipBoundedSubscriber = BufferSkipBoundedSubscriber.this;
                bufferSkipBoundedSubscriber.m4727b(this.f36016a, false, bufferSkipBoundedSubscriber.f36013l);
            }
        }

        public BufferSkipBoundedSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker) {
            super(subscriber, new MpscLinkedQueue());
            this.f36009h = callable;
            this.f36010i = j;
            this.f36011j = j2;
            this.f36012k = timeUnit;
            this.f36013l = worker;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo4637a(Subscriber subscriber, Object obj) {
            return m5510a((Subscriber<? super Subscriber>) subscriber, (Subscriber) ((Collection) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            ArrayList<Collection> arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f36014m);
                this.f36014m.clear();
            }
            for (Collection collection : arrayList) {
                this.f39768d.offer(collection);
            }
            this.f39770f = true;
            if (m4726f()) {
                QueueDrainHelper.m4630a((SimplePlainQueue) this.f39768d, (Subscriber) this.f39767c, false, (Disposable) this.f36013l, (QueueDrain) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39769e = true;
            this.f36015n.cancel();
            this.f36013l.mo124a();
            m5509h();
        }

        /* renamed from: h */
        public void m5509h() {
            synchronized (this) {
                this.f36014m.clear();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f39769e) {
                try {
                    U call = this.f36009h.call();
                    ObjectHelper.m5573a(call, "The supplied buffer is null");
                    U u = call;
                    synchronized (this) {
                        if (!this.f39769e) {
                            this.f36014m.add(u);
                            this.f36013l.mo4524a(new RemoveFromBuffer(u), this.f36010i, this.f36012k);
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    this.f39767c.mo290a(th);
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36015n, subscription)) {
                this.f36015n = subscription;
                try {
                    U call = this.f36009h.call();
                    ObjectHelper.m5573a(call, "The supplied buffer is null");
                    U u = call;
                    this.f36014m.add(u);
                    this.f39767c.mo289a((Subscription) this);
                    subscription.mo287c(Long.MAX_VALUE);
                    Scheduler.Worker worker = this.f36013l;
                    long j = this.f36011j;
                    worker.mo4779a(this, j, j, this.f36012k);
                    this.f36013l.mo4524a(new RemoveFromBuffer(u), this.f36010i, this.f36012k);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36013l.mo124a();
                    subscription.cancel();
                    EmptySubscription.m4718a(th, this.f39767c);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            synchronized (this) {
                for (U u : this.f36014m) {
                    u.add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39770f = true;
            this.f36013l.mo124a();
            m5509h();
            this.f39767c.mo290a(th);
        }

        /* renamed from: a */
        public boolean m5510a(Subscriber<? super U> subscriber, U u) {
            subscriber.mo291a((Subscriber<? super U>) u);
            return true;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        if (this.f35984c == this.f35985d && this.f35989h == Integer.MAX_VALUE) {
            this.f35855b.m5745a((FlowableSubscriber) new BufferExactUnboundedSubscriber(new SerializedSubscriber(subscriber), this.f35988g, this.f35984c, this.f35986e, this.f35987f));
            return;
        }
        Scheduler.Worker b = this.f35987f.mo4526b();
        if (this.f35984c == this.f35985d) {
            this.f35855b.m5745a((FlowableSubscriber) new BufferExactBoundedSubscriber(new SerializedSubscriber(subscriber), this.f35988g, this.f35984c, this.f35986e, this.f35989h, this.f35990i, b));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new BufferSkipBoundedSubscriber(new SerializedSubscriber(subscriber), this.f35988g, this.f35984c, this.f35985d, this.f35986e, b));
        }
    }
}
