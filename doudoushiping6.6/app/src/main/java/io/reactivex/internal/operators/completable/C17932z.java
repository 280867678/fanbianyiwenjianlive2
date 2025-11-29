package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.AbstractC17874b;

/* renamed from: io.reactivex.internal.operators.completable.z */
/* loaded from: classes.dex */
public final class C17932z<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17814g f56698a;

    public C17932z(AbstractC17814g gVar) {
        this.f56698a = gVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f56698a.mo16999a(new C17933a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.z$a */
    /* loaded from: classes.dex */
    static final class C17933a extends AbstractC17874b<Void> implements AbstractC17785d {

        /* renamed from: d */
        final AbstractC17742ag<?> f56699d;

        /* renamed from: g */
        AbstractC17789b f56700g;

        /* renamed from: a */
        public Void poll() throws Exception {
            return null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return i & 2;
        }

        C17933a(AbstractC17742ag<?> agVar) {
            this.f56699d = agVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f56699d.onComplete();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.f56699d.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f56700g, bVar)) {
                this.f56700g = bVar;
                this.f56699d.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56700g.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56700g.isDisposed();
        }
    }
}
