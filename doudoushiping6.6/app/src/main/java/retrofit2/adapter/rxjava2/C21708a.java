package retrofit2.adapter.rxjava2;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p470e.C17793a;
import retrofit2.C21806r;

/* renamed from: retrofit2.adapter.rxjava2.a */
/* loaded from: classes.dex */
final class C21708a<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    private final AbstractC18590z<C21806r<T>> f67401a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21708a(AbstractC18590z<C21806r<T>> zVar) {
        this.f67401a = zVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f67401a.subscribe(new C21709a(agVar));
    }

    /* renamed from: retrofit2.adapter.rxjava2.a$a */
    /* loaded from: classes.dex */
    private static class C21709a<R> implements AbstractC17742ag<C21806r<R>> {

        /* renamed from: a */
        private final AbstractC17742ag<? super R> f67402a;

        /* renamed from: b */
        private boolean f67403b;

        C21709a(AbstractC17742ag<? super R> agVar) {
            this.f67402a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f67402a.onSubscribe(bVar);
        }

        /* renamed from: a */
        public void onNext(C21806r<R> rVar) {
            if (rVar.m289e()) {
                this.f67402a.onNext(rVar.m288f());
                return;
            }
            this.f67403b = true;
            HttpException httpException = new HttpException(rVar);
            try {
                this.f67402a.onError(httpException);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(new CompositeException(httpException, th));
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f67403b) {
                this.f67402a.onComplete();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.f67403b) {
                this.f67402a.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            C17793a.m17090a(assertionError);
        }
    }
}
