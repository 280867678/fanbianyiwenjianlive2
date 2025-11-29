package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.observable.bc */
/* loaded from: classes3.dex */
public final class C18288bc<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends T> f58172b;

    public C18288bc(AbstractC17740ae<T> aeVar, AbstractC17774h<? super Throwable, ? extends T> hVar) {
        super(aeVar);
        this.f58172b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18289a(agVar, this.f58172b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bc$a */
    /* loaded from: classes.dex */
    static final class C18289a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58173a;

        /* renamed from: b */
        final AbstractC17774h<? super Throwable, ? extends T> f58174b;

        /* renamed from: c */
        AbstractC17789b f58175c;

        C18289a(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super Throwable, ? extends T> hVar) {
            this.f58173a = agVar;
            this.f58174b = hVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58175c, bVar)) {
                this.f58175c = bVar;
                this.f58173a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58175c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58175c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58173a.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            try {
                T apply = this.f58174b.apply(th);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.f58173a.onError(nullPointerException);
                    return;
                }
                this.f58173a.onNext(apply);
                this.f58173a.onComplete();
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f58173a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58173a.onComplete();
        }
    }
}
