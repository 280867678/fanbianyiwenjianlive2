package io.reactivex.internal.operators.flowable;

import android.support.p004v7.widget.RecyclerView;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.Action;
import io1.reactivex.p484b0.p487c.SimplePlainQueue;
import io1.reactivex.p484b0.p489e.p491b.AbstractFlowableWithUpstream;
import io1.reactivex.p484b0.p494f.SpscLinkedArrayQueue;
import io1.reactivex.p484b0.p497i.BackpressureHelper;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureBuffer<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: d */
    public final int f21149d;

    /* renamed from: e */
    public final boolean f21150e;

    /* renamed from: f */
    public final boolean f21151f;

    /* renamed from: g */
    public final Action f21152g;

    /* loaded from: classes2.dex */
    public static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {
        public static final long serialVersionUID = -2514538129242366402L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public volatile boolean done;
        public final Subscriber<? super T> downstream;
        public Throwable error;
        public final Action onOverflow;
        public boolean outputFused;
        public final SimplePlainQueue<T> queue;
        public final AtomicLong requested = new AtomicLong();
        public AbstractC6273c upstream;

        public BackpressureBufferSubscriber(Subscriber<? super T> bVar, int i, boolean z, boolean z2, Action aVar) {
            SimplePlainQueue<T> jVar;
            this.downstream = bVar;
            this.onOverflow = aVar;
            this.delayError = z2;
            if (z) {
                jVar = new SpscLinkedArrayQueue<>(i);
            } else {
                jVar = new SpscArrayQueue<>(i);
            }
            this.queue = jVar;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, Subscriber<? super T> bVar) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!this.delayError) {
                    Throwable th = this.error;
                    if (th != null) {
                        this.queue.clear();
                        bVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        bVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        bVar.onError(th2);
                    } else {
                        bVar.onComplete();
                    }
                    return true;
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                SimplePlainQueue<T> jVar = this.queue;
                Subscriber<? super T> bVar = this.downstream;
                int i = 1;
                while (!checkTerminated(this.done, jVar.isEmpty(), bVar)) {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.done;
                        Object obj = (T) jVar.poll();
                        boolean z2 = obj == null;
                        if (!checkTerminated(z, z2, bVar)) {
                            if (z2) {
                                break;
                            }
                            bVar.onNext(obj);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (j2 != j || !checkTerminated(this.done, jVar.isEmpty(), bVar)) {
                        if (!(j2 == 0 || j == RecyclerView.FOREVER_NS)) {
                            this.requested.addAndGet(-j2);
                        }
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // p522h.p534b.Subscriber
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th);
            } else {
                drain();
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.onOverflow.run();
                } catch (Throwable th) {
                    Exceptions.m440b(th);
                    missingBackpressureException.initCause(th);
                }
                onError(missingBackpressureException);
            } else if (this.outputFused) {
                this.downstream.onNext(null);
            } else {
                drain();
            }
        }

        @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
        public void onSubscribe(AbstractC6273c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(RecyclerView.FOREVER_NS);
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
            if (!this.outputFused && SubscriptionHelper.validate(j)) {
                BackpressureHelper.m627a(this.requested, j);
                drain();
            }
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public FlowableOnBackpressureBuffer(Flowable<T> fVar, int i, boolean z, boolean z2, Action aVar) {
        super(fVar);
        this.f21149d = i;
        this.f21150e = z;
        this.f21151f = z2;
        this.f21152g = aVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f20548c.m564a((FlowableSubscriber) new BackpressureBufferSubscriber(bVar, this.f21149d, this.f21150e, this.f21151f, this.f21152g));
    }
}
