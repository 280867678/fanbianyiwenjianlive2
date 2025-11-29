package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.operators.observable.bn */
/* loaded from: classes3.dex */
public final class C18309bn<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f58233b;

    public C18309bn(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        super(aeVar);
        this.f58233b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18310a(agVar, this.f58233b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bn$a */
    /* loaded from: classes.dex */
    static final class C18310a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58234a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58235b;

        /* renamed from: c */
        AbstractC17789b f58236c;

        /* renamed from: d */
        boolean f58237d;

        C18310a(AbstractC17742ag<? super T> agVar, AbstractC17784r<? super T> rVar) {
            this.f58234a = agVar;
            this.f58235b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58236c, bVar)) {
                this.f58236c = bVar;
                this.f58234a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58236c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58236c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.f58237d) {
                this.f58234a.onNext(t);
                return;
            }
            try {
                if (!this.f58235b.test(t)) {
                    this.f58237d = true;
                    this.f58234a.onNext(t);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58236c.dispose();
                this.f58234a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58234a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58234a.onComplete();
        }
    }
}
