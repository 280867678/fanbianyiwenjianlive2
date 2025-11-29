package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableConcatMapSingle<T, R> extends Observable<R> {

    /* renamed from: a */
    public final Observable<T> f37851a;

    /* renamed from: b */
    public final Function<? super T, ? extends SingleSource<? extends R>> f37852b;

    /* renamed from: c */
    public final ErrorMode f37853c;

    /* renamed from: d */
    public final int f37854d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        if (!ScalarXMapZHelper.m5140b(this.f37851a, this.f37852b, observer)) {
            this.f37851a.mo4970a(new ConcatMapSingleMainObserver(observer, this.f37852b, this.f37854d, this.f37853c));
        }
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f37855a;

        /* renamed from: b */
        public final Function<? super T, ? extends SingleSource<? extends R>> f37856b;

        /* renamed from: c */
        public final AtomicThrowable f37857c = new AtomicThrowable();

        /* renamed from: d */
        public final ConcatMapSingleObserver<R> f37858d = new ConcatMapSingleObserver<>(this);

        /* renamed from: e */
        public final SimplePlainQueue<T> f37859e;

        /* renamed from: f */
        public final ErrorMode f37860f;

        /* renamed from: g */
        public Disposable f37861g;

        /* renamed from: h */
        public volatile boolean f37862h;

        /* renamed from: i */
        public volatile boolean f37863i;

        /* renamed from: j */
        public R f37864j;

        /* renamed from: k */
        public volatile int f37865k;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* renamed from: a */
            public final ConcatMapSingleMainObserver<?, R> f37866a;

            public ConcatMapSingleObserver(ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver) {
                this.f37866a = concatMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(R r) {
                this.f37866a.m5158b((ConcatMapSingleMainObserver<?, R>) r);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f37866a.m5157b(th);
            }

            /* renamed from: a */
            public void m5156a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapSingleMainObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.f37855a = observer;
            this.f37856b = function;
            this.f37860f = errorMode;
            this.f37859e = new SpscLinkedArrayQueue(i);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37861g, disposable)) {
                this.f37861g = disposable;
                this.f37855a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5158b(R r) {
            this.f37864j = r;
            this.f37865k = 2;
            m5159b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37862h = true;
            m5159b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37863i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f37859e.offer(t);
            m5159b();
        }

        /* renamed from: b */
        public void m5157b(Throwable th) {
            if (this.f37857c.m4696a(th)) {
                if (this.f37860f != ErrorMode.END) {
                    this.f37861g.mo124a();
                }
                this.f37865k = 0;
                m5159b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37857c.m4696a(th)) {
                if (this.f37860f == ErrorMode.IMMEDIATE) {
                    this.f37858d.m5156a();
                }
                this.f37862h = true;
                m5159b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: b */
        public void m5159b() {
            if (getAndIncrement() == 0) {
                Observer<? super R> observer = this.f37855a;
                ErrorMode errorMode = this.f37860f;
                SimplePlainQueue<T> simplePlainQueue = this.f37859e;
                AtomicThrowable atomicThrowable = this.f37857c;
                int i = 1;
                while (true) {
                    if (this.f37863i) {
                        simplePlainQueue.clear();
                        this.f37864j = null;
                    } else {
                        int i2 = this.f37865k;
                        if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i2 == 0))) {
                            boolean z = false;
                            if (i2 == 0) {
                                boolean z2 = this.f37862h;
                                T poll = simplePlainQueue.poll();
                                if (poll == null) {
                                    z = true;
                                }
                                if (z2 && z) {
                                    Throwable b = atomicThrowable.m4695b();
                                    if (b == null) {
                                        observer.mo115c();
                                        return;
                                    } else {
                                        observer.mo117a(b);
                                        return;
                                    }
                                } else if (!z) {
                                    try {
                                        SingleSource<? extends R> apply = this.f37856b.apply(poll);
                                        ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                                        SingleSource<? extends R> singleSource = apply;
                                        this.f37865k = 1;
                                        singleSource.mo5655a(this.f37858d);
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        this.f37861g.mo124a();
                                        simplePlainQueue.clear();
                                        atomicThrowable.m4696a(th);
                                        observer.mo117a(atomicThrowable.m4695b());
                                        return;
                                    }
                                }
                            } else if (i2 == 2) {
                                this.f37864j = null;
                                observer.mo118a((Observer<? super R>) ((R) this.f37864j));
                                this.f37865k = 0;
                            }
                        }
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
                simplePlainQueue.clear();
                this.f37864j = null;
                observer.mo117a(atomicThrowable.m4695b());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37863i = true;
            this.f37861g.mo124a();
            this.f37858d.m5156a();
            if (getAndIncrement() == 0) {
                this.f37859e.clear();
                this.f37864j = null;
            }
        }
    }
}
