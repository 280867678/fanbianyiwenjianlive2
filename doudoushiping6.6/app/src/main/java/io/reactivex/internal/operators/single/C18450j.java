package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: io.reactivex.internal.operators.single.j */
/* loaded from: classes.dex */
public final class C18450j<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58744a;

    /* renamed from: b */
    final AbstractC17773g<? super T> f58745b;

    public C18450j(AbstractC17761ao<T> aoVar, AbstractC17773g<? super T> gVar) {
        this.f58744a = aoVar;
        this.f58745b = gVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58744a.mo17163a(new C18451a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.j$a */
    /* loaded from: classes.dex */
    final class C18451a implements AbstractC17751al<T> {

        /* renamed from: b */
        private final AbstractC17751al<? super T> f58747b;

        C18451a(AbstractC17751al<? super T> alVar) {
            this.f58747b = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58747b.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                C18450j.this.f58745b.accept(t);
                this.f58747b.onSuccess(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58747b.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58747b.onError(th);
        }
    }
}
