package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.observers.AbstractC17873a;
import io.reactivex.p468c.AbstractC17773g;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.observable.z */
/* loaded from: classes3.dex */
public final class C18397z<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17773g<? super T> f58511b;

    public C18397z(AbstractC17740ae<T> aeVar, AbstractC17773g<? super T> gVar) {
        super(aeVar);
        this.f58511b = gVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18398a(agVar, this.f58511b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.z$a */
    /* loaded from: classes.dex */
    static final class C18398a<T> extends AbstractC17873a<T, T> {

        /* renamed from: k */
        final AbstractC17773g<? super T> f58512k;

        C18398a(AbstractC17742ag<? super T> agVar, AbstractC17773g<? super T> gVar) {
            super(agVar);
            this.f58512k = gVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f56509d.onNext(t);
            if (this.f56513j == 0) {
                try {
                    this.f58512k.accept(t);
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
            T poll = this.f56511h.poll();
            if (poll != null) {
                this.f58512k.accept(poll);
            }
            return poll;
        }
    }
}
