package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import java.util.Iterator;

/* renamed from: io.reactivex.internal.operators.observable.by */
/* loaded from: classes3.dex */
public final class C18339by<T, U, V> extends AbstractC18590z<V> {

    /* renamed from: a */
    final AbstractC18590z<? extends T> f58337a;

    /* renamed from: b */
    final Iterable<U> f58338b;

    /* renamed from: c */
    final AbstractC17769c<? super T, ? super U, ? extends V> f58339c;

    public C18339by(AbstractC18590z<? extends T> zVar, Iterable<U> iterable, AbstractC17769c<? super T, ? super U, ? extends V> cVar) {
        this.f58337a = zVar;
        this.f58338b = iterable;
        this.f58339c = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super V> agVar) {
        try {
            Iterator it2 = (Iterator) C17871a.m16931a(this.f58338b.iterator(), "The iterator returned by other is null");
            try {
                if (!it2.hasNext()) {
                    EmptyDisposable.complete(agVar);
                } else {
                    this.f58337a.subscribe(new C18340a(agVar, it2, this.f58339c));
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, agVar);
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            EmptyDisposable.error(th2, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.by$a */
    /* loaded from: classes.dex */
    static final class C18340a<T, U, V> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super V> f58340a;

        /* renamed from: b */
        final Iterator<U> f58341b;

        /* renamed from: c */
        final AbstractC17769c<? super T, ? super U, ? extends V> f58342c;

        /* renamed from: d */
        AbstractC17789b f58343d;

        /* renamed from: e */
        boolean f58344e;

        C18340a(AbstractC17742ag<? super V> agVar, Iterator<U> it2, AbstractC17769c<? super T, ? super U, ? extends V> cVar) {
            this.f58340a = agVar;
            this.f58341b = it2;
            this.f58342c = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58343d, bVar)) {
                this.f58343d = bVar;
                this.f58340a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58343d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58343d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58344e) {
                try {
                    try {
                        this.f58340a.onNext(C17871a.m16931a(this.f58342c.apply(t, C17871a.m16931a(this.f58341b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                        try {
                            if (!this.f58341b.hasNext()) {
                                this.f58344e = true;
                                this.f58343d.dispose();
                                this.f58340a.onComplete();
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            m16702a(th);
                        }
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        m16702a(th2);
                    }
                } catch (Throwable th3) {
                    C17797a.m17024b(th3);
                    m16702a(th3);
                }
            }
        }

        /* renamed from: a */
        void m16702a(Throwable th) {
            this.f58344e = true;
            this.f58343d.dispose();
            this.f58340a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58344e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58344e = true;
            this.f58340a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58344e) {
                this.f58344e = true;
                this.f58340a.onComplete();
            }
        }
    }
}
