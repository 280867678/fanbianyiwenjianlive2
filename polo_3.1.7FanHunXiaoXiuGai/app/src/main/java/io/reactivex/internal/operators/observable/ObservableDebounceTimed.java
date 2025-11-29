package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p489e.p493d.AbstractObservableWithUpstream;
import io1.reactivex.p499d0.SerializedObserver;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class ObservableDebounceTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f21173c;

    /* renamed from: d */
    public final TimeUnit f21174d;

    /* renamed from: e */
    public final AbstractC6211s f21175e;

    /* loaded from: classes2.dex */
    public static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {
        public static final long serialVersionUID = 6812032969491025141L;
        public final long idx;
        public final AtomicBoolean once = new AtomicBoolean();
        public final C6349a<T> parent;
        public final T value;

        public DebounceEmitter(T t, long j, C6349a<T> aVar) {
            this.value = t;
            this.idx = j;
            this.parent = aVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.m123a(this.idx, this.value, this);
            }
        }

        public void setResource(Disposable bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableDebounceTimed$a */
    /* loaded from: classes2.dex */
    public static final class C6349a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super T> f21176b;

        /* renamed from: c */
        public final long f21177c;

        /* renamed from: d */
        public final TimeUnit f21178d;

        /* renamed from: e */
        public final AbstractC6211s.AbstractC6214c f21179e;

        /* renamed from: f */
        public Disposable f21180f;

        /* renamed from: g */
        public Disposable f21181g;

        /* renamed from: h */
        public volatile long f21182h;

        /* renamed from: i */
        public boolean f21183i;

        public C6349a(Observer<? super T> rVar, long j, TimeUnit timeUnit, AbstractC6211s.AbstractC6214c cVar) {
            this.f21176b = rVar;
            this.f21177c = j;
            this.f21178d = timeUnit;
            this.f21179e = cVar;
        }

        /* renamed from: a */
        public void m123a(long j, T t, DebounceEmitter<T> debounceEmitter) {
            if (j == this.f21182h) {
                this.f21176b.onNext(t);
                debounceEmitter.dispose();
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f21180f.dispose();
            this.f21179e.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f21179e.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.f21183i) {
                this.f21183i = true;
                Disposable bVar = this.f21181g;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) bVar;
                if (debounceEmitter != null) {
                    debounceEmitter.run();
                }
                this.f21176b.onComplete();
                this.f21179e.dispose();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.f21183i) {
                RxJavaPlugins.m586b(th);
                return;
            }
            Disposable bVar = this.f21181g;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f21183i = true;
            this.f21176b.onError(th);
            this.f21179e.dispose();
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.f21183i) {
                long j = this.f21182h + 1;
                this.f21182h = j;
                Disposable bVar = this.f21181g;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
                this.f21181g = debounceEmitter;
                debounceEmitter.setResource(this.f21179e.mo450a(debounceEmitter, this.f21177c, this.f21178d));
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f21180f, bVar)) {
                this.f21180f = bVar;
                this.f21176b.onSubscribe(this);
            }
        }
    }

    public ObservableDebounceTimed(ObservableSource<T> pVar, long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        super(pVar);
        this.f21173c = j;
        this.f21174d = timeUnit;
        this.f21175e = sVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6349a(new SerializedObserver(rVar), this.f21173c, this.f21174d, this.f21175e.mo452a()));
    }
}
