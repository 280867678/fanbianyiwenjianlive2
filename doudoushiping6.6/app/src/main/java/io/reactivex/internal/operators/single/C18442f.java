package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.single.f */
/* loaded from: classes.dex */
public final class C18442f<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58726a;

    /* renamed from: b */
    final AbstractC17767a f58727b;

    public C18442f(AbstractC17761ao<T> aoVar, AbstractC17767a aVar) {
        this.f58726a = aoVar;
        this.f58727b = aVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58726a.mo17163a(new C18443a(alVar, this.f58727b));
    }

    /* renamed from: io.reactivex.internal.operators.single.f$a */
    /* loaded from: classes.dex */
    static final class C18443a<T> implements AbstractC17751al<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58728a;

        /* renamed from: b */
        final AbstractC17767a f58729b;

        /* renamed from: c */
        AbstractC17789b f58730c;

        C18443a(AbstractC17751al<? super T> alVar, AbstractC17767a aVar) {
            this.f58728a = alVar;
            this.f58729b = aVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58730c, bVar)) {
                this.f58730c = bVar;
                this.f58728a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58728a.onSuccess(t);
            m16667a();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58728a.onError(th);
            m16667a();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58730c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58730c.isDisposed();
        }

        /* renamed from: a */
        private void m16667a() {
            try {
                this.f58729b.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }
    }
}
