package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.observers.AbstractC17873a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.operators.observable.ah */
/* loaded from: classes3.dex */
public final class C18250ah<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f58091b;

    public C18250ah(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        super(aeVar);
        this.f58091b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18251a(agVar, this.f58091b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ah$a */
    /* loaded from: classes.dex */
    static final class C18251a<T> extends AbstractC17873a<T, T> {

        /* renamed from: k */
        final AbstractC17784r<? super T> f58092k;

        C18251a(AbstractC17742ag<? super T> agVar, AbstractC17784r<? super T> rVar) {
            super(agVar);
            this.f58092k = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.f56513j == 0) {
                try {
                    if (this.f58092k.test(t)) {
                        this.f56509d.onNext(t);
                    }
                } catch (Throwable th) {
                    m16926a(th);
                }
            } else {
                this.f56509d.onNext(null);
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
            } while (!this.f58092k.test(poll));
            return poll;
        }
    }
}
