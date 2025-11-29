package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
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
public final class FlowableCreate<T> extends Flowable<T> {

    /* renamed from: b */
    public final FlowableOnSubscribe<T> f36150b;

    /* renamed from: c */
    public final BackpressureStrategy f36151c;

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableCreate$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C51601 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36152a = new int[BackpressureStrategy.values().length];

        static {
            try {
                f36152a[BackpressureStrategy.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36152a[BackpressureStrategy.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36152a[BackpressureStrategy.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36152a[BackpressureStrategy.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36153a;

        /* renamed from: b */
        public final SequentialDisposable f36154b = new SequentialDisposable();

        public BaseEmitter(Subscriber<? super T> subscriber) {
            this.f36153a = subscriber;
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public final void mo5049a(Throwable th) {
            if (!mo5483c(th)) {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* renamed from: b */
        public void m5486b() {
            if (!isCancelled()) {
                try {
                    this.f36153a.mo288c();
                } finally {
                    this.f36154b.mo124a();
                }
            }
        }

        @Override // io.reactivex.Emitter
        /* renamed from: c */
        public void mo5085c() {
            m5486b();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f36154b.mo124a();
            mo5481e();
        }

        /* renamed from: d */
        public void mo5482d() {
        }

        /* renamed from: e */
        public void mo5481e() {
        }

        @Override // io.reactivex.FlowableEmitter
        public final boolean isCancelled() {
            return this.f36154b.mo123d();
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        /* renamed from: c */
        public boolean mo5483c(Throwable th) {
            return m5485b(th);
        }

        @Override // io.reactivex.FlowableEmitter
        /* renamed from: a */
        public final void mo5478a(Disposable disposable) {
            this.f36154b.m5599b(disposable);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this, j);
                mo5482d();
            }
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: b */
        public boolean m5485b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isCancelled()) {
                return false;
            }
            try {
                this.f36153a.mo290a(th);
                this.f36154b.mo124a();
                return true;
            } catch (Throwable th2) {
                this.f36154b.mo124a();
                throw th2;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        public DropAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        /* renamed from: f */
        public void mo5479f() {
        }
    }

    /* loaded from: classes2.dex */
    static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        public ErrorAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        /* renamed from: f */
        public void mo5479f() {
            mo5049a((Throwable) new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    /* loaded from: classes2.dex */
    static final class MissingEmitter<T> extends BaseEmitter<T> {
        public MissingEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5088a(T t) {
            long j;
            if (!isCancelled()) {
                if (t != null) {
                    this.f36153a.mo291a((Subscriber<? super T>) t);
                    do {
                        j = get();
                        if (j == 0) {
                            return;
                        }
                    } while (!compareAndSet(j, j - 1));
                    return;
                }
                mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
        }
    }

    /* loaded from: classes2.dex */
    static abstract class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
        public NoOverflowBaseAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public final void mo5088a(T t) {
            if (!isCancelled()) {
                if (t == null) {
                    mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else if (get() != 0) {
                    this.f36153a.mo291a((Subscriber<? super T>) t);
                    BackpressureHelper.m4690c(this, 1L);
                } else {
                    mo5479f();
                }
            }
        }

        /* renamed from: f */
        public abstract void mo5479f();
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        BaseEmitter baseEmitter;
        int i = C51601.f36152a[this.f36151c.ordinal()];
        if (i == 1) {
            baseEmitter = new MissingEmitter(subscriber);
        } else if (i == 2) {
            baseEmitter = new ErrorAsyncEmitter(subscriber);
        } else if (i == 3) {
            baseEmitter = new DropAsyncEmitter(subscriber);
        } else if (i != 4) {
            baseEmitter = new BufferAsyncEmitter(subscriber, Flowable.m5733e());
        } else {
            baseEmitter = new LatestAsyncEmitter(subscriber);
        }
        subscriber.mo289a((Subscription) baseEmitter);
        try {
            this.f36150b.mo5727a(baseEmitter);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            baseEmitter.mo5049a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {

        /* renamed from: c */
        public final SpscLinkedArrayQueue<T> f36155c;

        /* renamed from: d */
        public Throwable f36156d;

        /* renamed from: e */
        public volatile boolean f36157e;

        /* renamed from: f */
        public final AtomicInteger f36158f = new AtomicInteger();

        public BufferAsyncEmitter(Subscriber<? super T> subscriber, int i) {
            super(subscriber);
            this.f36155c = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5088a(T t) {
            if (!this.f36157e && !isCancelled()) {
                if (t == null) {
                    mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                this.f36155c.offer(t);
                m5484f();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* renamed from: c */
        public boolean mo5483c(Throwable th) {
            if (this.f36157e || isCancelled()) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f36156d = th;
            this.f36157e = true;
            m5484f();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* renamed from: d */
        public void mo5482d() {
            m5484f();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* renamed from: e */
        public void mo5481e() {
            if (this.f36158f.getAndIncrement() == 0) {
                this.f36155c.clear();
            }
        }

        /* renamed from: f */
        public void m5484f() {
            int i;
            if (this.f36158f.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.f36153a;
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f36155c;
                int i2 = 1;
                do {
                    long j = get();
                    long j2 = 0;
                    while (true) {
                        i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                        if (i == 0) {
                            break;
                        } else if (isCancelled()) {
                            spscLinkedArrayQueue.clear();
                            return;
                        } else {
                            boolean z = this.f36157e;
                            Object obj = (T) spscLinkedArrayQueue.poll();
                            boolean z2 = obj == null;
                            if (z && z2) {
                                Throwable th = this.f36156d;
                                if (th != null) {
                                    m5485b(th);
                                    return;
                                } else {
                                    m5486b();
                                    return;
                                }
                            } else if (z2) {
                                break;
                            } else {
                                subscriber.mo291a((Subscriber<? super T>) obj);
                                j2++;
                            }
                        }
                    }
                    if (i == 0) {
                        if (isCancelled()) {
                            spscLinkedArrayQueue.clear();
                            return;
                        }
                        boolean z3 = this.f36157e;
                        boolean isEmpty = spscLinkedArrayQueue.isEmpty();
                        if (z3 && isEmpty) {
                            Throwable th2 = this.f36156d;
                            if (th2 != null) {
                                m5485b(th2);
                                return;
                            } else {
                                m5486b();
                                return;
                            }
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.m4690c(this, j2);
                    }
                    i2 = this.f36158f.addAndGet(-i2);
                } while (i2 != 0);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        /* renamed from: c */
        public void mo5085c() {
            this.f36157e = true;
            m5484f();
        }
    }

    /* loaded from: classes2.dex */
    static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {

        /* renamed from: d */
        public Throwable f36160d;

        /* renamed from: e */
        public volatile boolean f36161e;

        /* renamed from: c */
        public final AtomicReference<T> f36159c = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicInteger f36162f = new AtomicInteger();

        public LatestAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5088a(T t) {
            if (!this.f36161e && !isCancelled()) {
                if (t == null) {
                    mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                this.f36159c.set(t);
                m5480f();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* renamed from: c */
        public boolean mo5483c(Throwable th) {
            if (this.f36161e || isCancelled()) {
                return false;
            }
            if (th == null) {
                mo5049a((Throwable) new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.f36160d = th;
            this.f36161e = true;
            m5480f();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* renamed from: d */
        public void mo5482d() {
            m5480f();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* renamed from: e */
        public void mo5481e() {
            if (this.f36162f.getAndIncrement() == 0) {
                this.f36159c.lazySet(null);
            }
        }

        /* renamed from: f */
        public void m5480f() {
            boolean z;
            int i;
            if (this.f36162f.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.f36153a;
                AtomicReference<T> atomicReference = this.f36159c;
                int i2 = 1;
                do {
                    long j = get();
                    long j2 = 0;
                    while (true) {
                        z = false;
                        i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                        if (i == 0) {
                            break;
                        } else if (isCancelled()) {
                            atomicReference.lazySet(null);
                            return;
                        } else {
                            boolean z2 = this.f36161e;
                            Object obj = (T) atomicReference.getAndSet(null);
                            boolean z3 = obj == null;
                            if (z2 && z3) {
                                Throwable th = this.f36160d;
                                if (th != null) {
                                    m5485b(th);
                                    return;
                                } else {
                                    m5486b();
                                    return;
                                }
                            } else if (z3) {
                                break;
                            } else {
                                subscriber.mo291a((Subscriber<? super T>) obj);
                                j2++;
                            }
                        }
                    }
                    if (i == 0) {
                        if (isCancelled()) {
                            atomicReference.lazySet(null);
                            return;
                        }
                        boolean z4 = this.f36161e;
                        if (atomicReference.get() == null) {
                            z = true;
                        }
                        if (z4 && z) {
                            Throwable th2 = this.f36160d;
                            if (th2 != null) {
                                m5485b(th2);
                                return;
                            } else {
                                m5486b();
                                return;
                            }
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.m4690c(this, j2);
                    }
                    i2 = this.f36162f.addAndGet(-i2);
                } while (i2 != 0);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        /* renamed from: c */
        public void mo5085c() {
            this.f36161e = true;
            m5480f();
        }
    }

    /* loaded from: classes2.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T> {

        /* renamed from: a */
        public final BaseEmitter<T> f36163a;

        /* renamed from: b */
        public final AtomicThrowable f36164b;

        /* renamed from: c */
        public final SimplePlainQueue<T> f36165c;

        /* renamed from: d */
        public volatile boolean f36166d;

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5088a(T t) {
            if (!this.f36163a.isCancelled() && !this.f36166d) {
                if (t == null) {
                    mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    SimplePlainQueue<T> simplePlainQueue = this.f36165c;
                    synchronized (simplePlainQueue) {
                        simplePlainQueue.offer(t);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                } else {
                    this.f36163a.mo5088a((BaseEmitter<T>) t);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                m5475d();
            }
        }

        /* renamed from: b */
        public boolean m5476b(Throwable th) {
            if (!this.f36163a.isCancelled() && !this.f36166d) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.f36164b.m4696a(th)) {
                    this.f36166d = true;
                    m5477b();
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public void m5475d() {
            BaseEmitter<T> baseEmitter = this.f36163a;
            SimplePlainQueue<T> simplePlainQueue = this.f36165c;
            AtomicThrowable atomicThrowable = this.f36164b;
            int i = 1;
            while (!baseEmitter.isCancelled()) {
                if (atomicThrowable.get() != null) {
                    simplePlainQueue.clear();
                    baseEmitter.mo5049a(atomicThrowable.m4695b());
                    return;
                }
                boolean z = this.f36166d;
                T poll = simplePlainQueue.poll();
                boolean z2 = poll == null;
                if (z && z2) {
                    baseEmitter.mo5085c();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    baseEmitter.mo5088a((BaseEmitter<T>) poll);
                }
            }
            simplePlainQueue.clear();
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean isCancelled() {
            return this.f36163a.isCancelled();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.f36163a.toString();
        }

        /* renamed from: b */
        public void m5477b() {
            if (getAndIncrement() == 0) {
                m5475d();
            }
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5049a(Throwable th) {
            if (!m5476b(th)) {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.FlowableEmitter
        /* renamed from: a */
        public void mo5478a(Disposable disposable) {
            this.f36163a.mo5478a(disposable);
        }
    }
}
