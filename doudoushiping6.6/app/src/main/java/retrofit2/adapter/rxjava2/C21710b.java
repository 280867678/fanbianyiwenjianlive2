package retrofit2.adapter.rxjava2;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p470e.C17793a;
import retrofit2.AbstractC21751c;
import retrofit2.AbstractC21755e;
import retrofit2.C21806r;

/* renamed from: retrofit2.adapter.rxjava2.b */
/* loaded from: classes.dex */
final class C21710b<T> extends AbstractC18590z<C21806r<T>> {

    /* renamed from: a */
    private final AbstractC21751c<T> f67404a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21710b(AbstractC21751c<T> cVar) {
        this.f67404a = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super C21806r<T>> agVar) {
        AbstractC21751c<T> e = this.f67404a.mo351e();
        C21711a aVar = new C21711a(e, agVar);
        agVar.onSubscribe(aVar);
        e.mo355a(aVar);
    }

    /* renamed from: retrofit2.adapter.rxjava2.b$a */
    /* loaded from: classes.dex */
    private static final class C21711a<T> implements AbstractC17789b, AbstractC21755e<T> {

        /* renamed from: a */
        boolean f67405a = false;

        /* renamed from: b */
        private final AbstractC21751c<?> f67406b;

        /* renamed from: c */
        private final AbstractC17742ag<? super C21806r<T>> f67407c;

        /* renamed from: d */
        private volatile boolean f67408d;

        C21711a(AbstractC21751c<?> cVar, AbstractC17742ag<? super C21806r<T>> agVar) {
            this.f67406b = cVar;
            this.f67407c = agVar;
        }

        @Override // retrofit2.AbstractC21755e
        /* renamed from: a */
        public void mo364a(AbstractC21751c<T> cVar, C21806r<T> rVar) {
            if (!this.f67408d) {
                try {
                    this.f67407c.onNext(rVar);
                    if (!this.f67408d) {
                        this.f67405a = true;
                        this.f67407c.onComplete();
                    }
                } catch (Throwable th) {
                    if (this.f67405a) {
                        C17793a.m17090a(th);
                    } else if (!this.f67408d) {
                        try {
                            this.f67407c.onError(th);
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            C17793a.m17090a(new CompositeException(th, th2));
                        }
                    }
                }
            }
        }

        @Override // retrofit2.AbstractC21755e
        /* renamed from: a */
        public void mo365a(AbstractC21751c<T> cVar, Throwable th) {
            if (!cVar.mo352d()) {
                try {
                    this.f67407c.onError(th);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    C17793a.m17090a(new CompositeException(th, th2));
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f67408d = true;
            this.f67406b.mo353c();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f67408d;
        }
    }
}
