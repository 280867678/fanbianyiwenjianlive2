package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.single.s */
/* loaded from: classes.dex */
public final class C18463s<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58770a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends R> f58771b;

    public C18463s(AbstractC17761ao<? extends T> aoVar, AbstractC17774h<? super T, ? extends R> hVar) {
        this.f58770a = aoVar;
        this.f58771b = hVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        this.f58770a.mo17163a(new C18464a(alVar, this.f58771b));
    }

    /* renamed from: io.reactivex.internal.operators.single.s$a */
    /* loaded from: classes.dex */
    static final class C18464a<T, R> implements AbstractC17751al<T> {

        /* renamed from: a */
        final AbstractC17751al<? super R> f58772a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends R> f58773b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C18464a(AbstractC17751al<? super R> alVar, AbstractC17774h<? super T, ? extends R> hVar) {
            this.f58772a = alVar;
            this.f58773b = hVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58772a.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                this.f58772a.onSuccess(C17871a.m16931a(this.f58773b.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58772a.onError(th);
        }
    }
}
