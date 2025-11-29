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
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSwitchMapMaybe<T, R> extends Observable<R> {

    /* renamed from: a */
    public final Observable<T> f37879a;

    /* renamed from: b */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f37880b;

    /* renamed from: c */
    public final boolean f37881c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        if (!ScalarXMapZHelper.m5141a(this.f37879a, this.f37880b, observer)) {
            this.f37879a.mo4970a(new SwitchMapMaybeMainObserver(observer, this.f37880b, this.f37881c));
        }
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final SwitchMapMaybeObserver<Object> f37882a = new SwitchMapMaybeObserver<>(null);

        /* renamed from: b */
        public final Observer<? super R> f37883b;

        /* renamed from: c */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f37884c;

        /* renamed from: d */
        public final boolean f37885d;

        /* renamed from: e */
        public final AtomicThrowable f37886e = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicReference<SwitchMapMaybeObserver<R>> f37887f = new AtomicReference<>();

        /* renamed from: g */
        public Disposable f37888g;

        /* renamed from: h */
        public volatile boolean f37889h;

        /* renamed from: i */
        public volatile boolean f37890i;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* renamed from: a */
            public final SwitchMapMaybeMainObserver<?, R> f37891a;

            /* renamed from: b */
            public volatile R f37892b;

            public SwitchMapMaybeObserver(SwitchMapMaybeMainObserver<?, R> switchMapMaybeMainObserver) {
                this.f37891a = switchMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                this.f37892b = r;
                this.f37891a.m5148e();
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37891a.m5150a(this, th);
            }

            /* renamed from: a */
            public void m5147a() {
                DisposableHelper.m5617a(this);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37891a.m5151a((SwitchMapMaybeObserver) this);
            }
        }

        public SwitchMapMaybeMainObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.f37883b = observer;
            this.f37884c = function;
            this.f37885d = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37888g, disposable)) {
                this.f37888g = disposable;
                this.f37883b.mo119a((Disposable) this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5149b() {
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = (SwitchMapMaybeObserver) this.f37887f.getAndSet(f37882a);
            if (switchMapMaybeObserver != null && switchMapMaybeObserver != f37882a) {
                switchMapMaybeObserver.m5147a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37889h = true;
            m5148e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37890i;
        }

        /* renamed from: e */
        public void m5148e() {
            if (getAndIncrement() == 0) {
                Observer<? super R> observer = this.f37883b;
                AtomicThrowable atomicThrowable = this.f37886e;
                AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.f37887f;
                int i = 1;
                while (!this.f37890i) {
                    if (atomicThrowable.get() == null || this.f37885d) {
                        boolean z = this.f37889h;
                        SwitchMapMaybeObserver<R> switchMapMaybeObserver = atomicReference.get();
                        boolean z2 = switchMapMaybeObserver == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b != null) {
                                observer.mo117a(b);
                                return;
                            } else {
                                observer.mo115c();
                                return;
                            }
                        } else if (z2 || switchMapMaybeObserver.f37892b == null) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            atomicReference.compareAndSet(switchMapMaybeObserver, null);
                            observer.mo118a((Observer<? super R>) ((R) switchMapMaybeObserver.f37892b));
                        }
                    } else {
                        observer.mo117a(atomicThrowable.m4695b());
                        return;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            SwitchMapMaybeObserver<R> switchMapMaybeObserver;
            SwitchMapMaybeObserver<R> switchMapMaybeObserver2 = this.f37887f.get();
            if (switchMapMaybeObserver2 != null) {
                switchMapMaybeObserver2.m5147a();
            }
            try {
                MaybeSource<? extends R> apply = this.f37884c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = apply;
                SwitchMapMaybeObserver<R> switchMapMaybeObserver3 = new SwitchMapMaybeObserver<>(this);
                do {
                    switchMapMaybeObserver = this.f37887f.get();
                    if (switchMapMaybeObserver == f37882a) {
                        return;
                    }
                } while (!this.f37887f.compareAndSet(switchMapMaybeObserver, switchMapMaybeObserver3));
                maybeSource.mo5723a(switchMapMaybeObserver3);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37888g.mo124a();
                this.f37887f.getAndSet(f37882a);
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37886e.m4696a(th)) {
                if (!this.f37885d) {
                    m5149b();
                }
                this.f37889h = true;
                m5148e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37890i = true;
            this.f37888g.mo124a();
            m5149b();
        }

        /* renamed from: a */
        public void m5150a(SwitchMapMaybeObserver<R> switchMapMaybeObserver, Throwable th) {
            if (!this.f37887f.compareAndSet(switchMapMaybeObserver, null) || !this.f37886e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f37885d) {
                this.f37888g.mo124a();
                m5149b();
            }
            m5148e();
        }

        /* renamed from: a */
        public void m5151a(SwitchMapMaybeObserver<R> switchMapMaybeObserver) {
            if (this.f37887f.compareAndSet(switchMapMaybeObserver, null)) {
                m5148e();
            }
        }
    }
}
