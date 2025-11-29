package retrofit2.adapter.rxjava2;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p470e.C17793a;
import retrofit2.C21806r;

/* renamed from: retrofit2.adapter.rxjava2.e */
/* loaded from: classes.dex */
final class C21715e<T> extends AbstractC18590z<C21714d<T>> {

    /* renamed from: a */
    private final AbstractC18590z<C21806r<T>> f67414a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21715e(AbstractC18590z<C21806r<T>> zVar) {
        this.f67414a = zVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super C21714d<T>> agVar) {
        this.f67414a.subscribe(new C21716a(agVar));
    }

    /* renamed from: retrofit2.adapter.rxjava2.e$a */
    /* loaded from: classes.dex */
    private static class C21716a<R> implements AbstractC17742ag<C21806r<R>> {

        /* renamed from: a */
        private final AbstractC17742ag<? super C21714d<R>> f67415a;

        C21716a(AbstractC17742ag<? super C21714d<R>> agVar) {
            this.f67415a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f67415a.onSubscribe(bVar);
        }

        /* renamed from: a */
        public void onNext(C21806r<R> rVar) {
            this.f67415a.onNext(C21714d.m412a(rVar));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            try {
                this.f67415a.onNext(C21714d.m413a(th));
                this.f67415a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f67415a.onError(th2);
                } catch (Throwable th3) {
                    C17797a.m17024b(th3);
                    C17793a.m17090a(new CompositeException(th2, th3));
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f67415a.onComplete();
        }
    }
}
