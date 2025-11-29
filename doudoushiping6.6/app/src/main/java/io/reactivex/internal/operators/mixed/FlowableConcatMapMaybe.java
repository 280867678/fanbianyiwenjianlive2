package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class FlowableConcatMapMaybe<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC18536j<T> f57674b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f57675c;

    /* renamed from: d */
    final ErrorMode f57676d;

    /* renamed from: e */
    final int f57677e;

    public FlowableConcatMapMaybe(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, ErrorMode errorMode, int i) {
        this.f57674b = jVar;
        this.f57675c = hVar;
        this.f57676d = errorMode;
        this.f57677e = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57674b.m16385a((AbstractC18541o) new ConcatMapMaybeSubscriber(cVar, this.f57675c, this.f57677e, this.f57676d));
    }

    /* loaded from: classes.dex */
    static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        static final int STATE_ACTIVE = 1;
        static final int STATE_INACTIVE = 0;
        static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final AbstractC20360c<? super R> downstream;
        long emitted;
        final ErrorMode errorMode;
        R item;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> mapper;
        final int prefetch;
        final AbstractC17830n<T> queue;
        volatile int state;
        AbstractC20361d upstream;
        final AtomicLong requested = new AtomicLong();
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);

        ConcatMapMaybeSubscriber(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, int i, ErrorMode errorMode) {
            this.downstream = cVar;
            this.mapper = hVar;
            this.prefetch = i;
            this.errorMode = errorMode;
            this.queue = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
                dVar.request(this.prefetch);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                onError(new MissingBackpressureException("queue full?!"));
                return;
            }
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.dispose();
                }
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            C18521b.m16577a(this.requested, j);
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        void innerSuccess(R r) {
            this.item = r;
            this.state = 2;
            drain();
        }

        void innerComplete() {
            this.state = 0;
            drain();
        }

        void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                this.state = 0;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super R> cVar = this.downstream;
                ErrorMode errorMode = this.errorMode;
                AbstractC17830n<T> nVar = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicLong atomicLong = this.requested;
                int i = this.prefetch;
                int i2 = i - (i >> 1);
                int i3 = 1;
                while (true) {
                    if (this.cancelled) {
                        nVar.clear();
                        this.item = null;
                    } else {
                        int i4 = this.state;
                        if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i4 == 0))) {
                            if (i4 == 0) {
                                boolean z = this.done;
                                T poll = nVar.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate == null) {
                                        cVar.onComplete();
                                        return;
                                    } else {
                                        cVar.onError(terminate);
                                        return;
                                    }
                                } else if (!z2) {
                                    int i5 = this.consumed + 1;
                                    if (i5 == i2) {
                                        this.consumed = 0;
                                        this.upstream.request(i2);
                                    } else {
                                        this.consumed = i5;
                                    }
                                    try {
                                        AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null MaybeSource");
                                        this.state = 1;
                                        wVar.mo15538a(this.inner);
                                    } catch (Throwable th) {
                                        C17797a.m17024b(th);
                                        this.upstream.cancel();
                                        nVar.clear();
                                        atomicThrowable.addThrowable(th);
                                        cVar.onError(atomicThrowable.terminate());
                                        return;
                                    }
                                }
                            } else if (i4 == 2) {
                                long j = this.emitted;
                                if (j != atomicLong.get()) {
                                    this.item = null;
                                    cVar.onNext((R) this.item);
                                    this.emitted = j + 1;
                                    this.state = 0;
                                }
                            }
                        }
                    }
                    i3 = addAndGet(-i3);
                    if (i3 == 0) {
                        return;
                    }
                }
                nVar.clear();
                this.item = null;
                cVar.onError(atomicThrowable.terminate());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class ConcatMapMaybeObserver<R> extends AtomicReference<AbstractC17789b> implements AbstractC18584t<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeSubscriber<?, R> parent;

            ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber) {
                this.parent = concatMapMaybeSubscriber;
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(R r) {
                this.parent.innerSuccess(r);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                this.parent.innerError(th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                this.parent.innerComplete();
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
