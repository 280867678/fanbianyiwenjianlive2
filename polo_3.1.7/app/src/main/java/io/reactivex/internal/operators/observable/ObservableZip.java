package io.reactivex.internal.operators.observable;

import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableZip<T, R> extends m<R> {

    /* renamed from: b  reason: collision with root package name */
    public final p<? extends T>[] f14910b;

    /* renamed from: c  reason: collision with root package name */
    public final Iterable<? extends p<? extends T>> f14911c;

    /* renamed from: d  reason: collision with root package name */
    public final h<? super Object[], ? extends R> f14912d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14913e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14914f;

    /* loaded from: classes2.dex */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements b {
        public static final long serialVersionUID = 2983708048395377667L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public final r<? super R> downstream;
        public final a<T, R>[] observers;
        public final T[] row;
        public final h<? super Object[], ? extends R> zipper;

        public ZipCoordinator(r<? super R> rVar, h<? super Object[], ? extends R> hVar, int i2, boolean z) {
            this.downstream = rVar;
            this.zipper = hVar;
            this.observers = new a[i2];
            this.row = (T[]) new Object[i2];
            this.delayError = z;
        }

        public void cancel() {
            clear();
            cancelSources();
        }

        public void cancelSources() {
            for (a<T, R> aVar : this.observers) {
                aVar.a();
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, r<? super R> rVar, boolean z3, a<?, ?> aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = aVar.f14918e;
                    if (th != null) {
                        this.cancelled = true;
                        cancel();
                        rVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        this.cancelled = true;
                        cancel();
                        rVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = aVar.f14918e;
                    this.cancelled = true;
                    cancel();
                    if (th2 != null) {
                        rVar.onError(th2);
                    } else {
                        rVar.onComplete();
                    }
                    return true;
                }
            }
        }

        public void clear() {
            for (a<T, R> aVar : this.observers) {
                aVar.f14916c.clear();
            }
        }

        @Override // f.a.y.b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear();
                }
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() == 0) {
                a<T, R>[] aVarArr = this.observers;
                r<? super R> rVar = this.downstream;
                T[] tArr = this.row;
                boolean z = this.delayError;
                int i2 = 1;
                while (true) {
                    int i3 = 0;
                    int i4 = 0;
                    for (a<T, R> aVar : aVarArr) {
                        if (tArr[i4] == null) {
                            boolean z2 = aVar.f14917d;
                            T poll = aVar.f14916c.poll();
                            boolean z3 = poll == null;
                            if (checkTerminated(z2, z3, rVar, z, aVar)) {
                                return;
                            }
                            if (!z3) {
                                tArr[i4] = poll;
                            } else {
                                i3++;
                            }
                        } else if (aVar.f14917d && !z && (th = aVar.f14918e) != null) {
                            this.cancelled = true;
                            cancel();
                            rVar.onError(th);
                            return;
                        }
                        i4++;
                    }
                    if (i3 != 0) {
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else {
                        try {
                            Object obj = (Object) this.zipper.apply(tArr.clone());
                            f.a.b0.b.b.a(obj, "The zipper returned a null value");
                            rVar.onNext(obj);
                            Arrays.fill(tArr, (Object) null);
                        } catch (Throwable th2) {
                            f.a.z.a.b(th2);
                            cancel();
                            rVar.onError(th2);
                            return;
                        }
                    }
                }
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(p<? extends T>[] pVarArr, int i2) {
            a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                aVarArr[i3] = new a<>(this, i2);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i4 = 0; i4 < length && !this.cancelled; i4++) {
                pVarArr[i4].a(aVarArr[i4]);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class a<T, R> implements r<T> {

        /* renamed from: b  reason: collision with root package name */
        public final ZipCoordinator<T, R> f14915b;

        /* renamed from: c  reason: collision with root package name */
        public final f.a.b0.f.a<T> f14916c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14917d;

        /* renamed from: e  reason: collision with root package name */
        public Throwable f14918e;

        /* renamed from: f  reason: collision with root package name */
        public final AtomicReference<b> f14919f = new AtomicReference<>();

        public a(ZipCoordinator<T, R> zipCoordinator, int i2) {
            this.f14915b = zipCoordinator;
            this.f14916c = new f.a.b0.f.a<>(i2);
        }

        public void a() {
            DisposableHelper.dispose(this.f14919f);
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14917d = true;
            this.f14915b.drain();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14918e = th;
            this.f14917d = true;
            this.f14915b.drain();
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.f14916c.offer(t);
            this.f14915b.drain();
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.f14919f, bVar);
        }
    }

    public ObservableZip(p<? extends T>[] pVarArr, Iterable<? extends p<? extends T>> iterable, h<? super Object[], ? extends R> hVar, int i2, boolean z) {
        this.f14910b = pVarArr;
        this.f14911c = iterable;
        this.f14912d = hVar;
        this.f14913e = i2;
        this.f14914f = z;
    }

    @Override // f.a.m
    public void b(r<? super R> rVar) {
        int i2;
        p<? extends T>[] pVarArr = this.f14910b;
        if (pVarArr == null) {
            pVarArr = new p[8];
            i2 = 0;
            for (p<? extends T> pVar : this.f14911c) {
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
            new ZipCoordinator(rVar, this.f14912d, i2, this.f14914f).subscribe(pVarArr, this.f14913e);
        }
    }
}
