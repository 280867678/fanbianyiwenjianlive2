package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableConcatMapCompletable<T> extends Completable {

    /* renamed from: a */
    public final Observable<T> f37819a;

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f37820b;

    /* renamed from: c */
    public final ErrorMode f37821c;

    /* renamed from: d */
    public final int f37822d;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        if (!ScalarXMapZHelper.m5142a(this.f37819a, this.f37820b, completableObserver)) {
            this.f37819a.mo4970a(new ConcatMapCompletableObserver(completableObserver, this.f37820b, this.f37821c, this.f37822d));
        }
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f37823a;

        /* renamed from: b */
        public final Function<? super T, ? extends CompletableSource> f37824b;

        /* renamed from: c */
        public final ErrorMode f37825c;

        /* renamed from: d */
        public final AtomicThrowable f37826d = new AtomicThrowable();

        /* renamed from: e */
        public final ConcatMapInnerObserver f37827e = new ConcatMapInnerObserver(this);

        /* renamed from: f */
        public final int f37828f;

        /* renamed from: g */
        public SimpleQueue<T> f37829g;

        /* renamed from: h */
        public Disposable f37830h;

        /* renamed from: i */
        public volatile boolean f37831i;

        /* renamed from: j */
        public volatile boolean f37832j;

        /* renamed from: k */
        public volatile boolean f37833k;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final ConcatMapCompletableObserver<?> f37834a;

            public ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.f37834a = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f37834a.m5166e();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f37834a.m5167b(th);
            }

            /* renamed from: a */
            public void m5165a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
            this.f37823a = completableObserver;
            this.f37824b = function;
            this.f37825c = errorMode;
            this.f37828f = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37830h, disposable)) {
                this.f37830h = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int a = queueDisposable.mo4461a(3);
                    if (a == 1) {
                        this.f37829g = queueDisposable;
                        this.f37832j = true;
                        this.f37823a.mo4508a(this);
                        m5168b();
                        return;
                    } else if (a == 2) {
                        this.f37829g = queueDisposable;
                        this.f37823a.mo4508a(this);
                        return;
                    }
                }
                this.f37829g = new SpscLinkedArrayQueue(this.f37828f);
                this.f37823a.mo4508a(this);
            }
        }

        /* renamed from: b */
        public void m5167b(Throwable th) {
            if (!this.f37826d.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f37825c == ErrorMode.IMMEDIATE) {
                this.f37833k = true;
                this.f37830h.mo124a();
                Throwable b = this.f37826d.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37823a.mo4506a(b);
                }
                if (getAndIncrement() == 0) {
                    this.f37829g.clear();
                }
            } else {
                this.f37831i = false;
                m5168b();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37832j = true;
            m5168b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37833k;
        }

        /* renamed from: e */
        public void m5166e() {
            this.f37831i = false;
            m5168b();
        }

        /* renamed from: b */
        public void m5168b() {
            boolean z;
            if (getAndIncrement() == 0) {
                AtomicThrowable atomicThrowable = this.f37826d;
                ErrorMode errorMode = this.f37825c;
                while (!this.f37833k) {
                    if (!this.f37831i) {
                        if (errorMode != ErrorMode.BOUNDARY || atomicThrowable.get() == null) {
                            boolean z2 = this.f37832j;
                            CompletableSource completableSource = null;
                            try {
                                T poll = this.f37829g.poll();
                                if (poll != null) {
                                    CompletableSource apply = this.f37824b.apply(poll);
                                    ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                                    completableSource = apply;
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z2 && z) {
                                    this.f37833k = true;
                                    Throwable b = atomicThrowable.m4695b();
                                    if (b != null) {
                                        this.f37823a.mo4506a(b);
                                        return;
                                    } else {
                                        this.f37823a.mo4503c();
                                        return;
                                    }
                                } else if (!z) {
                                    this.f37831i = true;
                                    completableSource.mo5750a(this.f37827e);
                                }
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                this.f37833k = true;
                                this.f37829g.clear();
                                this.f37830h.mo124a();
                                atomicThrowable.m4696a(th);
                                this.f37823a.mo4506a(atomicThrowable.m4695b());
                                return;
                            }
                        } else {
                            this.f37833k = true;
                            this.f37829g.clear();
                            this.f37823a.mo4506a(atomicThrowable.m4695b());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.f37829g.clear();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (t != null) {
                this.f37829g.offer(t);
            }
            m5168b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f37826d.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f37825c == ErrorMode.IMMEDIATE) {
                this.f37833k = true;
                this.f37827e.m5165a();
                Throwable b = this.f37826d.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37823a.mo4506a(b);
                }
                if (getAndIncrement() == 0) {
                    this.f37829g.clear();
                }
            } else {
                this.f37832j = true;
                m5168b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37833k = true;
            this.f37830h.mo124a();
            this.f37827e.m5165a();
            if (getAndIncrement() == 0) {
                this.f37829g.clear();
            }
        }
    }
}
