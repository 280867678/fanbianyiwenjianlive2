package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.bb */
/* loaded from: classes3.dex */
public final class C18286bb<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends T>> f58164b;

    /* renamed from: c */
    final boolean f58165c;

    public C18286bb(AbstractC17740ae<T> aeVar, AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends T>> hVar, boolean z) {
        super(aeVar);
        this.f58164b = hVar;
        this.f58165c = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        C18287a aVar = new C18287a(agVar, this.f58164b, this.f58165c);
        agVar.onSubscribe(aVar.f58169d);
        this.f58049a.subscribe(aVar);
    }

    /* renamed from: io.reactivex.internal.operators.observable.bb$a */
    /* loaded from: classes.dex */
    static final class C18287a<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58166a;

        /* renamed from: b */
        final AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends T>> f58167b;

        /* renamed from: c */
        final boolean f58168c;

        /* renamed from: d */
        final SequentialDisposable f58169d = new SequentialDisposable();

        /* renamed from: e */
        boolean f58170e;

        /* renamed from: f */
        boolean f58171f;

        C18287a(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends T>> hVar, boolean z) {
            this.f58166a = agVar;
            this.f58167b = hVar;
            this.f58168c = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58169d.replace(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58171f) {
                this.f58166a.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.f58170e) {
                this.f58170e = true;
                if (!this.f58168c || (th instanceof Exception)) {
                    try {
                        AbstractC17740ae<? extends T> apply = this.f58167b.apply(th);
                        if (apply == null) {
                            NullPointerException nullPointerException = new NullPointerException("Observable is null");
                            nullPointerException.initCause(th);
                            this.f58166a.onError(nullPointerException);
                            return;
                        }
                        apply.subscribe(this);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        this.f58166a.onError(new CompositeException(th, th2));
                    }
                } else {
                    this.f58166a.onError(th);
                }
            } else if (this.f58171f) {
                C17793a.m17090a(th);
            } else {
                this.f58166a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58171f) {
                this.f58171f = true;
                this.f58170e = true;
                this.f58166a.onComplete();
            }
        }
    }
}
