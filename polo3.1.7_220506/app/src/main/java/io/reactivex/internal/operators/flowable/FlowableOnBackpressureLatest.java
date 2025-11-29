package io.reactivex.internal.operators.flowable;

import android.support.p004v7.widget.RecyclerView;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.p484b0.p489e.p491b.AbstractFlowableWithUpstream;
import io1.reactivex.p484b0.p497i.BackpressureHelper;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureLatest<T> extends AbstractFlowableWithUpstream<T, T> {

    /* loaded from: classes2.dex */
    public static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, AbstractC6273c {
        public static final long serialVersionUID = 163080509307634843L;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final Subscriber<? super T> downstream;
        public Throwable error;
        public AbstractC6273c upstream;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicReference<T> current = new AtomicReference<>();

        public BackpressureLatestSubscriber(Subscriber<? super T> bVar) {
            this.downstream = bVar;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.current.lazySet(null);
                }
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, Subscriber<?> bVar, AtomicReference<T> atomicReference) {
            if (this.cancelled) {
                atomicReference.lazySet(null);
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.error;
                if (th != null) {
                    atomicReference.lazySet(null);
                    bVar.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    bVar.onComplete();
                    return true;
                }
            }
        }

        public void drain() {
            boolean z;
            if (getAndIncrement() == 0) {
                Subscriber<? super T> bVar = this.downstream;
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
                        if (!checkTerminated(z2, z3, bVar, atomicReference)) {
                            if (z3) {
                                break;
                            }
                            bVar.onNext(obj);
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
                        if (checkTerminated(z4, z, bVar, atomicReference)) {
                            return;
                        }
                    }
                    if (j != 0) {
                        BackpressureHelper.m626b(atomicLong, j);
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // p522h.p534b.Subscriber
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            this.current.lazySet(t);
            drain();
        }

        @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
        public void onSubscribe(AbstractC6273c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(RecyclerView.FOREVER_NS);
            }
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.m627a(this.requested, j);
                drain();
            }
        }
    }

    public FlowableOnBackpressureLatest(Flowable<T> fVar) {
        super(fVar);
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f20548c.m564a((FlowableSubscriber) new BackpressureLatestSubscriber(bVar));
    }
}
