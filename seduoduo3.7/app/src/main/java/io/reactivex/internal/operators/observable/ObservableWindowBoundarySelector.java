package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableWindowBoundarySelector<T, B, V> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* renamed from: b */
    public final ObservableSource<B> f39061b;

    /* renamed from: c */
    public final Function<? super B, ? extends ObservableSource<V>> f39062c;

    /* renamed from: d */
    public final int f39063d;

    /* loaded from: classes2.dex */
    static final class OperatorWindowBoundaryOpenObserver<T, B> extends DisposableObserver<B> {

        /* renamed from: b */
        public final WindowBoundaryMainObserver<T, B, ?> f39067b;

        public OperatorWindowBoundaryOpenObserver(WindowBoundaryMainObserver<T, B, ?> windowBoundaryMainObserver) {
            this.f39067b = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(B b) {
            this.f39067b.m4911b((WindowBoundaryMainObserver<T, B, ?>) b);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f39067b.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39067b.m4910b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowOperation<T, B> {

        /* renamed from: a */
        public final UnicastSubject<T> f39077a;

        /* renamed from: b */
        public final B f39078b;

        public WindowOperation(UnicastSubject<T> unicastSubject, B b) {
            this.f39077a = unicastSubject;
            this.f39078b = b;
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Observable<T>> observer) {
        this.f37911a.mo4970a(new WindowBoundaryMainObserver(new SerializedObserver(observer), this.f39061b, this.f39062c, this.f39063d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class OperatorWindowBoundaryCloseObserver<T, V> extends DisposableObserver<V> {

        /* renamed from: b */
        public final WindowBoundaryMainObserver<T, ?, V> f39064b;

        /* renamed from: c */
        public final UnicastSubject<T> f39065c;

        /* renamed from: d */
        public boolean f39066d;

        public OperatorWindowBoundaryCloseObserver(WindowBoundaryMainObserver<T, ?, V> windowBoundaryMainObserver, UnicastSubject<T> unicastSubject) {
            this.f39064b = windowBoundaryMainObserver;
            this.f39065c = unicastSubject;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(V v) {
            mo124a();
            mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f39066d) {
                this.f39066d = true;
                this.f39064b.m4912a((OperatorWindowBoundaryCloseObserver) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f39066d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39066d = true;
            this.f39064b.m4910b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowBoundaryMainObserver<T, B, V> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {

        /* renamed from: g */
        public final ObservableSource<B> f39068g;

        /* renamed from: h */
        public final Function<? super B, ? extends ObservableSource<V>> f39069h;

        /* renamed from: i */
        public final int f39070i;

        /* renamed from: k */
        public Disposable f39072k;

        /* renamed from: l */
        public final AtomicReference<Disposable> f39073l = new AtomicReference<>();

        /* renamed from: n */
        public final AtomicLong f39075n = new AtomicLong();

        /* renamed from: o */
        public final AtomicBoolean f39076o = new AtomicBoolean();

        /* renamed from: j */
        public final CompositeDisposable f39071j = new CompositeDisposable();

        /* renamed from: m */
        public final List<UnicastSubject<T>> f39074m = new ArrayList();

        public WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, ObservableSource<B> observableSource, Function<? super B, ? extends ObservableSource<V>> function, int i) {
            super(observer, new MpscLinkedQueue());
            this.f39068g = observableSource;
            this.f39069h = function;
            this.f39070i = i;
            this.f39075n.lazySet(1L);
        }

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* renamed from: a */
        public void mo4649a(Observer<? super Observable<T>> observer, Object obj) {
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39072k, disposable)) {
                this.f39072k = disposable;
                this.f35664b.mo119a((Disposable) this);
                if (!this.f39076o.get()) {
                    OperatorWindowBoundaryOpenObserver operatorWindowBoundaryOpenObserver = new OperatorWindowBoundaryOpenObserver(this);
                    if (this.f39073l.compareAndSet(null, operatorWindowBoundaryOpenObserver)) {
                        this.f39068g.mo4970a(operatorWindowBoundaryOpenObserver);
                    }
                }
            }
        }

        /* renamed from: b */
        public void m4910b(Throwable th) {
            this.f39072k.mo124a();
            this.f39071j.mo124a();
            mo117a(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f35667e) {
                this.f35667e = true;
                if (m5555e()) {
                    m4908h();
                }
                if (this.f39075n.decrementAndGet() == 0) {
                    this.f39071j.mo124a();
                }
                this.f35664b.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39076o.get();
        }

        /* renamed from: g */
        public void m4909g() {
            this.f39071j.mo124a();
            DisposableHelper.m5617a(this.f39073l);
        }

        /* renamed from: h */
        public void m4908h() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f35665c;
            Observer<? super V> observer = this.f35664b;
            List<UnicastSubject<T>> list = this.f39074m;
            int i = 1;
            while (true) {
                boolean z = this.f35667e;
                T t = (T) mpscLinkedQueue.poll();
                boolean z2 = t == null;
                if (z && z2) {
                    m4909g();
                    Throwable th = this.f35668f;
                    if (th != null) {
                        for (UnicastSubject<T> unicastSubject : list) {
                            unicastSubject.mo117a(th);
                        }
                    } else {
                        for (UnicastSubject<T> unicastSubject2 : list) {
                            unicastSubject2.mo115c();
                        }
                    }
                    list.clear();
                    return;
                } else if (z2) {
                    i = mo4650a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (t instanceof WindowOperation) {
                    WindowOperation windowOperation = (WindowOperation) t;
                    UnicastSubject<T> unicastSubject3 = windowOperation.f39077a;
                    if (unicastSubject3 != null) {
                        if (list.remove(unicastSubject3)) {
                            windowOperation.f39077a.mo115c();
                            if (this.f39075n.decrementAndGet() == 0) {
                                m4909g();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f39076o.get()) {
                        UnicastSubject<T> b = UnicastSubject.m4468b(this.f39070i);
                        list.add(b);
                        observer.mo118a(b);
                        try {
                            ObservableSource<V> apply = this.f39069h.apply((B) windowOperation.f39078b);
                            ObjectHelper.m5573a(apply, "The ObservableSource supplied is null");
                            ObservableSource<V> observableSource = apply;
                            OperatorWindowBoundaryCloseObserver operatorWindowBoundaryCloseObserver = new OperatorWindowBoundaryCloseObserver(this, b);
                            if (this.f39071j.mo5602b(operatorWindowBoundaryCloseObserver)) {
                                this.f39075n.getAndIncrement();
                                observableSource.mo4970a(operatorWindowBoundaryCloseObserver);
                            }
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            this.f39076o.set(true);
                            observer.mo117a(th2);
                        }
                    }
                } else {
                    for (UnicastSubject<T> unicastSubject4 : list) {
                        NotificationLite.m4657b(t);
                        unicastSubject4.mo118a((UnicastSubject<T>) t);
                    }
                }
            }
        }

        /* renamed from: b */
        public void m4911b(B b) {
            this.f35665c.offer(new WindowOperation(null, b));
            if (m5555e()) {
                m4908h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (m5554f()) {
                for (UnicastSubject<T> unicastSubject : this.f39074m) {
                    unicastSubject.mo118a((UnicastSubject<T>) t);
                }
                if (mo4650a(-1) == 0) {
                    return;
                }
            } else {
                SimpleQueue simpleQueue = this.f35665c;
                NotificationLite.m4651e(t);
                simpleQueue.offer(t);
                if (!m5555e()) {
                    return;
                }
            }
            m4908h();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f35667e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35668f = th;
            this.f35667e = true;
            if (m5555e()) {
                m4908h();
            }
            if (this.f39075n.decrementAndGet() == 0) {
                this.f39071j.mo124a();
            }
            this.f35664b.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f39076o.compareAndSet(false, true)) {
                DisposableHelper.m5617a(this.f39073l);
                if (this.f39075n.decrementAndGet() == 0) {
                    this.f39072k.mo124a();
                }
            }
        }

        /* renamed from: a */
        public void m4912a(OperatorWindowBoundaryCloseObserver<T, V> operatorWindowBoundaryCloseObserver) {
            this.f39071j.mo5601c(operatorWindowBoundaryCloseObserver);
            this.f35665c.offer(new WindowOperation(operatorWindowBoundaryCloseObserver.f39065c, null));
            if (m5555e()) {
                m4908h();
            }
        }
    }
}
