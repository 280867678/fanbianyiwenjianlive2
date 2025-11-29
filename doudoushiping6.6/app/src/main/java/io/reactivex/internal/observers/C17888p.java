package io.reactivex.internal.observers;

import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.observers.p */
/* loaded from: classes.dex */
public final class C17888p<T> implements AbstractC17785d, AbstractC20361d {

    /* renamed from: a */
    final AbstractC20360c<? super T> f56570a;

    /* renamed from: b */
    AbstractC17789b f56571b;

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
    }

    public C17888p(AbstractC20360c<? super T> cVar) {
        this.f56570a = cVar;
    }

    @Override // io.reactivex.AbstractC17785d
    public void onComplete() {
        this.f56570a.onComplete();
    }

    @Override // io.reactivex.AbstractC17785d
    public void onError(Throwable th) {
        this.f56570a.onError(th);
    }

    @Override // io.reactivex.AbstractC17785d
    public void onSubscribe(AbstractC17789b bVar) {
        if (DisposableHelper.validate(this.f56571b, bVar)) {
            this.f56571b = bVar;
            this.f56570a.onSubscribe(this);
        }
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        this.f56571b.dispose();
    }
}
