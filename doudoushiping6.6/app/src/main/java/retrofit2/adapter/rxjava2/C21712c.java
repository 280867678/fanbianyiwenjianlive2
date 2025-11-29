package retrofit2.adapter.rxjava2;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p470e.C17793a;
import retrofit2.AbstractC21751c;
import retrofit2.C21806r;

/* renamed from: retrofit2.adapter.rxjava2.c */
/* loaded from: classes.dex */
final class C21712c<T> extends AbstractC18590z<C21806r<T>> {

    /* renamed from: a */
    private final AbstractC21751c<T> f67409a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21712c(AbstractC21751c<T> cVar) {
        this.f67409a = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super C21806r<T>> agVar) {
        boolean z;
        Throwable th;
        AbstractC21751c<T> e = this.f67409a.mo351e();
        C21713a aVar = new C21713a(e);
        agVar.onSubscribe(aVar);
        try {
            C21806r<T> a = e.mo357a();
            if (!aVar.isDisposed()) {
                agVar.onNext(a);
            }
            if (!aVar.isDisposed()) {
                try {
                    agVar.onComplete();
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    C17797a.m17024b(th);
                    if (z) {
                        C17793a.m17090a(th);
                    } else if (!aVar.isDisposed()) {
                        try {
                            agVar.onError(th);
                        } catch (Throwable th3) {
                            C17797a.m17024b(th3);
                            C17793a.m17090a(new CompositeException(th, th3));
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    /* renamed from: retrofit2.adapter.rxjava2.c$a */
    /* loaded from: classes.dex */
    private static final class C21713a implements AbstractC17789b {

        /* renamed from: a */
        private final AbstractC21751c<?> f67410a;

        /* renamed from: b */
        private volatile boolean f67411b;

        C21713a(AbstractC21751c<?> cVar) {
            this.f67410a = cVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f67411b = true;
            this.f67410a.mo353c();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f67411b;
        }
    }
}
