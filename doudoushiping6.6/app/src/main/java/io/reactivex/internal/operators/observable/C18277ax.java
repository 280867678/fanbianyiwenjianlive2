package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17873a;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.observable.ax */
/* loaded from: classes3.dex */
public final class C18277ax<T, U> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends U> f58147b;

    public C18277ax(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends U> hVar) {
        super(aeVar);
        this.f58147b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super U> agVar) {
        this.f58049a.subscribe(new C18278a(agVar, this.f58147b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ax$a */
    /* loaded from: classes.dex */
    static final class C18278a<T, U> extends AbstractC17873a<T, U> {

        /* renamed from: k */
        final AbstractC17774h<? super T, ? extends U> f58148k;

        C18278a(AbstractC17742ag<? super U> agVar, AbstractC17774h<? super T, ? extends U> hVar) {
            super(agVar);
            this.f58148k = hVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f56512i) {
                if (this.f56513j != 0) {
                    this.f56509d.onNext(null);
                    return;
                }
                try {
                    this.f56509d.onNext(C17871a.m16931a(this.f58148k.apply(t), "The mapper function returned a null value."));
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
        public U poll() throws Exception {
            T poll = this.f56511h.poll();
            if (poll != null) {
                return (U) C17871a.m16931a(this.f58148k.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }
    }
}
