package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.single.i */
/* loaded from: classes.dex */
public final class C18448i<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58739a;

    /* renamed from: b */
    final AbstractC17773g<? super AbstractC17789b> f58740b;

    public C18448i(AbstractC17761ao<T> aoVar, AbstractC17773g<? super AbstractC17789b> gVar) {
        this.f58739a = aoVar;
        this.f58740b = gVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58739a.mo17163a(new C18449a(alVar, this.f58740b));
    }

    /* renamed from: io.reactivex.internal.operators.single.i$a */
    /* loaded from: classes.dex */
    static final class C18449a<T> implements AbstractC17751al<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58741a;

        /* renamed from: b */
        final AbstractC17773g<? super AbstractC17789b> f58742b;

        /* renamed from: c */
        boolean f58743c;

        C18449a(AbstractC17751al<? super T> alVar, AbstractC17773g<? super AbstractC17789b> gVar) {
            this.f58741a = alVar;
            this.f58742b = gVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            try {
                this.f58742b.accept(bVar);
                this.f58741a.onSubscribe(bVar);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58743c = true;
                bVar.dispose();
                EmptyDisposable.error(th, this.f58741a);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            if (!this.f58743c) {
                this.f58741a.onSuccess(t);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            if (this.f58743c) {
                C17793a.m17090a(th);
            } else {
                this.f58741a.onError(th);
            }
        }
    }
}
