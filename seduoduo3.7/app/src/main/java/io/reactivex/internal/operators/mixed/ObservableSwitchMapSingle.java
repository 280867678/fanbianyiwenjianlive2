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
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSwitchMapSingle<T, R> extends Observable<R> {

    /* renamed from: a */
    public final Observable<T> f37893a;

    /* renamed from: b */
    public final Function<? super T, ? extends SingleSource<? extends R>> f37894b;

    /* renamed from: c */
    public final boolean f37895c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        if (!ScalarXMapZHelper.m5140b(this.f37893a, this.f37894b, observer)) {
            this.f37893a.mo4970a(new SwitchMapSingleMainObserver(observer, this.f37894b, this.f37895c));
        }
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final SwitchMapSingleObserver<Object> f37896a = new SwitchMapSingleObserver<>(null);

        /* renamed from: b */
        public final Observer<? super R> f37897b;

        /* renamed from: c */
        public final Function<? super T, ? extends SingleSource<? extends R>> f37898c;

        /* renamed from: d */
        public final boolean f37899d;

        /* renamed from: e */
        public final AtomicThrowable f37900e = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicReference<SwitchMapSingleObserver<R>> f37901f = new AtomicReference<>();

        /* renamed from: g */
        public Disposable f37902g;

        /* renamed from: h */
        public volatile boolean f37903h;

        /* renamed from: i */
        public volatile boolean f37904i;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* renamed from: a */
            public final SwitchMapSingleMainObserver<?, R> f37905a;

            /* renamed from: b */
            public volatile R f37906b;

            public SwitchMapSingleObserver(SwitchMapSingleMainObserver<?, R> switchMapSingleMainObserver) {
                this.f37905a = switchMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(R r) {
                this.f37906b = r;
                this.f37905a.m5144e();
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f37905a.m5146a(this, th);
            }

            /* renamed from: a */
            public void m5143a() {
                DisposableHelper.m5617a(this);
            }
        }

        public SwitchMapSingleMainObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
            this.f37897b = observer;
            this.f37898c = function;
            this.f37899d = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37902g, disposable)) {
                this.f37902g = disposable;
                this.f37897b.mo119a((Disposable) this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5145b() {
            SwitchMapSingleObserver<Object> switchMapSingleObserver = (SwitchMapSingleObserver) this.f37901f.getAndSet(f37896a);
            if (switchMapSingleObserver != null && switchMapSingleObserver != f37896a) {
                switchMapSingleObserver.m5143a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37903h = true;
            m5144e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37904i;
        }

        /* renamed from: e */
        public void m5144e() {
            if (getAndIncrement() == 0) {
                Observer<? super R> observer = this.f37897b;
                AtomicThrowable atomicThrowable = this.f37900e;
                AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.f37901f;
                int i = 1;
                while (!this.f37904i) {
                    if (atomicThrowable.get() == null || this.f37899d) {
                        boolean z = this.f37903h;
                        SwitchMapSingleObserver<R> switchMapSingleObserver = atomicReference.get();
                        boolean z2 = switchMapSingleObserver == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b != null) {
                                observer.mo117a(b);
                                return;
                            } else {
                                observer.mo115c();
                                return;
                            }
                        } else if (z2 || switchMapSingleObserver.f37906b == null) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            atomicReference.compareAndSet(switchMapSingleObserver, null);
                            observer.mo118a((Observer<? super R>) ((R) switchMapSingleObserver.f37906b));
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
            SwitchMapSingleObserver<R> switchMapSingleObserver;
            SwitchMapSingleObserver<R> switchMapSingleObserver2 = this.f37901f.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.m5143a();
            }
            try {
                SingleSource<? extends R> apply = this.f37898c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                SingleSource<? extends R> singleSource = apply;
                SwitchMapSingleObserver<R> switchMapSingleObserver3 = new SwitchMapSingleObserver<>(this);
                do {
                    switchMapSingleObserver = this.f37901f.get();
                    if (switchMapSingleObserver == f37896a) {
                        return;
                    }
                } while (!this.f37901f.compareAndSet(switchMapSingleObserver, switchMapSingleObserver3));
                singleSource.mo5655a(switchMapSingleObserver3);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37902g.mo124a();
                this.f37901f.getAndSet(f37896a);
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37900e.m4696a(th)) {
                if (!this.f37899d) {
                    m5145b();
                }
                this.f37903h = true;
                m5144e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37904i = true;
            this.f37902g.mo124a();
            m5145b();
        }

        /* renamed from: a */
        public void m5146a(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th) {
            if (!this.f37901f.compareAndSet(switchMapSingleObserver, null) || !this.f37900e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f37899d) {
                this.f37902g.mo124a();
                m5145b();
            }
            m5144e();
        }
    }
}
