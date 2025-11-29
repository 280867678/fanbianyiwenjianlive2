package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17816i;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.ap */
/* loaded from: classes3.dex */
public final class C18263ap<T, S> extends AbstractC18590z<T> {

    /* renamed from: a */
    final Callable<S> f58118a;

    /* renamed from: b */
    final AbstractC17769c<S, AbstractC17816i<T>, S> f58119b;

    /* renamed from: c */
    final AbstractC17773g<? super S> f58120c;

    public C18263ap(Callable<S> callable, AbstractC17769c<S, AbstractC17816i<T>, S> cVar, AbstractC17773g<? super S> gVar) {
        this.f58118a = callable;
        this.f58119b = cVar;
        this.f58120c = gVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        try {
            C18264a aVar = new C18264a(agVar, this.f58119b, this.f58120c, this.f58118a.call());
            agVar.onSubscribe(aVar);
            aVar.m16720a();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ap$a */
    /* loaded from: classes.dex */
    static final class C18264a<T, S> implements AbstractC17789b, AbstractC17816i<T> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58121a;

        /* renamed from: b */
        final AbstractC17769c<S, ? super AbstractC17816i<T>, S> f58122b;

        /* renamed from: c */
        final AbstractC17773g<? super S> f58123c;

        /* renamed from: d */
        S f58124d;

        /* renamed from: e */
        volatile boolean f58125e;

        /* renamed from: f */
        boolean f58126f;

        /* renamed from: g */
        boolean f58127g;

        C18264a(AbstractC17742ag<? super T> agVar, AbstractC17769c<S, ? super AbstractC17816i<T>, S> cVar, AbstractC17773g<? super S> gVar, S s) {
            this.f58121a = agVar;
            this.f58122b = cVar;
            this.f58123c = gVar;
            this.f58124d = s;
        }

        /* renamed from: a */
        public void m16720a() {
            S s = this.f58124d;
            if (this.f58125e) {
                this.f58124d = null;
                m16719a(s);
                return;
            }
            AbstractC17769c<S, ? super AbstractC17816i<T>, S> cVar = this.f58122b;
            while (!this.f58125e) {
                this.f58127g = false;
                try {
                    s = cVar.apply(s, this);
                    if (this.f58126f) {
                        this.f58125e = true;
                        this.f58124d = null;
                        m16719a(s);
                        return;
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58124d = null;
                    this.f58125e = true;
                    onError(th);
                    m16719a(s);
                    return;
                }
            }
            this.f58124d = null;
            m16719a(s);
        }

        /* renamed from: a */
        private void m16719a(S s) {
            try {
                this.f58123c.accept(s);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58125e = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58125e;
        }

        @Override // io.reactivex.AbstractC17816i
        public void onNext(T t) {
            if (this.f58126f) {
                return;
            }
            if (this.f58127g) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.f58127g = true;
                this.f58121a.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17816i
        public void onError(Throwable th) {
            if (this.f58126f) {
                C17793a.m17090a(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f58126f = true;
            this.f58121a.onError(th);
        }

        @Override // io.reactivex.AbstractC17816i
        public void onComplete() {
            if (!this.f58126f) {
                this.f58126f = true;
                this.f58121a.onComplete();
            }
        }
    }
}
