package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.bg */
/* loaded from: classes3.dex */
public final class C18295bg<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17769c<T, T, T> f58193b;

    public C18295bg(AbstractC17740ae<T> aeVar, AbstractC17769c<T, T, T> cVar) {
        super(aeVar);
        this.f58193b = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18296a(agVar, this.f58193b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bg$a */
    /* loaded from: classes.dex */
    static final class C18296a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58194a;

        /* renamed from: b */
        final AbstractC17769c<T, T, T> f58195b;

        /* renamed from: c */
        AbstractC17789b f58196c;

        /* renamed from: d */
        T f58197d;

        /* renamed from: e */
        boolean f58198e;

        C18296a(AbstractC17742ag<? super T> agVar, AbstractC17769c<T, T, T> cVar) {
            this.f58194a = agVar;
            this.f58195b = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58196c, bVar)) {
                this.f58196c = bVar;
                this.f58194a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58196c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58196c.isDisposed();
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58198e) {
                AbstractC17742ag<? super T> agVar = this.f58194a;
                T t2 = this.f58197d;
                if (t2 == null) {
                    this.f58197d = t;
                    agVar.onNext(t);
                    return;
                }
                try {
                    ?? r4 = (T) C17871a.m16931a((Object) this.f58195b.apply(t2, t), "The value returned by the accumulator is null");
                    this.f58197d = r4;
                    agVar.onNext(r4);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58196c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58198e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58198e = true;
            this.f58194a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58198e) {
                this.f58198e = true;
                this.f58194a.onComplete();
            }
        }
    }
}
