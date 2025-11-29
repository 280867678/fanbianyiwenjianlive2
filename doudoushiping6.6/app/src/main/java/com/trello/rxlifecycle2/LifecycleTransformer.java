package com.trello.rxlifecycle2;

import com.trello.rxlifecycle2.internal.Preconditions;
import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC17762ap;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC17815h;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18561p;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18588x;
import io.reactivex.AbstractC18590z;
import io.reactivex.BackpressureStrategy;
import javax.annotation.ParametersAreNonnullByDefault;
import org.p551b.AbstractC20359b;

@ParametersAreNonnullByDefault
/* loaded from: classes3.dex */
public final class LifecycleTransformer<T> implements AbstractC17741af<T, T>, AbstractC17762ap<T, T>, AbstractC17815h, AbstractC18561p<T, T>, AbstractC18588x<T, T> {
    final AbstractC18590z<?> observable;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleTransformer(AbstractC18590z<?> zVar) {
        Preconditions.checkNotNull(zVar, "observable == null");
        this.observable = zVar;
    }

    @Override // io.reactivex.AbstractC17741af
    public AbstractC17740ae<T> apply(AbstractC18590z<T> zVar) {
        return zVar.m15074u(this.observable);
    }

    @Override // io.reactivex.AbstractC18561p
    public AbstractC20359b<T> apply(AbstractC18536j<T> jVar) {
        return jVar.m16033u(this.observable.m15463a(BackpressureStrategy.LATEST));
    }

    @Override // io.reactivex.AbstractC17762ap
    public AbstractC17761ao<T> apply(AbstractC17748ai<T> aiVar) {
        return aiVar.m17182h(this.observable.m15075u());
    }

    @Override // io.reactivex.AbstractC18588x
    public AbstractC18587w<T> apply(AbstractC18571q<T> qVar) {
        return qVar.m15671j(this.observable.m15078t());
    }

    @Override // io.reactivex.AbstractC17815h
    public AbstractC17814g apply(AbstractC17725a aVar) {
        return AbstractC17725a.m17385a(aVar, this.observable.m15092p(Functions.CANCEL_COMPLETABLE));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.observable.equals(((LifecycleTransformer) obj).observable);
    }

    public int hashCode() {
        return this.observable.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.observable + '}';
    }
}
