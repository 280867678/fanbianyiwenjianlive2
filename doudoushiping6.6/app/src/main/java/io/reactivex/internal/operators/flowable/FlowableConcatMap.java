package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableConcatMap<T, R> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f56749c;

    /* renamed from: d */
    final int f56750d;

    /* renamed from: e */
    final ErrorMode f56751e;

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableConcatMap$a */
    /* loaded from: classes.dex */
    interface AbstractC17939a<T> {
        void innerComplete();

        void innerError(Throwable th);

        void innerNext(T t);
    }

    public FlowableConcatMap(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, ErrorMode errorMode) {
        super(jVar);
        this.f56749c = hVar;
        this.f56750d = i;
        this.f56751e = errorMode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableConcatMap$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C179381 {

        /* renamed from: a */
        static final /* synthetic */ int[] f56752a = new int[ErrorMode.values().length];

        static {
            try {
                f56752a[ErrorMode.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56752a[ErrorMode.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static <T, R> AbstractC20360c<T> m16901a(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, ErrorMode errorMode) {
        int i2 = C179381.f56752a[errorMode.ordinal()];
        if (i2 == 1) {
            return new ConcatMapDelayed(cVar, hVar, i, false);
        }
        if (i2 != 2) {
            return new ConcatMapImmediate(cVar, hVar, i);
        }
        return new ConcatMapDelayed(cVar, hVar, i, true);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        if (!C18023ax.m16842a(this.f57088b, cVar, this.f56749c)) {
            this.f57088b.subscribe(m16901a(cVar, this.f56749c, this.f56750d, this.f56751e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements AbstractC17939a<R>, AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -3511336836796789179L;
        volatile boolean active;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final int limit;
        final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> mapper;
        final int prefetch;
        AbstractC17831o<T> queue;

        /* renamed from: s */
        AbstractC20361d f56753s;
        int sourceMode;
        final ConcatMapInner<R> inner = new ConcatMapInner<>(this);
        final AtomicThrowable errors = new AtomicThrowable();

        abstract void drain();

        abstract void subscribeActual();

        BaseConcatMapSubscriber(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
            this.mapper = hVar;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public final void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56753s, dVar)) {
                this.f56753s = dVar;
                if (dVar instanceof AbstractC17828l) {
                    AbstractC17828l lVar = (AbstractC17828l) dVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        subscribeActual();
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        subscribeActual();
                        dVar.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                subscribeActual();
                dVar.request(this.prefetch);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public final void onNext(T t) {
            if (this.sourceMode == 2 || this.queue.offer(t)) {
                drain();
                return;
            }
            this.f56753s.cancel();
            onError(new IllegalStateException("Queue full?!"));
        }

        @Override // org.p551b.AbstractC20360c
        public final void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.AbstractC17939a
        public final void innerComplete() {
            this.active = false;
            drain();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R> {
        private static final long serialVersionUID = 7898995095634264146L;
        final AbstractC20360c<? super R> actual;
        final AtomicInteger wip = new AtomicInteger();

        ConcatMapImmediate(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
            super(hVar, i);
            this.actual = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        void subscribeActual() {
            this.actual.onSubscribe(this);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.inner.cancel();
                if (getAndIncrement() == 0) {
                    this.actual.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.AbstractC17939a
        public void innerNext(R r) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.actual.onNext(r);
                if (!compareAndSet(1, 0)) {
                    this.actual.onError(this.errors.terminate());
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.AbstractC17939a
        public void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.f56753s.cancel();
                if (getAndIncrement() == 0) {
                    this.actual.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.inner.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.f56753s.cancel();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        void drain() {
            if (this.wip.getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        boolean z = this.done;
                        try {
                            T poll = this.queue.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.actual.onComplete();
                                return;
                            } else if (!z2) {
                                try {
                                    AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null Publisher");
                                    if (this.sourceMode != 1) {
                                        int i = this.consumed + 1;
                                        if (i == this.limit) {
                                            this.consumed = 0;
                                            this.f56753s.request(i);
                                        } else {
                                            this.consumed = i;
                                        }
                                    }
                                    if (bVar instanceof Callable) {
                                        try {
                                            Object call = ((Callable) bVar).call();
                                            if (call == null) {
                                                continue;
                                            } else if (!this.inner.isUnbounded()) {
                                                this.active = true;
                                                this.inner.setSubscription(new C17940b(call, this.inner));
                                            } else if (get() == 0 && compareAndSet(0, 1)) {
                                                this.actual.onNext(call);
                                                if (!compareAndSet(1, 0)) {
                                                    this.actual.onError(this.errors.terminate());
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            C17797a.m17024b(th);
                                            this.f56753s.cancel();
                                            this.errors.addThrowable(th);
                                            this.actual.onError(this.errors.terminate());
                                            return;
                                        }
                                    } else {
                                        this.active = true;
                                        bVar.subscribe(this.inner);
                                    }
                                } catch (Throwable th2) {
                                    C17797a.m17024b(th2);
                                    this.f56753s.cancel();
                                    this.errors.addThrowable(th2);
                                    this.actual.onError(this.errors.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            C17797a.m17024b(th3);
                            this.f56753s.cancel();
                            this.errors.addThrowable(th3);
                            this.actual.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableConcatMap$b */
    /* loaded from: classes.dex */
    public static final class C17940b<T> implements AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f56754a;

        /* renamed from: b */
        final T f56755b;

        /* renamed from: c */
        boolean f56756c;

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
        }

        C17940b(T t, AbstractC20360c<? super T> cVar) {
            this.f56755b = t;
            this.f56754a = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (j > 0 && !this.f56756c) {
                this.f56756c = true;
                AbstractC20360c<? super T> cVar = this.f56754a;
                cVar.onNext((T) this.f56755b);
                cVar.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R> {
        private static final long serialVersionUID = -2945777694260521066L;
        final AbstractC20360c<? super R> actual;
        final boolean veryEnd;

        ConcatMapDelayed(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, boolean z) {
            super(hVar, i);
            this.actual = cVar;
            this.veryEnd = z;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        void subscribeActual() {
            this.actual.onSubscribe(this);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.AbstractC17939a
        public void innerNext(R r) {
            this.actual.onNext(r);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.AbstractC17939a
        public void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (!this.veryEnd) {
                    this.f56753s.cancel();
                    this.done = true;
                }
                this.active = false;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.inner.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.f56753s.cancel();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        void drain() {
            if (getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        boolean z = this.done;
                        if (!z || this.veryEnd || this.errors.get() == null) {
                            try {
                                T poll = this.queue.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    Throwable terminate = this.errors.terminate();
                                    if (terminate != null) {
                                        this.actual.onError(terminate);
                                        return;
                                    } else {
                                        this.actual.onComplete();
                                        return;
                                    }
                                } else if (!z2) {
                                    try {
                                        AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null Publisher");
                                        if (this.sourceMode != 1) {
                                            int i = this.consumed + 1;
                                            if (i == this.limit) {
                                                this.consumed = 0;
                                                this.f56753s.request(i);
                                            } else {
                                                this.consumed = i;
                                            }
                                        }
                                        if (bVar instanceof Callable) {
                                            try {
                                                Object call = ((Callable) bVar).call();
                                                if (call == null) {
                                                    continue;
                                                } else if (this.inner.isUnbounded()) {
                                                    this.actual.onNext(call);
                                                } else {
                                                    this.active = true;
                                                    this.inner.setSubscription(new C17940b(call, this.inner));
                                                }
                                            } catch (Throwable th) {
                                                C17797a.m17024b(th);
                                                this.f56753s.cancel();
                                                this.errors.addThrowable(th);
                                                this.actual.onError(this.errors.terminate());
                                                return;
                                            }
                                        } else {
                                            this.active = true;
                                            bVar.subscribe(this.inner);
                                        }
                                    } catch (Throwable th2) {
                                        C17797a.m17024b(th2);
                                        this.f56753s.cancel();
                                        this.errors.addThrowable(th2);
                                        this.actual.onError(this.errors.terminate());
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                C17797a.m17024b(th3);
                                this.f56753s.cancel();
                                this.errors.addThrowable(th3);
                                this.actual.onError(this.errors.terminate());
                                return;
                            }
                        } else {
                            this.actual.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ConcatMapInner<R> extends SubscriptionArbiter implements AbstractC18541o<R> {
        private static final long serialVersionUID = 897683679971470653L;
        final AbstractC17939a<R> parent;
        long produced;

        ConcatMapInner(AbstractC17939a<R> aVar) {
            this.parent = aVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(R r) {
            this.produced++;
            this.parent.innerNext(r);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.parent.innerError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.parent.innerComplete();
        }
    }
}
