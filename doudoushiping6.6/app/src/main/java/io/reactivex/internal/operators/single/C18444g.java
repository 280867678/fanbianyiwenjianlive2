package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: io.reactivex.internal.operators.single.g */
/* loaded from: classes.dex */
public final class C18444g<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58731a;

    /* renamed from: b */
    final AbstractC17773g<? super Throwable> f58732b;

    public C18444g(AbstractC17761ao<T> aoVar, AbstractC17773g<? super Throwable> gVar) {
        this.f58731a = aoVar;
        this.f58732b = gVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58731a.mo17163a(new C18445a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.g$a */
    /* loaded from: classes.dex */
    final class C18445a implements AbstractC17751al<T> {

        /* renamed from: b */
        private final AbstractC17751al<? super T> f58734b;

        C18445a(AbstractC17751al<? super T> alVar) {
            this.f58734b = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58734b.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58734b.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            try {
                C18444g.this.f58732b.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f58734b.onError(th);
        }
    }
}
