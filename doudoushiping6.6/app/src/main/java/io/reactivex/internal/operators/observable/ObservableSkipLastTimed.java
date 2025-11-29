package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C18470a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableSkipLastTimed<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57962b;

    /* renamed from: c */
    final TimeUnit f57963c;

    /* renamed from: d */
    final AbstractC17743ah f57964d;

    /* renamed from: e */
    final int f57965e;

    /* renamed from: f */
    final boolean f57966f;

    public ObservableSkipLastTimed(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
        super(aeVar);
        this.f57962b = j;
        this.f57963c = timeUnit;
        this.f57964d = ahVar;
        this.f57965e = i;
        this.f57966f = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new SkipLastTimedObserver(agVar, this.f57962b, this.f57963c, this.f57964d, this.f57965e, this.f57966f));
    }

    /* loaded from: classes.dex */
    static final class SkipLastTimedObserver<T> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -5677354903406201275L;
        final AbstractC17742ag<? super T> actual;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final C18470a<Object> queue;

        /* renamed from: s */
        AbstractC17789b f57967s;
        final AbstractC17743ah scheduler;
        final long time;
        final TimeUnit unit;

        SkipLastTimedObserver(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
            this.actual = agVar;
            this.time = j;
            this.unit = timeUnit;
            this.scheduler = ahVar;
            this.queue = new C18470a<>(i);
            this.delayError = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57967s, bVar)) {
                this.f57967s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.queue.offer(Long.valueOf(this.scheduler.mo17008a(this.unit)), t);
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f57967s.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC17742ag<? super T> agVar = this.actual;
                C18470a<Object> aVar = this.queue;
                boolean z = this.delayError;
                TimeUnit timeUnit = this.unit;
                AbstractC17743ah ahVar = this.scheduler;
                long j = this.time;
                int i = 1;
                while (!this.cancelled) {
                    boolean z2 = this.done;
                    Long l = (Long) aVar.m16661a();
                    boolean z3 = l == null;
                    long a = ahVar.mo17008a(timeUnit);
                    if (!z3 && l.longValue() > a - j) {
                        z3 = true;
                    }
                    if (z2) {
                        if (!z) {
                            Throwable th = this.error;
                            if (th != null) {
                                this.queue.clear();
                                agVar.onError(th);
                                return;
                            } else if (z3) {
                                agVar.onComplete();
                                return;
                            }
                        } else if (z3) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                agVar.onError(th2);
                                return;
                            } else {
                                agVar.onComplete();
                                return;
                            }
                        }
                    }
                    if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        aVar.poll();
                        agVar.onNext(aVar.poll());
                    }
                }
                this.queue.clear();
            }
        }
    }
}
