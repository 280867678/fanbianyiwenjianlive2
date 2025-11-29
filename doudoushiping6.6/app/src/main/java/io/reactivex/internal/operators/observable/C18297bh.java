package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.bh */
/* loaded from: classes3.dex */
public final class C18297bh<T, R> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17769c<R, ? super T, R> f58199b;

    /* renamed from: c */
    final Callable<R> f58200c;

    public C18297bh(AbstractC17740ae<T> aeVar, Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        super(aeVar);
        this.f58199b = cVar;
        this.f58200c = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super R> agVar) {
        try {
            this.f58049a.subscribe(new C18298a(agVar, this.f58199b, C17871a.m16931a(this.f58200c.call(), "The seed supplied is null")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bh$a */
    /* loaded from: classes.dex */
    static final class C18298a<T, R> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super R> f58201a;

        /* renamed from: b */
        final AbstractC17769c<R, ? super T, R> f58202b;

        /* renamed from: c */
        R f58203c;

        /* renamed from: d */
        AbstractC17789b f58204d;

        /* renamed from: e */
        boolean f58205e;

        C18298a(AbstractC17742ag<? super R> agVar, AbstractC17769c<R, ? super T, R> cVar, R r) {
            this.f58201a = agVar;
            this.f58202b = cVar;
            this.f58203c = r;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58204d, bVar)) {
                this.f58204d = bVar;
                this.f58201a.onSubscribe(this);
                this.f58201a.onNext((R) this.f58203c);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58204d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58204d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58205e) {
                try {
                    R r = (R) C17871a.m16931a(this.f58202b.apply(this.f58203c, t), "The accumulator returned a null value");
                    this.f58203c = r;
                    this.f58201a.onNext(r);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58204d.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58205e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58205e = true;
            this.f58201a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58205e) {
                this.f58205e = true;
                this.f58201a.onComplete();
            }
        }
    }
}
