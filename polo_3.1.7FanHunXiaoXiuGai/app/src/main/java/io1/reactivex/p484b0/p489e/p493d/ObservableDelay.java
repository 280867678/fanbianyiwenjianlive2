package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.p499d0.SerializedObserver;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.e.d.b */
/* loaded from: classes2.dex */
public final class ObservableDelay<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f20596c;

    /* renamed from: d */
    public final TimeUnit f20597d;

    /* renamed from: e */
    public final AbstractC6211s f20598e;

    /* renamed from: f */
    public final boolean f20599f;

    /* compiled from: ObservableDelay.java */
    /* renamed from: f.a.b0.e.d.b$a */
    /* loaded from: classes2.dex */
    public static final class C6172a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super T> f20600b;

        /* renamed from: c */
        public final long f20601c;

        /* renamed from: d */
        public final TimeUnit f20602d;

        /* renamed from: e */
        public final AbstractC6211s.AbstractC6214c f20603e;

        /* renamed from: f */
        public final boolean f20604f;

        /* renamed from: g */
        public Disposable f20605g;

        /* compiled from: ObservableDelay.java */
        /* renamed from: f.a.b0.e.d.b$a$a */
        /* loaded from: classes2.dex */
        public final class RunnableC6173a implements Runnable {
            public RunnableC6173a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6172a.this.f20600b.onComplete();
                } finally {
                    C6172a.this.f20603e.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* renamed from: f.a.b0.e.d.b$a$b */
        /* loaded from: classes2.dex */
        public final class RunnableC6174b implements Runnable {

            /* renamed from: b */
            public final Throwable f20607b;

            public RunnableC6174b(Throwable th) {
                this.f20607b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6172a.this.f20600b.onError(this.f20607b);
                } finally {
                    C6172a.this.f20603e.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* renamed from: f.a.b0.e.d.b$a$c */
        /* loaded from: classes2.dex */
        public final class RunnableC6175c implements Runnable {

            /* renamed from: b */
            public final T f20609b;

            public RunnableC6175c(T t) {
                this.f20609b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                C6172a.this.f20600b.onNext((T) this.f20609b);
            }
        }

        public C6172a(Observer<? super T> rVar, long j, TimeUnit timeUnit, AbstractC6211s.AbstractC6214c cVar, boolean z) {
            this.f20600b = rVar;
            this.f20601c = j;
            this.f20602d = timeUnit;
            this.f20603e = cVar;
            this.f20604f = z;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20605g.dispose();
            this.f20603e.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20603e.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f20603e.mo450a(new RunnableC6173a(), this.f20601c, this.f20602d);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f20603e.mo450a(new RunnableC6174b(th), this.f20604f ? this.f20601c : 0L, this.f20602d);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.f20603e.mo450a(new RunnableC6175c(t), this.f20601c, this.f20602d);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20605g, bVar)) {
                this.f20605g = bVar;
                this.f20600b.onSubscribe(this);
            }
        }
    }

    public ObservableDelay(ObservableSource<T> pVar, long j, TimeUnit timeUnit, AbstractC6211s sVar, boolean z) {
        super(pVar);
        this.f20596c = j;
        this.f20597d = timeUnit;
        this.f20598e = sVar;
        this.f20599f = z;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6172a(this.f20599f ? rVar : new SerializedObserver(rVar), this.f20596c, this.f20597d, this.f20598e.mo452a(), this.f20599f));
    }
}
