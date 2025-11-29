package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p468c.AbstractC17768b;

/* renamed from: io.reactivex.internal.operators.single.h */
/* loaded from: classes.dex */
public final class C18446h<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58735a;

    /* renamed from: b */
    final AbstractC17768b<? super T, ? super Throwable> f58736b;

    public C18446h(AbstractC17761ao<T> aoVar, AbstractC17768b<? super T, ? super Throwable> bVar) {
        this.f58735a = aoVar;
        this.f58736b = bVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58735a.mo17163a(new C18447a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.h$a */
    /* loaded from: classes.dex */
    final class C18447a implements AbstractC17751al<T> {

        /* renamed from: b */
        private final AbstractC17751al<? super T> f58738b;

        C18447a(AbstractC17751al<? super T> alVar) {
            this.f58738b = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58738b.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                C18446h.this.f58736b.accept(t, null);
                this.f58738b.onSuccess(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58738b.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            try {
                C18446h.this.f58736b.accept(null, th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f58738b.onError(th);
        }
    }
}
