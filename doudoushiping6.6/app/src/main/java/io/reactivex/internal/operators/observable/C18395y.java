package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.observers.AbstractC17873a;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.observable.y */
/* loaded from: classes3.dex */
public final class C18395y<T, K> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super T, K> f58505b;

    /* renamed from: c */
    final AbstractC17770d<? super K, ? super K> f58506c;

    public C18395y(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, K> hVar, AbstractC17770d<? super K, ? super K> dVar) {
        super(aeVar);
        this.f58505b = hVar;
        this.f58506c = dVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18396a(agVar, this.f58505b, this.f58506c));
    }

    /* renamed from: io.reactivex.internal.operators.observable.y$a */
    /* loaded from: classes.dex */
    static final class C18396a<T, K> extends AbstractC17873a<T, T> {

        /* renamed from: k */
        final AbstractC17774h<? super T, K> f58507k;

        /* renamed from: l */
        final AbstractC17770d<? super K, ? super K> f58508l;

        /* renamed from: m */
        K f58509m;

        /* renamed from: n */
        boolean f58510n;

        C18396a(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super T, K> hVar, AbstractC17770d<? super K, ? super K> dVar) {
            super(agVar);
            this.f58507k = hVar;
            this.f58508l = dVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f56512i) {
                if (this.f56513j != 0) {
                    this.f56509d.onNext(t);
                    return;
                }
                try {
                    K apply = this.f58507k.apply(t);
                    if (this.f58510n) {
                        boolean a = this.f58508l.mo16929a((K) this.f58509m, apply);
                        this.f58509m = apply;
                        if (a) {
                            return;
                        }
                    } else {
                        this.f58510n = true;
                        this.f58509m = apply;
                    }
                    this.f56509d.onNext(t);
                } catch (Throwable th) {
                    m16926a(th);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16927a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            while (true) {
                T poll = this.f56511h.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f58507k.apply(poll);
                if (!this.f58510n) {
                    this.f58510n = true;
                    this.f58509m = apply;
                    return poll;
                } else if (!this.f58508l.mo16929a((K) this.f58509m, apply)) {
                    this.f58509m = apply;
                    return poll;
                } else {
                    this.f58509m = apply;
                }
            }
        }
    }
}
