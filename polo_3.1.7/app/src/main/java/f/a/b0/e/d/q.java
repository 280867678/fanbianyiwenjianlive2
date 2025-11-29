package f.a.b0.e.d;

import f.a.a0.h;
import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;

/* compiled from: ObservableOnErrorNext.java */
/* loaded from: classes2.dex */
public final class q<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final h<? super Throwable, ? extends p<? extends T>> f14380c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f14381d;

    /* compiled from: ObservableOnErrorNext.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T> {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14382b;

        /* renamed from: c  reason: collision with root package name */
        public final h<? super Throwable, ? extends p<? extends T>> f14383c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f14384d;

        /* renamed from: e  reason: collision with root package name */
        public final SequentialDisposable f14385e = new SequentialDisposable();

        /* renamed from: f  reason: collision with root package name */
        public boolean f14386f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f14387g;

        public a(r<? super T> rVar, h<? super Throwable, ? extends p<? extends T>> hVar, boolean z) {
            this.f14382b = rVar;
            this.f14383c = hVar;
            this.f14384d = z;
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.f14387g) {
                this.f14387g = true;
                this.f14386f = true;
                this.f14382b.onComplete();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (!this.f14386f) {
                this.f14386f = true;
                if (!this.f14384d || (th instanceof Exception)) {
                    try {
                        p pVar = (p) this.f14383c.apply(th);
                        if (pVar == null) {
                            NullPointerException nullPointerException = new NullPointerException("Observable is null");
                            nullPointerException.initCause(th);
                            this.f14382b.onError(nullPointerException);
                            return;
                        }
                        pVar.a(this);
                    } catch (Throwable th2) {
                        f.a.z.a.b(th2);
                        this.f14382b.onError(new CompositeException(th, th2));
                    }
                } else {
                    this.f14382b.onError(th);
                }
            } else if (this.f14387g) {
                f.a.e0.a.b(th);
            } else {
                this.f14382b.onError(th);
            }
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.f14387g) {
                this.f14382b.onNext(t);
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            this.f14385e.replace(bVar);
        }
    }

    public q(p<T> pVar, h<? super Throwable, ? extends p<? extends T>> hVar, boolean z) {
        super(pVar);
        this.f14380c = hVar;
        this.f14381d = z;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        a aVar = new a(rVar, this.f14380c, this.f14381d);
        rVar.onSubscribe(aVar.f14385e);
        this.f14330b.a(aVar);
    }
}
