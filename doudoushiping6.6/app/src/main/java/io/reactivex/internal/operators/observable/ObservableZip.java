package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableZip<T, R> extends AbstractC18590z<R> {

    /* renamed from: a */
    final AbstractC17740ae<? extends T>[] f58039a;

    /* renamed from: b */
    final Iterable<? extends AbstractC17740ae<? extends T>> f58040b;

    /* renamed from: c */
    final AbstractC17774h<? super Object[], ? extends R> f58041c;

    /* renamed from: d */
    final int f58042d;

    /* renamed from: e */
    final boolean f58043e;

    public ObservableZip(AbstractC17740ae<? extends T>[] aeVarArr, Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, int i, boolean z) {
        this.f58039a = aeVarArr;
        this.f58040b = iterable;
        this.f58041c = hVar;
        this.f58042d = i;
        this.f58043e = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super R> agVar) {
        int i;
        AbstractC17740ae<? extends T>[] aeVarArr = this.f58039a;
        if (aeVarArr == null) {
            aeVarArr = new AbstractC18590z[8];
            i = 0;
            for (AbstractC17740ae<? extends T> aeVar : this.f58040b) {
                if (i == aeVarArr.length) {
                    AbstractC17740ae<? extends T>[] aeVarArr2 = new AbstractC17740ae[(i >> 2) + i];
                    System.arraycopy(aeVarArr, 0, aeVarArr2, 0, i);
                    aeVarArr = aeVarArr2;
                }
                i++;
                aeVarArr[i] = aeVar;
            }
        } else {
            i = aeVarArr.length;
        }
        if (i == 0) {
            EmptyDisposable.complete(agVar);
        } else {
            new ZipCoordinator(agVar, this.f58041c, i, this.f58043e).subscribe(aeVarArr, this.f58042d);
        }
    }

    /* loaded from: classes.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = 2983708048395377667L;
        final AbstractC17742ag<? super R> actual;
        volatile boolean cancelled;
        final boolean delayError;
        final C18237a<T, R>[] observers;
        final T[] row;
        final AbstractC17774h<? super Object[], ? extends R> zipper;

        ZipCoordinator(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super Object[], ? extends R> hVar, int i, boolean z) {
            this.actual = agVar;
            this.zipper = hVar;
            this.observers = new C18237a[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        public void subscribe(AbstractC17740ae<? extends T>[] aeVarArr, int i) {
            C18237a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                aVarArr[i2] = new C18237a<>(this, i);
            }
            lazySet(0);
            this.actual.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
                aeVarArr[i3].subscribe(aVarArr[i3]);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void cancel() {
            clear();
            cancelSources();
        }

        void cancelSources() {
            for (C18237a<T, R> aVar : this.observers) {
                aVar.m16724a();
            }
        }

        void clear() {
            for (C18237a<T, R> aVar : this.observers) {
                aVar.f58045b.clear();
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() == 0) {
                C18237a<T, R>[] aVarArr = this.observers;
                AbstractC17742ag<? super R> agVar = this.actual;
                T[] tArr = this.row;
                boolean z = this.delayError;
                int i = 1;
                while (true) {
                    int i2 = 0;
                    int i3 = 0;
                    for (C18237a<T, R> aVar : aVarArr) {
                        if (tArr[i3] == null) {
                            boolean z2 = aVar.f58046c;
                            T poll = aVar.f58045b.poll();
                            boolean z3 = poll == null;
                            if (checkTerminated(z2, z3, agVar, z, aVar)) {
                                return;
                            }
                            if (!z3) {
                                tArr[i3] = poll;
                            } else {
                                i2++;
                            }
                        } else if (aVar.f58046c && !z && (th = aVar.f58047d) != null) {
                            cancel();
                            agVar.onError(th);
                            return;
                        }
                        i3++;
                    }
                    if (i2 != 0) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        try {
                            agVar.onNext((Object) C17871a.m16931a(this.zipper.apply(tArr.clone()), "The zipper returned a null value"));
                            Arrays.fill(tArr, (Object) null);
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            cancel();
                            agVar.onError(th2);
                            return;
                        }
                    }
                }
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC17742ag<? super R> agVar, boolean z3, C18237a<?, ?> aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = aVar.f58047d;
                    if (th != null) {
                        cancel();
                        agVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        cancel();
                        agVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = aVar.f58047d;
                    cancel();
                    if (th2 != null) {
                        agVar.onError(th2);
                    } else {
                        agVar.onComplete();
                    }
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableZip$a */
    /* loaded from: classes.dex */
    public static final class C18237a<T, R> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final ZipCoordinator<T, R> f58044a;

        /* renamed from: b */
        final C18470a<T> f58045b;

        /* renamed from: c */
        volatile boolean f58046c;

        /* renamed from: d */
        Throwable f58047d;

        /* renamed from: e */
        final AtomicReference<AbstractC17789b> f58048e = new AtomicReference<>();

        C18237a(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.f58044a = zipCoordinator;
            this.f58045b = new C18470a<>(i);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.f58048e, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58045b.offer(t);
            this.f58044a.drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58047d = th;
            this.f58046c = true;
            this.f58044a.drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58046c = true;
            this.f58044a.drain();
        }

        /* renamed from: a */
        public void m16724a() {
            DisposableHelper.dispose(this.f58048e);
        }
    }
}
