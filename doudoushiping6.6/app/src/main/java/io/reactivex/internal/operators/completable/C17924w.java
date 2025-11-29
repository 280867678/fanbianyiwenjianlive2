package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.completable.w */
/* loaded from: classes.dex */
public final class C17924w extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56678a;

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends AbstractC17814g> f56679b;

    public C17924w(AbstractC17814g gVar, AbstractC17774h<? super Throwable, ? extends AbstractC17814g> hVar) {
        this.f56678a = gVar;
        this.f56679b = hVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        dVar.onSubscribe(sequentialDisposable);
        this.f56678a.mo16999a(new C17925a(dVar, sequentialDisposable));
    }

    /* renamed from: io.reactivex.internal.operators.completable.w$a */
    /* loaded from: classes.dex */
    final class C17925a implements AbstractC17785d {

        /* renamed from: a */
        final AbstractC17785d f56680a;

        /* renamed from: b */
        final SequentialDisposable f56681b;

        C17925a(AbstractC17785d dVar, SequentialDisposable sequentialDisposable) {
            this.f56680a = dVar;
            this.f56681b = sequentialDisposable;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f56680a.onComplete();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            try {
                AbstractC17814g apply = C17924w.this.f56679b.apply(th);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The CompletableConsumable returned is null");
                    nullPointerException.initCause(th);
                    this.f56680a.onError(nullPointerException);
                    return;
                }
                apply.mo16999a(new C17926a());
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f56680a.onError(new CompositeException(th2, th));
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56681b.update(bVar);
        }

        /* renamed from: io.reactivex.internal.operators.completable.w$a$a */
        /* loaded from: classes.dex */
        final class C17926a implements AbstractC17785d {
            C17926a() {
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                C17925a.this.f56680a.onComplete();
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                C17925a.this.f56680a.onError(th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                C17925a.this.f56681b.update(bVar);
            }
        }
    }
}
