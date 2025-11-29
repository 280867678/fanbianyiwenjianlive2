package io.reactivex.internal.operators.flowable;

import android.support.v7.widget.RecyclerView;
import f.a.b0.c.j;
import f.a.b0.e.b.a;
import f.a.f;
import f.a.g;
import h.b.b;
import h.b.c;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureBuffer<T> extends a<T, T> {

    /* renamed from: d  reason: collision with root package name */
    public final int f14832d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f14833e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14834f;

    /* renamed from: g  reason: collision with root package name */
    public final f.a.a0.a f14835g;

    /* loaded from: classes2.dex */
    public static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements g<T> {
        public static final long serialVersionUID = -2514538129242366402L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public volatile boolean done;
        public final b<? super T> downstream;
        public Throwable error;
        public final f.a.a0.a onOverflow;
        public boolean outputFused;
        public final j<T> queue;
        public final AtomicLong requested = new AtomicLong();
        public c upstream;

        public BackpressureBufferSubscriber(b<? super T> bVar, int i2, boolean z, boolean z2, f.a.a0.a aVar) {
            j<T> jVar;
            this.downstream = bVar;
            this.onOverflow = aVar;
            this.delayError = z2;
            if (z) {
                jVar = new f.a.b0.f.a<>(i2);
            } else {
                jVar = new SpscArrayQueue<>(i2);
            }
            this.queue = jVar;
        }

        @Override // h.b.c
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, b<? super T> bVar) {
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

        @Override // f.a.b0.c.k
        public void clear() {
            this.queue.clear();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                j<T> jVar = this.queue;
                b<? super T> bVar = this.downstream;
                int i2 = 1;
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
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // f.a.b0.c.k
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // h.b.b
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        @Override // h.b.b
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th);
            } else {
                drain();
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.onOverflow.run();
                } catch (Throwable th) {
                    f.a.z.a.b(th);
                    missingBackpressureException.initCause(th);
                }
                onError(missingBackpressureException);
            } else if (this.outputFused) {
                this.downstream.onNext(null);
            } else {
                drain();
            }
        }

        @Override // f.a.g, h.b.b
        public void onSubscribe(c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(RecyclerView.FOREVER_NS);
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // h.b.c
        public void request(long j) {
            if (!this.outputFused && SubscriptionHelper.validate(j)) {
                f.a.b0.i.b.a(this.requested, j);
                drain();
            }
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            if ((i2 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public FlowableOnBackpressureBuffer(f<T> fVar, int i2, boolean z, boolean z2, f.a.a0.a aVar) {
        super(fVar);
        this.f14832d = i2;
        this.f14833e = z;
        this.f14834f = z2;
        this.f14835g = aVar;
    }

    @Override // f.a.f
    public void b(b<? super T> bVar) {
        this.f14285c.a((g) new BackpressureBufferSubscriber(bVar, this.f14832d, this.f14833e, this.f14834f, this.f14835g));
    }
}
