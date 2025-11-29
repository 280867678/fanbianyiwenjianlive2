package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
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
public final class ObservableConcatMapMaybe<T, R> extends Observable<R> {

    /* renamed from: a */
    public final Observable<T> f37835a;

    /* renamed from: b */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f37836b;

    /* renamed from: c */
    public final ErrorMode f37837c;

    /* renamed from: d */
    public final int f37838d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        if (!ScalarXMapZHelper.m5141a(this.f37835a, this.f37836b, observer)) {
            this.f37835a.mo4970a(new ConcatMapMaybeMainObserver(observer, this.f37836b, this.f37838d, this.f37837c));
        }
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f37839a;

        /* renamed from: b */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f37840b;

        /* renamed from: c */
        public final AtomicThrowable f37841c = new AtomicThrowable();

        /* renamed from: d */
        public final ConcatMapMaybeObserver<R> f37842d = new ConcatMapMaybeObserver<>(this);

        /* renamed from: e */
        public final SimplePlainQueue<T> f37843e;

        /* renamed from: f */
        public final ErrorMode f37844f;

        /* renamed from: g */
        public Disposable f37845g;

        /* renamed from: h */
        public volatile boolean f37846h;

        /* renamed from: i */
        public volatile boolean f37847i;

        /* renamed from: j */
        public R f37848j;

        /* renamed from: k */
        public volatile int f37849k;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* renamed from: a */
            public final ConcatMapMaybeMainObserver<?, R> f37850a;

            public ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver) {
                this.f37850a = concatMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                this.f37850a.m5163b((ConcatMapMaybeMainObserver<?, R>) r);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37850a.m5162b(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37850a.m5161e();
            }

            /* renamed from: a */
            public void m5160a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapMaybeMainObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.f37839a = observer;
            this.f37840b = function;
            this.f37844f = errorMode;
            this.f37843e = new SpscLinkedArrayQueue(i);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37845g, disposable)) {
                this.f37845g = disposable;
                this.f37839a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5163b(R r) {
            this.f37848j = r;
            this.f37849k = 2;
            m5164b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37846h = true;
            m5164b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37847i;
        }

        /* renamed from: e */
        public void m5161e() {
            this.f37849k = 0;
            m5164b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f37843e.offer(t);
            m5164b();
        }

        /* renamed from: b */
        public void m5162b(Throwable th) {
            if (this.f37841c.m4696a(th)) {
                if (this.f37844f != ErrorMode.END) {
                    this.f37845g.mo124a();
                }
                this.f37849k = 0;
                m5164b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37841c.m4696a(th)) {
                if (this.f37844f == ErrorMode.IMMEDIATE) {
                    this.f37842d.m5160a();
                }
                this.f37846h = true;
                m5164b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: b */
        public void m5164b() {
            if (getAndIncrement() == 0) {
                Observer<? super R> observer = this.f37839a;
                ErrorMode errorMode = this.f37844f;
                SimplePlainQueue<T> simplePlainQueue = this.f37843e;
                AtomicThrowable atomicThrowable = this.f37841c;
                int i = 1;
                while (true) {
                    if (this.f37847i) {
                        simplePlainQueue.clear();
                        this.f37848j = null;
                    } else {
                        int i2 = this.f37849k;
                        if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i2 == 0))) {
                            boolean z = false;
                            if (i2 == 0) {
                                boolean z2 = this.f37846h;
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
                                        MaybeSource<? extends R> apply = this.f37840b.apply(poll);
                                        ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                                        MaybeSource<? extends R> maybeSource = apply;
                                        this.f37849k = 1;
                                        maybeSource.mo5723a(this.f37842d);
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        this.f37845g.mo124a();
                                        simplePlainQueue.clear();
                                        atomicThrowable.m4696a(th);
                                        observer.mo117a(atomicThrowable.m4695b());
                                        return;
                                    }
                                }
                            } else if (i2 == 2) {
                                this.f37848j = null;
                                observer.mo118a((Observer<? super R>) ((R) this.f37848j));
                                this.f37849k = 0;
                            }
                        }
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
                simplePlainQueue.clear();
                this.f37848j = null;
                observer.mo117a(atomicThrowable.m4695b());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37847i = true;
            this.f37845g.mo124a();
            this.f37842d.m5160a();
            if (getAndIncrement() == 0) {
                this.f37843e.clear();
                this.f37848j = null;
            }
        }
    }
}
