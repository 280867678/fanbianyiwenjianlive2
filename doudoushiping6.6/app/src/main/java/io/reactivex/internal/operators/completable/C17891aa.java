package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.completable.aa */
/* loaded from: classes.dex */
public final class C17891aa<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17814g f56619a;

    /* renamed from: b */
    final Callable<? extends T> f56620b;

    /* renamed from: c */
    final T f56621c;

    public C17891aa(AbstractC17814g gVar, Callable<? extends T> callable, T t) {
        this.f56619a = gVar;
        this.f56621c = t;
        this.f56620b = callable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f56619a.mo16999a(new C17892a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.aa$a */
    /* loaded from: classes.dex */
    final class C17892a implements AbstractC17785d {

        /* renamed from: b */
        private final AbstractC17751al<? super T> f56623b;

        C17892a(AbstractC17751al<? super T> alVar) {
            this.f56623b = alVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            T call;
            if (C17891aa.this.f56620b != null) {
                try {
                    call = C17891aa.this.f56620b.call();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56623b.onError(th);
                    return;
                }
            } else {
                call = C17891aa.this.f56621c;
            }
            if (call == null) {
                this.f56623b.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.f56623b.onSuccess(call);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.f56623b.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56623b.onSubscribe(bVar);
        }
    }
}
