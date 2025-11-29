package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17873a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.x */
/* loaded from: classes3.dex */
public final class C18393x<T, K> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super T, K> f58501b;

    /* renamed from: c */
    final Callable<? extends Collection<? super K>> f58502c;

    public C18393x(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, K> hVar, Callable<? extends Collection<? super K>> callable) {
        super(aeVar);
        this.f58501b = hVar;
        this.f58502c = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        try {
            this.f58049a.subscribe(new C18394a(agVar, this.f58501b, (Collection) C17871a.m16931a(this.f58502c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.x$a */
    /* loaded from: classes.dex */
    static final class C18394a<T, K> extends AbstractC17873a<T, T> {

        /* renamed from: k */
        final Collection<? super K> f58503k;

        /* renamed from: l */
        final AbstractC17774h<? super T, K> f58504l;

        C18394a(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super T, K> hVar, Collection<? super K> collection) {
            super(agVar);
            this.f58504l = hVar;
            this.f58503k = collection;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f56512i) {
                if (this.f56513j == 0) {
                    try {
                        if (this.f58503k.add(C17871a.m16931a(this.f58504l.apply(t), "The keySelector returned a null key"))) {
                            this.f56509d.onNext(t);
                        }
                    } catch (Throwable th) {
                        m16926a(th);
                    }
                } else {
                    this.f56509d.onNext(null);
                }
            }
        }

        @Override // io.reactivex.internal.observers.AbstractC17873a, io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f56512i) {
                C17793a.m17090a(th);
                return;
            }
            this.f56512i = true;
            this.f58503k.clear();
            this.f56509d.onError(th);
        }

        @Override // io.reactivex.internal.observers.AbstractC17873a, io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f56512i) {
                this.f56512i = true;
                this.f58503k.clear();
                this.f56509d.onComplete();
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16927a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll;
            do {
                poll = this.f56511h.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f58503k.add((Object) C17871a.m16931a(this.f58504l.apply(poll), "The keySelector returned a null key")));
            return poll;
        }

        @Override // io.reactivex.internal.observers.AbstractC17873a, io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f58503k.clear();
            super.clear();
        }
    }
}
