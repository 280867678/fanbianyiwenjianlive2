package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.bd */
/* loaded from: classes3.dex */
public final class C18290bd<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58176a;

    /* renamed from: b */
    final AbstractC17769c<T, T, T> f58177b;

    public C18290bd(AbstractC17740ae<T> aeVar, AbstractC17769c<T, T, T> cVar) {
        this.f58176a = aeVar;
        this.f58177b = cVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f58176a.subscribe(new C18291a(tVar, this.f58177b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bd$a */
    /* loaded from: classes.dex */
    static final class C18291a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f58178a;

        /* renamed from: b */
        final AbstractC17769c<T, T, T> f58179b;

        /* renamed from: c */
        boolean f58180c;

        /* renamed from: d */
        T f58181d;

        /* renamed from: e */
        AbstractC17789b f58182e;

        C18291a(AbstractC18584t<? super T> tVar, AbstractC17769c<T, T, T> cVar) {
            this.f58178a = tVar;
            this.f58179b = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58182e, bVar)) {
                this.f58182e = bVar;
                this.f58178a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58180c) {
                T t2 = this.f58181d;
                if (t2 == null) {
                    this.f58181d = t;
                    return;
                }
                try {
                    this.f58181d = (T) C17871a.m16931a((Object) this.f58179b.apply(t2, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58182e.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58180c) {
                C17793a.m17090a(th);
                return;
            }
            this.f58180c = true;
            this.f58181d = null;
            this.f58178a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58180c) {
                this.f58180c = true;
                T t = this.f58181d;
                this.f58181d = null;
                if (t != null) {
                    this.f58178a.onSuccess(t);
                } else {
                    this.f58178a.onComplete();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58182e.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58182e.isDisposed();
        }
    }
}
