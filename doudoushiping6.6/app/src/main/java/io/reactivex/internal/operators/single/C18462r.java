package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17753an;
import io.reactivex.AbstractC17761ao;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;

/* renamed from: io.reactivex.internal.operators.single.r */
/* loaded from: classes.dex */
public final class C18462r<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58768a;

    /* renamed from: b */
    final AbstractC17753an<? extends R, ? super T> f58769b;

    public C18462r(AbstractC17761ao<T> aoVar, AbstractC17753an<? extends R, ? super T> anVar) {
        this.f58768a = aoVar;
        this.f58769b = anVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        try {
            this.f58768a.mo17163a((AbstractC17751al) C17871a.m16931a(this.f58769b.m17166a(alVar), "The onLift returned a null SingleObserver"));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }
}
