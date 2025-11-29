package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableOnBackpressureLatest<T> extends AbstractC17985a<T, T> {
    public FlowableOnBackpressureLatest(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new BackpressureLatestSubscriber(cVar));
    }

    /* loaded from: classes.dex */
    static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 163080509307634843L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;

        /* renamed from: s */
        AbstractC20361d f56897s;
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<T> current = new AtomicReference<>();

        BackpressureLatestSubscriber(AbstractC20360c<? super T> cVar) {
            this.actual = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56897s, dVar)) {
                this.f56897s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.current.lazySet(t);
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f56897s.cancel();
                if (getAndIncrement() == 0) {
                    this.current.lazySet(null);
                }
            }
        }

        void drain() {
            boolean z;
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super T> cVar = this.actual;
                AtomicLong atomicLong = this.requested;
                AtomicReference<T> atomicReference = this.current;
                int i = 1;
                do {
                    long j = 0;
                    while (true) {
                        z = false;
                        if (j == atomicLong.get()) {
                            break;
                        }
                        boolean z2 = this.done;
                        Object obj = (T) atomicReference.getAndSet(null);
                        boolean z3 = obj == null;
                        if (!checkTerminated(z2, z3, cVar, atomicReference)) {
                            if (z3) {
                                break;
                            }
                            cVar.onNext(obj);
                            j++;
                        } else {
                            return;
                        }
                    }
                    if (j == atomicLong.get()) {
                        boolean z4 = this.done;
                        if (atomicReference.get() == null) {
                            z = true;
                        }
                        if (checkTerminated(z4, z, cVar, atomicReference)) {
                            return;
                        }
                    }
                    if (j != 0) {
                        C18521b.m16574c(atomicLong, j);
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC20360c<?> cVar, AtomicReference<T> atomicReference) {
            if (this.cancelled) {
                atomicReference.lazySet(null);
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.error;
                if (th != null) {
                    atomicReference.lazySet(null);
                    cVar.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    cVar.onComplete();
                    return true;
                }
            }
        }
    }
}
