package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C18470a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class ObservableTakeLastTimed<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57978b;

    /* renamed from: c */
    final long f57979c;

    /* renamed from: d */
    final TimeUnit f57980d;

    /* renamed from: e */
    final AbstractC17743ah f57981e;

    /* renamed from: f */
    final int f57982f;

    /* renamed from: g */
    final boolean f57983g;

    public ObservableTakeLastTimed(AbstractC17740ae<T> aeVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
        super(aeVar);
        this.f57978b = j;
        this.f57979c = j2;
        this.f57980d = timeUnit;
        this.f57981e = ahVar;
        this.f57982f = i;
        this.f57983g = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new TakeLastTimedObserver(agVar, this.f57978b, this.f57979c, this.f57980d, this.f57981e, this.f57982f, this.f57983g));
    }

    /* loaded from: classes.dex */
    static final class TakeLastTimedObserver<T> extends AtomicBoolean implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -5677354903406201275L;
        final AbstractC17742ag<? super T> actual;
        volatile boolean cancelled;
        final long count;

        /* renamed from: d */
        AbstractC17789b f57984d;
        final boolean delayError;
        Throwable error;
        final C18470a<Object> queue;
        final AbstractC17743ah scheduler;
        final long time;
        final TimeUnit unit;

        TakeLastTimedObserver(AbstractC17742ag<? super T> agVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
            this.actual = agVar;
            this.count = j;
            this.time = j2;
            this.unit = timeUnit;
            this.scheduler = ahVar;
            this.queue = new C18470a<>(i);
            this.delayError = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57984d, bVar)) {
                this.f57984d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            C18470a<Object> aVar = this.queue;
            long a = this.scheduler.mo17008a(this.unit);
            long j = this.time;
            long j2 = this.count;
            boolean z = j2 == Long.MAX_VALUE;
            aVar.offer(Long.valueOf(a), t);
            while (!aVar.isEmpty()) {
                if (((Long) aVar.m16661a()).longValue() <= a - j || (!z && (aVar.m16651b() >> 1) > j2)) {
                    aVar.poll();
                    aVar.poll();
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.error = th;
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f57984d.dispose();
                if (compareAndSet(false, true)) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void drain() {
            Throwable th;
            if (compareAndSet(false, true)) {
                AbstractC17742ag<? super T> agVar = this.actual;
                C18470a<Object> aVar = this.queue;
                boolean z = this.delayError;
                while (!this.cancelled) {
                    if (z || (th = this.error) == null) {
                        Object poll = aVar.poll();
                        if (poll == null) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                agVar.onError(th2);
                                return;
                            } else {
                                agVar.onComplete();
                                return;
                            }
                        } else {
                            Object poll2 = aVar.poll();
                            if (((Long) poll).longValue() >= this.scheduler.mo17008a(this.unit) - this.time) {
                                agVar.onNext(poll2);
                            }
                        }
                    } else {
                        aVar.clear();
                        agVar.onError(th);
                        return;
                    }
                }
                aVar.clear();
            }
        }
    }
}
