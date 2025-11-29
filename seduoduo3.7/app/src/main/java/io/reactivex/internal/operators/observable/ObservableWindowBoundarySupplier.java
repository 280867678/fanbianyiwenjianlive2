package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableWindowBoundarySupplier<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* renamed from: b */
    public final Callable<? extends ObservableSource<B>> f39079b;

    /* renamed from: c */
    public final int f39080c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Observable<T>> observer) {
        this.f37911a.mo4970a(new WindowBoundaryMainObserver(observer, this.f39080c, this.f39079b));
    }

    /* loaded from: classes2.dex */
    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public static final WindowBoundaryInnerObserver<Object, Object> f39083a = new WindowBoundaryInnerObserver<>(null);

        /* renamed from: b */
        public static final Object f39084b = new Object();

        /* renamed from: c */
        public final Observer<? super Observable<T>> f39085c;

        /* renamed from: d */
        public final int f39086d;

        /* renamed from: e */
        public final AtomicReference<WindowBoundaryInnerObserver<T, B>> f39087e = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicInteger f39088f = new AtomicInteger(1);

        /* renamed from: g */
        public final MpscLinkedQueue<Object> f39089g = new MpscLinkedQueue<>();

        /* renamed from: h */
        public final AtomicThrowable f39090h = new AtomicThrowable();

        /* renamed from: i */
        public final AtomicBoolean f39091i = new AtomicBoolean();

        /* renamed from: j */
        public final Callable<? extends ObservableSource<B>> f39092j;

        /* renamed from: k */
        public Disposable f39093k;

        /* renamed from: l */
        public volatile boolean f39094l;

        /* renamed from: m */
        public UnicastSubject<T> f39095m;

        public WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, int i, Callable<? extends ObservableSource<B>> callable) {
            this.f39085c = observer;
            this.f39086d = i;
            this.f39092j = callable;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39093k, disposable)) {
                this.f39093k = disposable;
                this.f39085c.mo119a((Disposable) this);
                this.f39089g.offer(f39084b);
                m4904e();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m4906b() {
            Disposable disposable = (Disposable) this.f39087e.getAndSet(f39083a);
            if (disposable != null && disposable != f39083a) {
                disposable.mo124a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            m4906b();
            this.f39094l = true;
            m4904e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39091i.get();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: e */
        public void m4904e() {
            if (getAndIncrement() == 0) {
                Observer<? super Observable<T>> observer = this.f39085c;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.f39089g;
                AtomicThrowable atomicThrowable = this.f39090h;
                int i = 1;
                while (this.f39088f.get() != 0) {
                    UnicastSubject<T> unicastSubject = this.f39095m;
                    boolean z = this.f39094l;
                    if (!z || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b == null) {
                                if (unicastSubject != 0) {
                                    this.f39095m = null;
                                    unicastSubject.mo115c();
                                }
                                observer.mo115c();
                                return;
                            }
                            if (unicastSubject != 0) {
                                this.f39095m = null;
                                unicastSubject.mo117a(b);
                            }
                            observer.mo117a(b);
                            return;
                        } else if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else if (poll != f39084b) {
                            unicastSubject.mo118a((UnicastSubject<T>) poll);
                        } else {
                            if (unicastSubject != 0) {
                                this.f39095m = null;
                                unicastSubject.mo115c();
                            }
                            if (!this.f39091i.get()) {
                                UnicastSubject<T> a = UnicastSubject.m4470a(this.f39086d, this);
                                this.f39095m = a;
                                this.f39088f.getAndIncrement();
                                try {
                                    ObservableSource<B> call = this.f39092j.call();
                                    ObjectHelper.m5573a(call, "The other Callable returned a null ObservableSource");
                                    ObservableSource<B> observableSource = call;
                                    WindowBoundaryInnerObserver<T, B> windowBoundaryInnerObserver = new WindowBoundaryInnerObserver<>(this);
                                    if (this.f39087e.compareAndSet(null, windowBoundaryInnerObserver)) {
                                        observableSource.mo4970a(windowBoundaryInnerObserver);
                                        observer.mo118a(a);
                                    }
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    atomicThrowable.m4696a(th);
                                    this.f39094l = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable b2 = atomicThrowable.m4695b();
                        if (unicastSubject != 0) {
                            this.f39095m = null;
                            unicastSubject.mo117a(b2);
                        }
                        observer.mo117a(b2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.f39095m = null;
            }
        }

        /* renamed from: f */
        public void m4903f() {
            this.f39093k.mo124a();
            this.f39094l = true;
            m4904e();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f39088f.decrementAndGet() == 0) {
                this.f39093k.mo124a();
            }
        }

        /* renamed from: b */
        public void m4905b(Throwable th) {
            this.f39093k.mo124a();
            if (this.f39090h.m4696a(th)) {
                this.f39094l = true;
                m4904e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f39089g.offer(t);
            m4904e();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            m4906b();
            if (this.f39090h.m4696a(th)) {
                this.f39094l = true;
                m4904e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f39091i.compareAndSet(false, true)) {
                m4906b();
                if (this.f39088f.decrementAndGet() == 0) {
                    this.f39093k.mo124a();
                }
            }
        }

        /* renamed from: a */
        public void m4907a(WindowBoundaryInnerObserver<T, B> windowBoundaryInnerObserver) {
            this.f39087e.compareAndSet(windowBoundaryInnerObserver, null);
            this.f39089g.offer(f39084b);
            m4904e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {

        /* renamed from: b */
        public final WindowBoundaryMainObserver<T, B> f39081b;

        /* renamed from: c */
        public boolean f39082c;

        public WindowBoundaryInnerObserver(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.f39081b = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(B b) {
            if (!this.f39082c) {
                this.f39082c = true;
                mo124a();
                this.f39081b.m4907a((WindowBoundaryInnerObserver) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f39082c) {
                this.f39082c = true;
                this.f39081b.m4903f();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f39082c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39082c = true;
            this.f39081b.m4905b(th);
        }
    }
}
