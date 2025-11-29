package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.maybe.ae */
/* loaded from: classes.dex */
public final class C18142ae<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17773g<? super AbstractC17789b> f57584b;

    /* renamed from: c */
    final AbstractC17773g<? super T> f57585c;

    /* renamed from: d */
    final AbstractC17773g<? super Throwable> f57586d;

    /* renamed from: e */
    final AbstractC17767a f57587e;

    /* renamed from: f */
    final AbstractC17767a f57588f;

    /* renamed from: g */
    final AbstractC17767a f57589g;

    public C18142ae(AbstractC18587w<T> wVar, AbstractC17773g<? super AbstractC17789b> gVar, AbstractC17773g<? super T> gVar2, AbstractC17773g<? super Throwable> gVar3, AbstractC17767a aVar, AbstractC17767a aVar2, AbstractC17767a aVar3) {
        super(wVar);
        this.f57584b = gVar;
        this.f57585c = gVar2;
        this.f57586d = gVar3;
        this.f57587e = aVar;
        this.f57588f = aVar2;
        this.f57589g = aVar3;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18143a(tVar, this));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.ae$a */
    /* loaded from: classes.dex */
    static final class C18143a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57590a;

        /* renamed from: b */
        final C18142ae<T> f57591b;

        /* renamed from: c */
        AbstractC17789b f57592c;

        C18143a(AbstractC18584t<? super T> tVar, C18142ae<T> aeVar) {
            this.f57590a = tVar;
            this.f57591b = aeVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            try {
                this.f57591b.f57589g.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
            this.f57592c.dispose();
            this.f57592c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57592c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57592c, bVar)) {
                try {
                    this.f57591b.f57584b.accept(bVar);
                    this.f57592c = bVar;
                    this.f57590a.onSubscribe(this);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    bVar.dispose();
                    this.f57592c = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th, this.f57590a);
                }
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            if (this.f57592c != DisposableHelper.DISPOSED) {
                try {
                    this.f57591b.f57585c.accept(t);
                    this.f57592c = DisposableHelper.DISPOSED;
                    this.f57590a.onSuccess(t);
                    m16799a();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    m16798a(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            if (this.f57592c == DisposableHelper.DISPOSED) {
                C17793a.m17090a(th);
            } else {
                m16798a(th);
            }
        }

        /* renamed from: a */
        void m16798a(Throwable th) {
            try {
                this.f57591b.f57586d.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f57592c = DisposableHelper.DISPOSED;
            this.f57590a.onError(th);
            m16799a();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            if (this.f57592c != DisposableHelper.DISPOSED) {
                try {
                    this.f57591b.f57587e.run();
                    this.f57592c = DisposableHelper.DISPOSED;
                    this.f57590a.onComplete();
                    m16799a();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    m16798a(th);
                }
            }
        }

        /* renamed from: a */
        void m16799a() {
            try {
                this.f57591b.f57588f.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }
    }
}
