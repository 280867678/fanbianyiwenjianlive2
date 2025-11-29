package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.single.e */
/* loaded from: classes.dex */
public final class C18440e<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58721a;

    /* renamed from: b */
    final AbstractC17773g<? super T> f58722b;

    public C18440e(AbstractC17761ao<T> aoVar, AbstractC17773g<? super T> gVar) {
        this.f58721a = aoVar;
        this.f58722b = gVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58721a.mo17163a(new C18441a(alVar, this.f58722b));
    }

    /* renamed from: io.reactivex.internal.operators.single.e$a */
    /* loaded from: classes.dex */
    static final class C18441a<T> implements AbstractC17751al<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58723a;

        /* renamed from: b */
        final AbstractC17773g<? super T> f58724b;

        /* renamed from: c */
        AbstractC17789b f58725c;

        C18441a(AbstractC17751al<? super T> alVar, AbstractC17773g<? super T> gVar) {
            this.f58723a = alVar;
            this.f58724b = gVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58725c, bVar)) {
                this.f58725c = bVar;
                this.f58723a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58723a.onSuccess(t);
            try {
                this.f58724b.accept(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58723a.onError(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58725c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58725c.isDisposed();
        }
    }
}
