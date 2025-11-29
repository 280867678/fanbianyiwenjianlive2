package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Callable<? extends ObservableSource<B>> f38006b;

    /* renamed from: c */
    public final Callable<U> f38007c;

    /* loaded from: classes2.dex */
    static final class BufferBoundarySupplierObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {

        /* renamed from: g */
        public final Callable<U> f38010g;

        /* renamed from: h */
        public final Callable<? extends ObservableSource<B>> f38011h;

        /* renamed from: i */
        public Disposable f38012i;

        /* renamed from: j */
        public final AtomicReference<Disposable> f38013j = new AtomicReference<>();

        /* renamed from: k */
        public U f38014k;

        public BufferBoundarySupplierObserver(Observer<? super U> observer, Callable<U> callable, Callable<? extends ObservableSource<B>> callable2) {
            super(observer, new MpscLinkedQueue());
            this.f38010g = callable;
            this.f38011h = callable2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo4649a(Observer observer, Object obj) {
            m5123a((Observer<? super Observer>) observer, (Observer) ((Collection) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            synchronized (this) {
                U u = this.f38014k;
                if (u != null) {
                    this.f38014k = null;
                    this.f35665c.offer(u);
                    this.f35667e = true;
                    if (m5555e()) {
                        QueueDrainHelper.m4631a((SimplePlainQueue) this.f35665c, (Observer) this.f35664b, false, (Disposable) this, (ObservableQueueDrain) this);
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35666d;
        }

        /* renamed from: g */
        public void m5122g() {
            DisposableHelper.m5617a(this.f38013j);
        }

        /* renamed from: h */
        public void m5121h() {
            try {
                U call = this.f38010g.call();
                ObjectHelper.m5573a(call, "The buffer supplied is null");
                U u = call;
                try {
                    ObservableSource<B> call2 = this.f38011h.call();
                    ObjectHelper.m5573a(call2, "The boundary ObservableSource supplied is null");
                    ObservableSource<B> observableSource = call2;
                    BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                    if (DisposableHelper.m5616a(this.f38013j, bufferBoundaryObserver)) {
                        synchronized (this) {
                            U u2 = this.f38014k;
                            if (u2 != null) {
                                this.f38014k = u;
                                observableSource.mo4970a(bufferBoundaryObserver);
                                m5557a(u2, false, this);
                            }
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35666d = true;
                    this.f38012i.mo124a();
                    this.f35664b.mo117a(th);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                mo124a();
                this.f35664b.mo117a(th2);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38012i, disposable)) {
                this.f38012i = disposable;
                Observer<? super V> observer = this.f35664b;
                try {
                    U call = this.f38010g.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    this.f38014k = call;
                    try {
                        ObservableSource<B> call2 = this.f38011h.call();
                        ObjectHelper.m5573a(call2, "The boundary ObservableSource supplied is null");
                        ObservableSource<B> observableSource = call2;
                        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                        this.f38013j.set(bufferBoundaryObserver);
                        observer.mo119a((Disposable) this);
                        if (!this.f35666d) {
                            observableSource.mo4970a(bufferBoundaryObserver);
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f35666d = true;
                        disposable.mo124a();
                        EmptyDisposable.m5606a(th, observer);
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f35666d = true;
                    disposable.mo124a();
                    EmptyDisposable.m5606a(th2, observer);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            synchronized (this) {
                U u = this.f38014k;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            mo124a();
            this.f35664b.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f35666d) {
                this.f35666d = true;
                this.f38012i.mo124a();
                m5122g();
                if (m5555e()) {
                    this.f35665c.clear();
                }
            }
        }

        /* renamed from: a */
        public void m5123a(Observer<? super U> observer, U u) {
            this.f35664b.mo118a((Observer<? super V>) u);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        this.f37911a.mo4970a(new BufferBoundarySupplierObserver(new SerializedObserver(observer), this.f38007c, this.f38006b));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {

        /* renamed from: b */
        public final BufferBoundarySupplierObserver<T, U, B> f38008b;

        /* renamed from: c */
        public boolean f38009c;

        public BufferBoundaryObserver(BufferBoundarySupplierObserver<T, U, B> bufferBoundarySupplierObserver) {
            this.f38008b = bufferBoundarySupplierObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(B b) {
            if (!this.f38009c) {
                this.f38009c = true;
                mo124a();
                this.f38008b.m5121h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38009c) {
                this.f38009c = true;
                this.f38008b.m5121h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38009c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38009c = true;
            this.f38008b.mo117a(th);
        }
    }
}
