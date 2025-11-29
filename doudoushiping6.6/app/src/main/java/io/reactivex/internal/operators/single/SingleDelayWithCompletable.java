package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.C17887o;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleDelayWithCompletable<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58629a;

    /* renamed from: b */
    final AbstractC17814g f58630b;

    public SingleDelayWithCompletable(AbstractC17761ao<T> aoVar, AbstractC17814g gVar) {
        this.f58629a = aoVar;
        this.f58630b = gVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58630b.mo16999a(new OtherObserver(alVar, this.f58629a));
    }

    /* loaded from: classes.dex */
    static final class OtherObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = -8565274649390031272L;
        final AbstractC17751al<? super T> actual;
        final AbstractC17761ao<T> source;

        OtherObserver(AbstractC17751al<? super T> alVar, AbstractC17761ao<T> aoVar) {
            this.actual = alVar;
            this.source = aoVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.source.mo17163a(new C17887o(this, this.actual));
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
