package io.reactivex.internal.operators.observable;

import f.a.a0.h;
import f.a.b0.f.a;
import f.a.m;
import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableCombineLatest<T, R> extends m<R> {

    /* renamed from: b  reason: collision with root package name */
    public final p<? extends T>[] f14847b;

    /* renamed from: c  reason: collision with root package name */
    public final Iterable<? extends p<? extends T>> f14848c;

    /* renamed from: d  reason: collision with root package name */
    public final h<? super Object[], ? extends R> f14849d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14850e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14851f;

    /* loaded from: classes2.dex */
    public static final class CombinerObserver<T, R> extends AtomicReference<b> implements r<T> {
        public static final long serialVersionUID = -4823716997131257941L;
        public final int index;
        public final LatestCoordinator<T, R> parent;

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i2) {
            this.parent = latestCoordinator;
            this.index = i2;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // f.a.r
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.parent.innerNext(this.index, t);
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* loaded from: classes2.dex */
    public static final class LatestCoordinator<T, R> extends AtomicInteger implements b {
        public static final long serialVersionUID = 8567835998786448817L;
        public int active;
        public volatile boolean cancelled;
        public final h<? super Object[], ? extends R> combiner;
        public int complete;
        public final boolean delayError;
        public volatile boolean done;
        public final r<? super R> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public Object[] latest;
        public final CombinerObserver<T, R>[] observers;
        public final a<Object[]> queue;

        public LatestCoordinator(r<? super R> rVar, h<? super Object[], ? extends R> hVar, int i2, int i3, boolean z) {
            this.downstream = rVar;
            this.combiner = hVar;
            this.delayError = z;
            this.latest = new Object[i2];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                combinerObserverArr[i4] = new CombinerObserver<>(this, i4);
            }
            this.observers = combinerObserverArr;
            this.queue = new a<>(i3);
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        public void clear(a<?> aVar) {
            synchronized (this) {
                this.latest = null;
            }
            aVar.clear();
        }

        @Override // f.a.y.b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear(this.queue);
                }
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                a<Object[]> aVar = this.queue;
                r<? super R> rVar = this.downstream;
                boolean z = this.delayError;
                int i2 = 1;
                while (!this.cancelled) {
                    if (z || this.errors.get() == null) {
                        boolean z2 = this.done;
                        Object[] poll = aVar.poll();
                        boolean z3 = poll == null;
                        if (z2 && z3) {
                            clear(aVar);
                            Throwable terminate = this.errors.terminate();
                            if (terminate == null) {
                                rVar.onComplete();
                                return;
                            } else {
                                rVar.onError(terminate);
                                return;
                            }
                        } else if (z3) {
                            i2 = addAndGet(-i2);
                            if (i2 == 0) {
                                return;
                            }
                        } else {
                            try {
                                Object obj = (Object) this.combiner.apply(poll);
                                f.a.b0.b.b.a(obj, "The combiner returned a null value");
                                rVar.onNext(obj);
                            } catch (Throwable th) {
                                f.a.z.a.b(th);
                                this.errors.addThrowable(th);
                                cancelSources();
                                clear(aVar);
                                rVar.onError(this.errors.terminate());
                                return;
                            }
                        }
                    } else {
                        cancelSources();
                        clear(aVar);
                        rVar.onError(this.errors.terminate());
                        return;
                    }
                }
                clear(aVar);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
            if (r2 == r0.length) goto L_0x0019;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void innerComplete(int r4) {
            /*
                r3 = this;
                monitor-enter(r3)
                java.lang.Object[] r0 = r3.latest     // Catch: all -> 0x0025
                if (r0 != 0) goto L_0x0007
                monitor-exit(r3)     // Catch: all -> 0x0025
                return
            L_0x0007:
                r4 = r0[r4]     // Catch: all -> 0x0025
                r1 = 1
                if (r4 != 0) goto L_0x000e
                r4 = 1
                goto L_0x000f
            L_0x000e:
                r4 = 0
            L_0x000f:
                if (r4 != 0) goto L_0x0019
                int r2 = r3.complete     // Catch: all -> 0x0025
                int r2 = r2 + r1
                r3.complete = r2     // Catch: all -> 0x0025
                int r0 = r0.length     // Catch: all -> 0x0025
                if (r2 != r0) goto L_0x001b
            L_0x0019:
                r3.done = r1     // Catch: all -> 0x0025
            L_0x001b:
                monitor-exit(r3)     // Catch: all -> 0x0025
                if (r4 == 0) goto L_0x0021
                r3.cancelSources()
            L_0x0021:
                r3.drain()
                return
            L_0x0025:
                r4 = move-exception
                monitor-exit(r3)     // Catch: all -> 0x0025
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerComplete(int):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L_0x0025;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void innerError(int r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                io.reactivex.internal.util.AtomicThrowable r0 = r2.errors
                boolean r0 = r0.addThrowable(r4)
                if (r0 == 0) goto L_0x0036
                boolean r4 = r2.delayError
                r0 = 1
                if (r4 == 0) goto L_0x002c
                monitor-enter(r2)
                java.lang.Object[] r4 = r2.latest     // Catch: all -> 0x0029
                if (r4 != 0) goto L_0x0014
                monitor-exit(r2)     // Catch: all -> 0x0029
                return
            L_0x0014:
                r3 = r4[r3]     // Catch: all -> 0x0029
                if (r3 != 0) goto L_0x001a
                r3 = 1
                goto L_0x001b
            L_0x001a:
                r3 = 0
            L_0x001b:
                if (r3 != 0) goto L_0x0025
                int r1 = r2.complete     // Catch: all -> 0x0029
                int r1 = r1 + r0
                r2.complete = r1     // Catch: all -> 0x0029
                int r4 = r4.length     // Catch: all -> 0x0029
                if (r1 != r4) goto L_0x0027
            L_0x0025:
                r2.done = r0     // Catch: all -> 0x0029
            L_0x0027:
                monitor-exit(r2)     // Catch: all -> 0x0029
                goto L_0x002d
            L_0x0029:
                r3 = move-exception
                monitor-exit(r2)     // Catch: all -> 0x0029
                throw r3
            L_0x002c:
                r3 = 1
            L_0x002d:
                if (r3 == 0) goto L_0x0032
                r2.cancelSources()
            L_0x0032:
                r2.drain()
                goto L_0x0039
            L_0x0036:
                f.a.e0.a.b(r4)
            L_0x0039:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerError(int, java.lang.Throwable):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void innerNext(int i2, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr != null) {
                    Object obj = objArr[i2];
                    int i3 = this.active;
                    if (obj == null) {
                        i3++;
                        this.active = i3;
                    }
                    objArr[i2] = t;
                    if (i3 == objArr.length) {
                        this.queue.offer(objArr.clone());
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        drain();
                    }
                }
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(p<? extends T>[] pVarArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i2 = 0; i2 < length && !this.done && !this.cancelled; i2++) {
                pVarArr[i2].a(combinerObserverArr[i2]);
            }
        }
    }

    public ObservableCombineLatest(p<? extends T>[] pVarArr, Iterable<? extends p<? extends T>> iterable, h<? super Object[], ? extends R> hVar, int i2, boolean z) {
        this.f14847b = pVarArr;
        this.f14848c = iterable;
        this.f14849d = hVar;
        this.f14850e = i2;
        this.f14851f = z;
    }

    @Override // f.a.m
    public void b(r<? super R> rVar) {
        int i2;
        p<? extends T>[] pVarArr = this.f14847b;
        if (pVarArr == null) {
            pVarArr = new p[8];
            i2 = 0;
            for (p<? extends T> pVar : this.f14848c) {
                if (i2 == pVarArr.length) {
                    p<? extends T>[] pVarArr2 = new p[(i2 >> 2) + i2];
                    System.arraycopy(pVarArr, 0, pVarArr2, 0, i2);
                    pVarArr = pVarArr2;
                }
                i2++;
                pVarArr[i2] = pVar;
            }
        } else {
            i2 = pVarArr.length;
        }
        if (i2 == 0) {
            EmptyDisposable.complete(rVar);
        } else {
            new LatestCoordinator(rVar, this.f14849d, i2, this.f14850e, this.f14851f).subscribe(pVarArr);
        }
    }
}
