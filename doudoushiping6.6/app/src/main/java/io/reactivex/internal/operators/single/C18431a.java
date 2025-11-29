package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17770d;

/* renamed from: io.reactivex.internal.operators.single.a */
/* loaded from: classes.dex */
public final class C18431a<T> extends AbstractC17748ai<Boolean> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58700a;

    /* renamed from: b */
    final Object f58701b;

    /* renamed from: c */
    final AbstractC17770d<Object, Object> f58702c;

    public C18431a(AbstractC17761ao<T> aoVar, Object obj, AbstractC17770d<Object, Object> dVar) {
        this.f58700a = aoVar;
        this.f58701b = obj;
        this.f58702c = dVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f58700a.mo17163a(new C18432a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.a$a */
    /* loaded from: classes.dex */
    final class C18432a implements AbstractC17751al<T> {

        /* renamed from: b */
        private final AbstractC17751al<? super Boolean> f58704b;

        C18432a(AbstractC17751al<? super Boolean> alVar) {
            this.f58704b = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58704b.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                this.f58704b.onSuccess(Boolean.valueOf(C18431a.this.f58702c.mo16929a(t, C18431a.this.f58701b)));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58704b.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58704b.onError(th);
        }
    }
}
