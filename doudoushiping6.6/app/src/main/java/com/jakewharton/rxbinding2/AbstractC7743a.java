package com.jakewharton.rxbinding2;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;

/* renamed from: com.jakewharton.rxbinding2.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7743a<T> extends AbstractC18590z<T> {
    /* renamed from: a */
    protected abstract T mo43748a();

    /* renamed from: b */
    protected abstract void mo43747b(AbstractC17742ag<? super T> agVar);

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected final void mo409a(AbstractC17742ag<? super T> agVar) {
        mo43747b((AbstractC17742ag) agVar);
        agVar.onNext(mo43748a());
    }

    /* renamed from: b */
    public final AbstractC18590z<T> m43962b() {
        return new C7744a();
    }

    /* renamed from: com.jakewharton.rxbinding2.a$a */
    /* loaded from: classes4.dex */
    private final class C7744a extends AbstractC18590z<T> {
        C7744a() {
        }

        @Override // io.reactivex.AbstractC18590z
        /* renamed from: a */
        protected void mo409a(AbstractC17742ag<? super T> agVar) {
            AbstractC7743a.this.mo43747b((AbstractC17742ag) agVar);
        }
    }
}
