package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.single.u */
/* loaded from: classes.dex */
public final class C18466u<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58775a;

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends T> f58776b;

    /* renamed from: c */
    final T f58777c;

    public C18466u(AbstractC17761ao<? extends T> aoVar, AbstractC17774h<? super Throwable, ? extends T> hVar, T t) {
        this.f58775a = aoVar;
        this.f58776b = hVar;
        this.f58777c = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58775a.mo17163a(new C18467a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.u$a */
    /* loaded from: classes.dex */
    final class C18467a implements AbstractC17751al<T> {

        /* renamed from: b */
        private final AbstractC17751al<? super T> f58779b;

        C18467a(AbstractC17751al<? super T> alVar) {
            this.f58779b = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            T apply;
            if (C18466u.this.f58776b != null) {
                try {
                    apply = C18466u.this.f58776b.apply(th);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.f58779b.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                apply = C18466u.this.f58777c;
            }
            if (apply == null) {
                NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                nullPointerException.initCause(th);
                this.f58779b.onError(nullPointerException);
                return;
            }
            this.f58779b.onSuccess(apply);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58779b.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58779b.onSuccess(t);
        }
    }
}
