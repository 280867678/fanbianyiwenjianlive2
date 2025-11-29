package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableZip<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC20359b<? extends T>[] f57083b;

    /* renamed from: c */
    final Iterable<? extends AbstractC20359b<? extends T>> f57084c;

    /* renamed from: d */
    final AbstractC17774h<? super Object[], ? extends R> f57085d;

    /* renamed from: e */
    final int f57086e;

    /* renamed from: f */
    final boolean f57087f;

    public FlowableZip(AbstractC20359b<? extends T>[] bVarArr, Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, int i, boolean z) {
        this.f57083b = bVarArr;
        this.f57084c = iterable;
        this.f57085d = hVar;
        this.f57086e = i;
        this.f57087f = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super R> cVar) {
        int i;
        AbstractC20359b<? extends T>[] bVarArr = this.f57083b;
        if (bVarArr == null) {
            bVarArr = new AbstractC20359b[8];
            i = 0;
            for (AbstractC20359b<? extends T> bVar : this.f57084c) {
                if (i == bVarArr.length) {
                    AbstractC20359b<? extends T>[] bVarArr2 = new AbstractC20359b[(i >> 2) + i];
                    System.arraycopy(bVarArr, 0, bVarArr2, 0, i);
                    bVarArr = bVarArr2;
                }
                i++;
                bVarArr[i] = bVar;
            }
        } else {
            i = bVarArr.length;
        }
        if (i == 0) {
            EmptySubscription.complete(cVar);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(cVar, this.f57085d, i, this.f57086e, this.f57087f);
        cVar.onSubscribe(zipCoordinator);
        zipCoordinator.subscribe(bVarArr, i);
    }

    /* loaded from: classes.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements AbstractC20361d {
        private static final long serialVersionUID = -2434867452883857743L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;
        final Object[] current;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final AtomicLong requested;
        final ZipSubscriber<T, R>[] subscribers;
        final AbstractC17774h<? super Object[], ? extends R> zipper;

        ZipCoordinator(AbstractC20360c<? super R> cVar, AbstractC17774h<? super Object[], ? extends R> hVar, int i, int i2, boolean z) {
            this.actual = cVar;
            this.zipper = hVar;
            this.delayErrors = z;
            ZipSubscriber<T, R>[] zipSubscriberArr = new ZipSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                zipSubscriberArr[i3] = new ZipSubscriber<>(this, i2);
            }
            this.current = new Object[i];
            this.subscribers = zipSubscriberArr;
            this.requested = new AtomicLong();
            this.errors = new AtomicThrowable();
        }

        void subscribe(AbstractC20359b<? extends T>[] bVarArr, int i) {
            ZipSubscriber<T, R>[] zipSubscriberArr = this.subscribers;
            for (int i2 = 0; i2 < i && !this.cancelled; i2++) {
                if (this.delayErrors || this.errors.get() == null) {
                    bVarArr[i2].subscribe(zipSubscriberArr[i2]);
                } else {
                    return;
                }
            }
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
                cancelAll();
            }
        }

        void error(ZipSubscriber<T, R> zipSubscriber, Throwable th) {
            if (this.errors.addThrowable(th)) {
                zipSubscriber.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void cancelAll() {
            for (ZipSubscriber<T, R> zipSubscriber : this.subscribers) {
                zipSubscriber.cancel();
            }
        }

        void drain() {
            boolean z;
            T poll;
            boolean z2;
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super R> cVar = this.actual;
                ZipSubscriber<T, R>[] zipSubscriberArr = this.subscribers;
                int length = zipSubscriberArr.length;
                Object[] objArr = this.current;
                int i = 1;
                do {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j != j2) {
                        if (this.cancelled) {
                            return;
                        }
                        if (this.delayErrors || this.errors.get() == null) {
                            boolean z3 = false;
                            for (int i2 = 0; i2 < length; i2++) {
                                ZipSubscriber<T, R> zipSubscriber = zipSubscriberArr[i2];
                                if (objArr[i2] == null) {
                                    try {
                                        z = zipSubscriber.done;
                                        AbstractC17831o<T> oVar = zipSubscriber.queue;
                                        poll = oVar != null ? oVar.poll() : null;
                                        z2 = poll == null;
                                    } catch (Throwable th) {
                                        C17797a.m17024b(th);
                                        this.errors.addThrowable(th);
                                        if (!this.delayErrors) {
                                            cancelAll();
                                            cVar.onError(this.errors.terminate());
                                            return;
                                        }
                                    }
                                    if (!z || !z2) {
                                        if (!z2) {
                                            objArr[i2] = poll;
                                        }
                                        z3 = true;
                                    } else {
                                        cancelAll();
                                        if (this.errors.get() != null) {
                                            cVar.onError(this.errors.terminate());
                                            return;
                                        } else {
                                            cVar.onComplete();
                                            return;
                                        }
                                    }
                                }
                            }
                            if (z3) {
                                break;
                            }
                            try {
                                cVar.onNext((Object) C17871a.m16931a(this.zipper.apply(objArr.clone()), "The zipper returned a null value"));
                                j2++;
                                Arrays.fill(objArr, (Object) null);
                            } catch (Throwable th2) {
                                C17797a.m17024b(th2);
                                cancelAll();
                                this.errors.addThrowable(th2);
                                cVar.onError(this.errors.terminate());
                                return;
                            }
                        } else {
                            cancelAll();
                            cVar.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (j == j2) {
                        if (this.cancelled) {
                            return;
                        }
                        if (this.delayErrors || this.errors.get() == null) {
                            for (int i3 = 0; i3 < length; i3++) {
                                ZipSubscriber<T, R> zipSubscriber2 = zipSubscriberArr[i3];
                                if (objArr[i3] == null) {
                                    try {
                                        boolean z4 = zipSubscriber2.done;
                                        AbstractC17831o<T> oVar2 = zipSubscriber2.queue;
                                        T poll2 = oVar2 != null ? oVar2.poll() : null;
                                        boolean z5 = poll2 == null;
                                        if (z4 && z5) {
                                            cancelAll();
                                            if (this.errors.get() != null) {
                                                cVar.onError(this.errors.terminate());
                                                return;
                                            } else {
                                                cVar.onComplete();
                                                return;
                                            }
                                        } else if (!z5) {
                                            objArr[i3] = poll2;
                                        }
                                    } catch (Throwable th3) {
                                        C17797a.m17024b(th3);
                                        this.errors.addThrowable(th3);
                                        if (!this.delayErrors) {
                                            cancelAll();
                                            cVar.onError(this.errors.terminate());
                                            return;
                                        }
                                    }
                                }
                            }
                        } else {
                            cancelAll();
                            cVar.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (j2 != 0) {
                        for (ZipSubscriber<T, R> zipSubscriber3 : zipSubscriberArr) {
                            zipSubscriber3.request(j2);
                        }
                        if (j != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j2);
                        }
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ZipSubscriber<T, R> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -4627193790118206028L;
        volatile boolean done;
        final int limit;
        final ZipCoordinator<T, R> parent;
        final int prefetch;
        long produced;
        AbstractC17831o<T> queue;
        int sourceMode;

        ZipSubscriber(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.parent = zipCoordinator;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this, dVar)) {
                if (dVar instanceof AbstractC17828l) {
                    AbstractC17828l lVar = (AbstractC17828l) dVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        dVar.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                dVar.request(this.prefetch);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            this.parent.drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.error(this, th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (this.sourceMode != 1) {
                long j2 = this.produced + j;
                if (j2 >= this.limit) {
                    this.produced = 0L;
                    get().request(j2);
                    return;
                }
                this.produced = j2;
            }
        }
    }
}
