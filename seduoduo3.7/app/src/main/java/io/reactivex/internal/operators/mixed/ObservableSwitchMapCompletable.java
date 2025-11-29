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
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSwitchMapCompletable<T> extends Completable {

    /* renamed from: a */
    public final Observable<T> f37867a;

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f37868b;

    /* renamed from: c */
    public final boolean f37869c;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        if (!ScalarXMapZHelper.m5142a(this.f37867a, this.f37868b, completableObserver)) {
            this.f37867a.mo4970a(new SwitchMapCompletableObserver(completableObserver, this.f37868b, this.f37869c));
        }
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapCompletableObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final SwitchMapInnerObserver f37870a = new SwitchMapInnerObserver(null);

        /* renamed from: b */
        public final CompletableObserver f37871b;

        /* renamed from: c */
        public final Function<? super T, ? extends CompletableSource> f37872c;

        /* renamed from: d */
        public final boolean f37873d;

        /* renamed from: e */
        public final AtomicThrowable f37874e = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicReference<SwitchMapInnerObserver> f37875f = new AtomicReference<>();

        /* renamed from: g */
        public volatile boolean f37876g;

        /* renamed from: h */
        public Disposable f37877h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final SwitchMapCompletableObserver<?> f37878a;

            public SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.f37878a = switchMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f37878a.m5155a(this);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f37878a.m5154a(this, th);
            }

            /* renamed from: a */
            public void m5152a() {
                DisposableHelper.m5617a(this);
            }
        }

        public SwitchMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.f37871b = completableObserver;
            this.f37872c = function;
            this.f37873d = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37877h, disposable)) {
                this.f37877h = disposable;
                this.f37871b.mo4508a(this);
            }
        }

        /* renamed from: b */
        public void m5153b() {
            SwitchMapInnerObserver andSet = this.f37875f.getAndSet(f37870a);
            if (andSet != null && andSet != f37870a) {
                andSet.m5152a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37876g = true;
            if (this.f37875f.get() == null) {
                Throwable b = this.f37874e.m4695b();
                if (b == null) {
                    this.f37871b.mo4503c();
                } else {
                    this.f37871b.mo4506a(b);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37875f.get() == f37870a;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                CompletableSource apply = this.f37872c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = apply;
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f37875f.get();
                    if (switchMapInnerObserver == f37870a) {
                        return;
                    }
                } while (!this.f37875f.compareAndSet(switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.m5152a();
                }
                completableSource.mo5750a(switchMapInnerObserver2);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37877h.mo124a();
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f37874e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f37873d) {
                mo115c();
            } else {
                m5153b();
                Throwable b = this.f37874e.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37871b.mo4506a(b);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37877h.mo124a();
            m5153b();
        }

        /* renamed from: a */
        public void m5154a(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (!this.f37875f.compareAndSet(switchMapInnerObserver, null) || !this.f37874e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f37873d) {
                mo124a();
                Throwable b = this.f37874e.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37871b.mo4506a(b);
                }
            } else if (this.f37876g) {
                this.f37871b.mo4506a(this.f37874e.m4695b());
            }
        }

        /* renamed from: a */
        public void m5155a(SwitchMapInnerObserver switchMapInnerObserver) {
            if (this.f37875f.compareAndSet(switchMapInnerObserver, null) && this.f37876g) {
                Throwable b = this.f37874e.m4695b();
                if (b == null) {
                    this.f37871b.mo4503c();
                } else {
                    this.f37871b.mo4506a(b);
                }
            }
        }
    }
}
