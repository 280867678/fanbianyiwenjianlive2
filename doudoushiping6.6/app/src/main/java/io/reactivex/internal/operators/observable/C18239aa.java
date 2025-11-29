package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.aa */
/* loaded from: classes3.dex */
public final class C18239aa<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17773g<? super T> f58050b;

    /* renamed from: c */
    final AbstractC17773g<? super Throwable> f58051c;

    /* renamed from: d */
    final AbstractC17767a f58052d;

    /* renamed from: e */
    final AbstractC17767a f58053e;

    public C18239aa(AbstractC17740ae<T> aeVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2) {
        super(aeVar);
        this.f58050b = gVar;
        this.f58051c = gVar2;
        this.f58052d = aVar;
        this.f58053e = aVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18240a(agVar, this.f58050b, this.f58051c, this.f58052d, this.f58053e));
    }

    /* renamed from: io.reactivex.internal.operators.observable.aa$a */
    /* loaded from: classes.dex */
    static final class C18240a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58054a;

        /* renamed from: b */
        final AbstractC17773g<? super T> f58055b;

        /* renamed from: c */
        final AbstractC17773g<? super Throwable> f58056c;

        /* renamed from: d */
        final AbstractC17767a f58057d;

        /* renamed from: e */
        final AbstractC17767a f58058e;

        /* renamed from: f */
        AbstractC17789b f58059f;

        /* renamed from: g */
        boolean f58060g;

        C18240a(AbstractC17742ag<? super T> agVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2) {
            this.f58054a = agVar;
            this.f58055b = gVar;
            this.f58056c = gVar2;
            this.f58057d = aVar;
            this.f58058e = aVar2;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58059f, bVar)) {
                this.f58059f = bVar;
                this.f58054a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58059f.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58059f.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58060g) {
                try {
                    this.f58055b.accept(t);
                    this.f58054a.onNext(t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58059f.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58060g) {
                C17793a.m17090a(th);
                return;
            }
            this.f58060g = true;
            try {
                this.f58056c.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f58054a.onError(th);
            try {
                this.f58058e.run();
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                C17793a.m17090a(th3);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58060g) {
                try {
                    this.f58057d.run();
                    this.f58060g = true;
                    this.f58054a.onComplete();
                    try {
                        this.f58058e.run();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        C17793a.m17090a(th);
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    onError(th2);
                }
            }
        }
    }
}
