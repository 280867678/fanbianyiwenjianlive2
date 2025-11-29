package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableWindowBoundary<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* renamed from: b */
    public final ObservableSource<B> f39046b;

    /* renamed from: c */
    public final int f39047c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Observable<T>> observer) {
        WindowBoundaryMainObserver windowBoundaryMainObserver = new WindowBoundaryMainObserver(observer, this.f39047c);
        observer.mo119a((Disposable) windowBoundaryMainObserver);
        this.f39046b.mo4970a(windowBoundaryMainObserver.f39053d);
        this.f37911a.mo4970a(windowBoundaryMainObserver);
    }

    /* loaded from: classes2.dex */
    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {

        /* renamed from: b */
        public final WindowBoundaryMainObserver<T, B> f39048b;

        /* renamed from: c */
        public boolean f39049c;

        public WindowBoundaryInnerObserver(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.f39048b = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(B b) {
            if (!this.f39049c) {
                this.f39048b.m4913f();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f39049c) {
                this.f39049c = true;
                this.f39048b.m4914e();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f39049c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39049c = true;
            this.f39048b.m4915b(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public static final Object f39050a = new Object();

        /* renamed from: b */
        public final Observer<? super Observable<T>> f39051b;

        /* renamed from: c */
        public final int f39052c;

        /* renamed from: d */
        public final WindowBoundaryInnerObserver<T, B> f39053d = new WindowBoundaryInnerObserver<>(this);

        /* renamed from: e */
        public final AtomicReference<Disposable> f39054e = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicInteger f39055f = new AtomicInteger(1);

        /* renamed from: g */
        public final MpscLinkedQueue<Object> f39056g = new MpscLinkedQueue<>();

        /* renamed from: h */
        public final AtomicThrowable f39057h = new AtomicThrowable();

        /* renamed from: i */
        public final AtomicBoolean f39058i = new AtomicBoolean();

        /* renamed from: j */
        public volatile boolean f39059j;

        /* renamed from: k */
        public UnicastSubject<T> f39060k;

        public WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, int i) {
            this.f39051b = observer;
            this.f39052c = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5613c(this.f39054e, disposable)) {
                m4913f();
            }
        }

        /* renamed from: b */
        public void m4915b(Throwable th) {
            DisposableHelper.m5617a(this.f39054e);
            if (this.f39057h.m4696a(th)) {
                this.f39059j = true;
                m4916b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f39053d.mo124a();
            this.f39059j = true;
            m4916b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39058i.get();
        }

        /* renamed from: e */
        public void m4914e() {
            DisposableHelper.m5617a(this.f39054e);
            this.f39059j = true;
            m4916b();
        }

        /* renamed from: f */
        public void m4913f() {
            this.f39056g.offer(f39050a);
            m4916b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f39055f.decrementAndGet() == 0) {
                DisposableHelper.m5617a(this.f39054e);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f39056g.offer(t);
            m4916b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39053d.mo124a();
            if (this.f39057h.m4696a(th)) {
                this.f39059j = true;
                m4916b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m4916b() {
            if (getAndIncrement() == 0) {
                Observer<? super Observable<T>> observer = this.f39051b;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.f39056g;
                AtomicThrowable atomicThrowable = this.f39057h;
                int i = 1;
                while (this.f39055f.get() != 0) {
                    UnicastSubject<T> unicastSubject = this.f39060k;
                    boolean z = this.f39059j;
                    if (!z || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b == null) {
                                if (unicastSubject != 0) {
                                    this.f39060k = null;
                                    unicastSubject.mo115c();
                                }
                                observer.mo115c();
                                return;
                            }
                            if (unicastSubject != 0) {
                                this.f39060k = null;
                                unicastSubject.mo117a(b);
                            }
                            observer.mo117a(b);
                            return;
                        } else if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else if (poll != f39050a) {
                            unicastSubject.mo118a((UnicastSubject<T>) poll);
                        } else {
                            if (unicastSubject != 0) {
                                this.f39060k = null;
                                unicastSubject.mo115c();
                            }
                            if (!this.f39058i.get()) {
                                UnicastSubject<T> a = UnicastSubject.m4470a(this.f39052c, this);
                                this.f39060k = a;
                                this.f39055f.getAndIncrement();
                                observer.mo118a(a);
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable b2 = atomicThrowable.m4695b();
                        if (unicastSubject != 0) {
                            this.f39060k = null;
                            unicastSubject.mo117a(b2);
                        }
                        observer.mo117a(b2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.f39060k = null;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f39058i.compareAndSet(false, true)) {
                this.f39053d.mo124a();
                if (this.f39055f.decrementAndGet() == 0) {
                    DisposableHelper.m5617a(this.f39054e);
                }
            }
        }
    }
}
