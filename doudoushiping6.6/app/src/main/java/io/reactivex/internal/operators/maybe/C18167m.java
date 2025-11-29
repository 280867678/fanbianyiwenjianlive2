package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17874b;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Iterator;

/* renamed from: io.reactivex.internal.operators.maybe.m */
/* loaded from: classes.dex */
public final class C18167m<T, R> extends AbstractC18590z<R> {

    /* renamed from: a */
    final AbstractC18587w<T> f57632a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f57633b;

    public C18167m(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
        this.f57632a = wVar;
        this.f57633b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        this.f57632a.mo15538a(new C18168a(agVar, this.f57633b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.m$a */
    /* loaded from: classes.dex */
    static final class C18168a<T, R> extends AbstractC17874b<R> implements AbstractC18584t<T> {

        /* renamed from: d */
        final AbstractC17742ag<? super R> f57634d;

        /* renamed from: g */
        final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f57635g;

        /* renamed from: h */
        AbstractC17789b f57636h;

        /* renamed from: i */
        volatile Iterator<? extends R> f57637i;

        /* renamed from: j */
        volatile boolean f57638j;

        /* renamed from: k */
        boolean f57639k;

        C18168a(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
            this.f57634d = agVar;
            this.f57635g = hVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57636h, bVar)) {
                this.f57636h = bVar;
                this.f57634d.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            AbstractC17742ag<? super R> agVar = this.f57634d;
            try {
                Iterator<? extends R> it2 = this.f57635g.apply(t).iterator();
                if (!it2.hasNext()) {
                    agVar.onComplete();
                    return;
                }
                this.f57637i = it2;
                if (this.f57639k) {
                    agVar.onNext(null);
                    agVar.onComplete();
                    return;
                }
                while (!this.f57638j) {
                    try {
                        agVar.onNext((R) it2.next());
                        if (!this.f57638j) {
                            try {
                                if (!it2.hasNext()) {
                                    agVar.onComplete();
                                    return;
                                }
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                agVar.onError(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        agVar.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                agVar.onError(th3);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57636h = DisposableHelper.DISPOSED;
            this.f57634d.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57634d.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57638j = true;
            this.f57636h.dispose();
            this.f57636h = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57638j;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f57639k = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f57637i = null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f57637i == null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f57637i;
            if (it2 == null) {
                return null;
            }
            R r = (R) C17871a.m16931a(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f57637i = null;
            }
            return r;
        }
    }
}
