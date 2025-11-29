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
import java.util.Collection;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final ObservableSource<B> f38015b;

    /* renamed from: c */
    public final Callable<U> f38016c;

    /* loaded from: classes2.dex */
    static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {

        /* renamed from: b */
        public final BufferExactBoundaryObserver<T, U, B> f38017b;

        public BufferBoundaryObserver(BufferExactBoundaryObserver<T, U, B> bufferExactBoundaryObserver) {
            this.f38017b = bufferExactBoundaryObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(B b) {
            this.f38017b.m5119g();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38017b.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38017b.mo117a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferExactBoundaryObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {

        /* renamed from: g */
        public final Callable<U> f38018g;

        /* renamed from: h */
        public final ObservableSource<B> f38019h;

        /* renamed from: i */
        public Disposable f38020i;

        /* renamed from: j */
        public Disposable f38021j;

        /* renamed from: k */
        public U f38022k;

        public BufferExactBoundaryObserver(Observer<? super U> observer, Callable<U> callable, ObservableSource<B> observableSource) {
            super(observer, new MpscLinkedQueue());
            this.f38018g = callable;
            this.f38019h = observableSource;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo4649a(Observer observer, Object obj) {
            m5120a((Observer<? super Observer>) observer, (Observer) ((Collection) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            synchronized (this) {
                U u = this.f38022k;
                if (u != null) {
                    this.f38022k = null;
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
        public void m5119g() {
            try {
                U call = this.f38018g.call();
                ObjectHelper.m5573a(call, "The buffer supplied is null");
                U u = call;
                synchronized (this) {
                    U u2 = this.f38022k;
                    if (u2 != null) {
                        this.f38022k = u;
                        m5557a(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                mo124a();
                this.f35664b.mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38020i, disposable)) {
                this.f38020i = disposable;
                try {
                    U call = this.f38018g.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    this.f38022k = call;
                    BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                    this.f38021j = bufferBoundaryObserver;
                    this.f35664b.mo119a((Disposable) this);
                    if (!this.f35666d) {
                        this.f38019h.mo4970a(bufferBoundaryObserver);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35666d = true;
                    disposable.mo124a();
                    EmptyDisposable.m5606a(th, this.f35664b);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            synchronized (this) {
                U u = this.f38022k;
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
                this.f38021j.mo124a();
                this.f38020i.mo124a();
                if (m5555e()) {
                    this.f35665c.clear();
                }
            }
        }

        /* renamed from: a */
        public void m5120a(Observer<? super U> observer, U u) {
            this.f35664b.mo118a((Observer<? super V>) u);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        this.f37911a.mo4970a(new BufferExactBoundaryObserver(new SerializedObserver(observer), this.f38016c, this.f38015b));
    }
}
