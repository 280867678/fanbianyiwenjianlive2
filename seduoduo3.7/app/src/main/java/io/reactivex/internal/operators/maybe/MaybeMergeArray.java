package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeMergeArray<T> extends Flowable<T> {

    /* renamed from: b */
    public final MaybeSource<? extends T>[] f37575b;

    /* loaded from: classes2.dex */
    static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements SimpleQueueWithConsumerIndex<T> {

        /* renamed from: a */
        public int f37576a;

        /* renamed from: b */
        public final AtomicInteger f37577b = new AtomicInteger();

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* renamed from: e */
        public void mo5216e() {
            poll();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* renamed from: h */
        public int mo5215h() {
            return this.f37576a;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* renamed from: i */
        public int mo5214i() {
            return this.f37577b.get();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(T t) {
            this.f37577b.getAndIncrement();
            return super.offer(t);
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() {
            T t = (T) super.poll();
            if (t != null) {
                this.f37576a++;
            }
            return t;
        }
    }

    /* loaded from: classes2.dex */
    static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements MaybeObserver<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f37578a;

        /* renamed from: d */
        public final SimpleQueueWithConsumerIndex<Object> f37581d;

        /* renamed from: f */
        public final int f37583f;

        /* renamed from: g */
        public volatile boolean f37584g;

        /* renamed from: h */
        public boolean f37585h;

        /* renamed from: i */
        public long f37586i;

        /* renamed from: b */
        public final CompositeDisposable f37579b = new CompositeDisposable();

        /* renamed from: c */
        public final AtomicLong f37580c = new AtomicLong();

        /* renamed from: e */
        public final AtomicThrowable f37582e = new AtomicThrowable();

        public MergeMaybeObserver(Subscriber<? super T> subscriber, int i, SimpleQueueWithConsumerIndex<Object> simpleQueueWithConsumerIndex) {
            this.f37578a = subscriber;
            this.f37583f = i;
            this.f37581d = simpleQueueWithConsumerIndex;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f37585h = true;
            return 2;
        }

        /* renamed from: b */
        public void m5220b() {
            if (getAndIncrement() == 0) {
                if (this.f37585h) {
                    m5219d();
                } else {
                    m5218e();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37580c, j);
                m5220b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f37584g) {
                this.f37584g = true;
                this.f37579b.mo124a();
                if (getAndIncrement() == 0) {
                    this.f37581d.clear();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f37581d.clear();
        }

        /* renamed from: d */
        public void m5219d() {
            Subscriber<? super T> subscriber = this.f37578a;
            SimpleQueueWithConsumerIndex<Object> simpleQueueWithConsumerIndex = this.f37581d;
            int i = 1;
            while (!this.f37584g) {
                Throwable th = this.f37582e.get();
                if (th != null) {
                    simpleQueueWithConsumerIndex.clear();
                    subscriber.mo290a(th);
                    return;
                }
                boolean z = simpleQueueWithConsumerIndex.mo5214i() == this.f37583f;
                if (!simpleQueueWithConsumerIndex.isEmpty()) {
                    subscriber.mo291a((Subscriber<? super T>) null);
                }
                if (z) {
                    subscriber.mo288c();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
            simpleQueueWithConsumerIndex.clear();
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
            if (r7 != 0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
            if (r10.f37582e.get() == null) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
            r1.clear();
            r0.mo290a(r10.f37582e.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
            if (r1.peek() != io.reactivex.internal.util.NotificationLite.COMPLETE) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
            r1.mo5216e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
            if (r1.mo5215h() != r10.f37583f) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
            r0.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
            r10.f37586i = r2;
            r4 = addAndGet(-r4);
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5218e() {
            /*
                r10 = this;
                org.reactivestreams.Subscriber<? super T> r0 = r10.f37578a
                io.reactivex.internal.operators.maybe.MaybeMergeArray$SimpleQueueWithConsumerIndex<java.lang.Object> r1 = r10.f37581d
                long r2 = r10.f37586i
                r4 = 1
            L7:
                java.util.concurrent.atomic.AtomicLong r5 = r10.f37580c
                long r5 = r5.get()
            Ld:
                int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r7 == 0) goto L4e
                boolean r8 = r10.f37584g
                if (r8 == 0) goto L19
                r1.clear()
                return
            L19:
                io.reactivex.internal.util.AtomicThrowable r8 = r10.f37582e
                java.lang.Object r8 = r8.get()
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                if (r8 == 0) goto L30
                r1.clear()
                io.reactivex.internal.util.AtomicThrowable r1 = r10.f37582e
                java.lang.Throwable r1 = r1.m4695b()
                r0.mo290a(r1)
                return
            L30:
                int r8 = r1.mo5215h()
                int r9 = r10.f37583f
                if (r8 != r9) goto L3c
                r0.mo288c()
                return
            L3c:
                java.lang.Object r8 = r1.poll()
                if (r8 != 0) goto L43
                goto L4e
            L43:
                io.reactivex.internal.util.NotificationLite r7 = io.reactivex.internal.util.NotificationLite.COMPLETE
                if (r8 == r7) goto Ld
                r0.mo291a(r8)
                r7 = 1
                long r2 = r2 + r7
                goto Ld
            L4e:
                if (r7 != 0) goto L7f
                io.reactivex.internal.util.AtomicThrowable r5 = r10.f37582e
                java.lang.Object r5 = r5.get()
                java.lang.Throwable r5 = (java.lang.Throwable) r5
                if (r5 == 0) goto L67
                r1.clear()
                io.reactivex.internal.util.AtomicThrowable r1 = r10.f37582e
                java.lang.Throwable r1 = r1.m4695b()
                r0.mo290a(r1)
                return
            L67:
                java.lang.Object r5 = r1.peek()
                io.reactivex.internal.util.NotificationLite r6 = io.reactivex.internal.util.NotificationLite.COMPLETE
                if (r5 != r6) goto L73
                r1.mo5216e()
                goto L67
            L73:
                int r5 = r1.mo5215h()
                int r6 = r10.f37583f
                if (r5 != r6) goto L7f
                r0.mo288c()
                return
            L7f:
                r10.f37586i = r2
                int r4 = -r4
                int r4 = r10.addAndGet(r4)
                if (r4 != 0) goto L7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybeMergeArray.MergeMaybeObserver.m5218e():void");
        }

        /* renamed from: f */
        public boolean m5217f() {
            return this.f37584g;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f37581d.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T t;
            do {
                t = (T) this.f37581d.poll();
            } while (t == NotificationLite.COMPLETE);
            return t;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            this.f37579b.mo5602b(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            if (this.f37582e.m4696a(th)) {
                this.f37579b.mo124a();
                this.f37581d.offer(NotificationLite.COMPLETE);
                m5220b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37581d.offer(t);
            m5220b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37581d.offer(NotificationLite.COMPLETE);
            m5220b();
        }
    }

    /* loaded from: classes2.dex */
    static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements SimpleQueueWithConsumerIndex<T> {

        /* renamed from: a */
        public final AtomicInteger f37587a = new AtomicInteger();

        /* renamed from: b */
        public int f37588b;

        public MpscFillOnceSimpleQueue(int i) {
            super(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* renamed from: e */
        public void mo5216e() {
            int i = this.f37588b;
            lazySet(i, null);
            this.f37588b = i + 1;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* renamed from: h */
        public int mo5215h() {
            return this.f37588b;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* renamed from: i */
        public int mo5214i() {
            return this.f37587a.get();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f37588b == mo5214i();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(T t) {
            ObjectHelper.m5573a((Object) t, "value is null");
            int andIncrement = this.f37587a.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t);
            return true;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public T peek() {
            int i = this.f37588b;
            if (i == length()) {
                return null;
            }
            return get(i);
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, java.util.Queue, io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() {
            int i = this.f37588b;
            if (i == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.f37587a;
            do {
                T t = get(i);
                if (t != null) {
                    this.f37588b = i + 1;
                    lazySet(i, null);
                    return t;
                }
            } while (atomicInteger.get() != i);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface SimpleQueueWithConsumerIndex<T> extends SimpleQueue<T> {
        /* renamed from: e */
        void mo5216e();

        /* renamed from: h */
        int mo5215h();

        /* renamed from: i */
        int mo5214i();

        T peek();

        @Override // java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        T poll();
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SimpleQueueWithConsumerIndex simpleQueueWithConsumerIndex;
        MaybeSource[] maybeSourceArr = this.f37575b;
        int length = maybeSourceArr.length;
        if (length <= Flowable.m5733e()) {
            simpleQueueWithConsumerIndex = new MpscFillOnceSimpleQueue(length);
        } else {
            simpleQueueWithConsumerIndex = new ClqSimpleQueue();
        }
        MergeMaybeObserver mergeMaybeObserver = new MergeMaybeObserver(subscriber, length, simpleQueueWithConsumerIndex);
        subscriber.mo289a((Subscription) mergeMaybeObserver);
        AtomicThrowable atomicThrowable = mergeMaybeObserver.f37582e;
        for (MaybeSource maybeSource : maybeSourceArr) {
            if (!mergeMaybeObserver.m5217f() && atomicThrowable.get() == null) {
                maybeSource.mo5723a(mergeMaybeObserver);
            } else {
                return;
            }
        }
    }
}
