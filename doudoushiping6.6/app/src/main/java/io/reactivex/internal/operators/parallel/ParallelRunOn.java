package io.reactivex.internal.operators.parallel;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.AbstractC18494i;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ParallelRunOn<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC18562a<? extends T> f58531a;

    /* renamed from: b */
    final AbstractC17743ah f58532b;

    /* renamed from: c */
    final int f58533c;

    public ParallelRunOn(AbstractC18562a<? extends T> aVar, AbstractC17743ah ahVar, int i) {
        this.f58531a = aVar;
        this.f58532b = ahVar;
        this.f58533c = i;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super T>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<T>[] cVarArr2 = new AbstractC20360c[length];
            AbstractC17743ah ahVar = this.f58532b;
            if (ahVar instanceof AbstractC18494i) {
                ((AbstractC18494i) ahVar).mo16622a(length, new C18400a(cVarArr, cVarArr2));
            } else {
                for (int i = 0; i < length; i++) {
                    m16676a(i, cVarArr, cVarArr2, this.f58532b.mo16608b());
                }
            }
            this.f58531a.mo15909a((AbstractC20360c<? super Object>[]) cVarArr2);
        }
    }

    /* renamed from: a */
    void m16676a(int i, AbstractC20360c<? super T>[] cVarArr, AbstractC20360c<T>[] cVarArr2, AbstractC17743ah.AbstractC17746c cVar) {
        AbstractC20360c<? super T> cVar2 = cVarArr[i];
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f58533c);
        if (cVar2 instanceof AbstractC17817a) {
            cVarArr2[i] = new RunOnConditionalSubscriber((AbstractC17817a) cVar2, this.f58533c, spscArrayQueue, cVar);
        } else {
            cVarArr2[i] = new RunOnSubscriber(cVar2, this.f58533c, spscArrayQueue, cVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.ParallelRunOn$a */
    /* loaded from: classes.dex */
    final class C18400a implements AbstractC18494i.AbstractC18495a {

        /* renamed from: a */
        final AbstractC20360c<? super T>[] f58535a;

        /* renamed from: b */
        final AbstractC20360c<T>[] f58536b;

        C18400a(AbstractC20360c<? super T>[] cVarArr, AbstractC20360c<T>[] cVarArr2) {
            this.f58535a = cVarArr;
            this.f58536b = cVarArr2;
        }

        @Override // io.reactivex.internal.schedulers.AbstractC18494i.AbstractC18495a
        /* renamed from: a */
        public void mo16621a(int i, AbstractC17743ah.AbstractC17746c cVar) {
            ParallelRunOn.this.m16676a(i, this.f58535a, this.f58536b, cVar);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58531a.mo15940a();
    }

    /* loaded from: classes.dex */
    static abstract class BaseRunOnSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = 9222303586456402150L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        Throwable error;
        final int limit;
        final int prefetch;
        final SpscArrayQueue<T> queue;
        final AtomicLong requested = new AtomicLong();

        /* renamed from: s */
        AbstractC20361d f58534s;
        final AbstractC17743ah.AbstractC17746c worker;

        BaseRunOnSubscriber(int i, SpscArrayQueue<T> spscArrayQueue, AbstractC17743ah.AbstractC17746c cVar) {
            this.prefetch = i;
            this.queue = spscArrayQueue;
            this.limit = i - (i >> 2);
            this.worker = cVar;
        }

        @Override // org.p551b.AbstractC20360c
        public final void onNext(T t) {
            if (!this.done) {
                if (!this.queue.offer(t)) {
                    this.f58534s.cancel();
                    onError(new MissingBackpressureException("Queue is full?!"));
                    return;
                }
                schedule();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public final void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // org.p551b.AbstractC20360c
        public final void onComplete() {
            if (!this.done) {
                this.done = true;
                schedule();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                schedule();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public final void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f58534s.cancel();
                this.worker.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        final void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.mo16605a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        final AbstractC20360c<? super T> actual;

        RunOnSubscriber(AbstractC20360c<? super T> cVar, int i, SpscArrayQueue<T> spscArrayQueue, AbstractC17743ah.AbstractC17746c cVar2) {
            super(i, spscArrayQueue, cVar2);
            this.actual = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58534s, dVar)) {
                this.f58534s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(this.prefetch);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            Throwable th;
            int i2 = this.consumed;
            SpscArrayQueue<T> spscArrayQueue = this.queue;
            AbstractC20360c<? super T> cVar = this.actual;
            int i3 = this.limit;
            int i4 = 1;
            while (true) {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z = this.done;
                    if (!z || (th = this.error) == null) {
                        T poll = spscArrayQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            cVar.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (z2) {
                            break;
                        } else {
                            cVar.onNext(poll);
                            j2++;
                            i2++;
                            if (i2 == i3) {
                                i = i4;
                                this.f58534s.request(i2);
                                i2 = 0;
                            } else {
                                i = i4;
                            }
                            i4 = i;
                        }
                    } else {
                        spscArrayQueue.clear();
                        cVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                int i5 = i4;
                if (j2 == j) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    } else if (this.done) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            spscArrayQueue.clear();
                            cVar.onError(th2);
                            this.worker.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            cVar.onComplete();
                            this.worker.dispose();
                            return;
                        }
                    }
                }
                if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                    this.requested.addAndGet(-j2);
                }
                int i6 = get();
                if (i6 == i5) {
                    this.consumed = i2;
                    i6 = addAndGet(-i5);
                    if (i6 == 0) {
                        return;
                    }
                }
                i4 = i6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        final AbstractC17817a<? super T> actual;

        RunOnConditionalSubscriber(AbstractC17817a<? super T> aVar, int i, SpscArrayQueue<T> spscArrayQueue, AbstractC17743ah.AbstractC17746c cVar) {
            super(i, spscArrayQueue, cVar);
            this.actual = aVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58534s, dVar)) {
                this.f58534s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(this.prefetch);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            Throwable th;
            int i2 = this.consumed;
            SpscArrayQueue<T> spscArrayQueue = this.queue;
            AbstractC17817a<? super T> aVar = this.actual;
            int i3 = this.limit;
            int i4 = 1;
            while (true) {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z = this.done;
                    if (!z || (th = this.error) == null) {
                        T poll = spscArrayQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            aVar.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (z2) {
                            break;
                        } else {
                            if (aVar.tryOnNext(poll)) {
                                j2++;
                            }
                            i2++;
                            if (i2 == i3) {
                                i = i4;
                                this.f58534s.request(i2);
                                i2 = 0;
                            } else {
                                i = i4;
                            }
                            i4 = i;
                        }
                    } else {
                        spscArrayQueue.clear();
                        aVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                int i5 = i4;
                if (j2 == j) {
                    if (this.cancelled) {
                        spscArrayQueue.clear();
                        return;
                    } else if (this.done) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            spscArrayQueue.clear();
                            aVar.onError(th2);
                            this.worker.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            aVar.onComplete();
                            this.worker.dispose();
                            return;
                        }
                    }
                }
                if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                    this.requested.addAndGet(-j2);
                }
                int i6 = get();
                if (i6 == i5) {
                    this.consumed = i2;
                    i6 = addAndGet(-i5);
                    if (i6 == 0) {
                        return;
                    }
                }
                i4 = i6;
            }
        }
    }
}
