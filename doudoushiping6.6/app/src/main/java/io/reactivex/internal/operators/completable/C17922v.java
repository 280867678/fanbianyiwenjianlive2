package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.completable.v */
/* loaded from: classes.dex */
public final class C17922v extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56668a;

    /* renamed from: b */
    final AbstractC17773g<? super AbstractC17789b> f56669b;

    /* renamed from: c */
    final AbstractC17773g<? super Throwable> f56670c;

    /* renamed from: d */
    final AbstractC17767a f56671d;

    /* renamed from: e */
    final AbstractC17767a f56672e;

    /* renamed from: f */
    final AbstractC17767a f56673f;

    /* renamed from: g */
    final AbstractC17767a f56674g;

    public C17922v(AbstractC17814g gVar, AbstractC17773g<? super AbstractC17789b> gVar2, AbstractC17773g<? super Throwable> gVar3, AbstractC17767a aVar, AbstractC17767a aVar2, AbstractC17767a aVar3, AbstractC17767a aVar4) {
        this.f56668a = gVar;
        this.f56669b = gVar2;
        this.f56670c = gVar3;
        this.f56671d = aVar;
        this.f56672e = aVar2;
        this.f56673f = aVar3;
        this.f56674g = aVar4;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56668a.mo16999a(new C17923a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.v$a */
    /* loaded from: classes.dex */
    final class C17923a implements AbstractC17785d, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17785d f56675a;

        /* renamed from: b */
        AbstractC17789b f56676b;

        C17923a(AbstractC17785d dVar) {
            this.f56675a = dVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            try {
                C17922v.this.f56669b.accept(bVar);
                if (DisposableHelper.validate(this.f56676b, bVar)) {
                    this.f56676b = bVar;
                    this.f56675a.onSubscribe(this);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                bVar.dispose();
                this.f56676b = DisposableHelper.DISPOSED;
                EmptyDisposable.error(th, this.f56675a);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            if (this.f56676b == DisposableHelper.DISPOSED) {
                C17793a.m17090a(th);
                return;
            }
            try {
                C17922v.this.f56670c.accept(th);
                C17922v.this.f56672e.run();
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f56675a.onError(th);
            m16911a();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (this.f56676b != DisposableHelper.DISPOSED) {
                try {
                    C17922v.this.f56671d.run();
                    C17922v.this.f56672e.run();
                    this.f56675a.onComplete();
                    m16911a();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56675a.onError(th);
                }
            }
        }

        /* renamed from: a */
        void m16911a() {
            try {
                C17922v.this.f56673f.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            try {
                C17922v.this.f56674g.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
            this.f56676b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56676b.isDisposed();
        }
    }
}
