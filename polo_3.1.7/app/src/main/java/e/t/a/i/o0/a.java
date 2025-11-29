package e.t.a.i.o0;

import com.slzhibo.library.utils.rxjava2adapter.HttpException;
import f.a.m;
import f.a.r;
import f.a.y.b;
import io.reactivex.exceptions.CompositeException;
import retrofit2.Response;

/* compiled from: BodyObservable.java */
/* loaded from: classes2.dex */
public final class a<T> extends m<T> {

    /* renamed from: b  reason: collision with root package name */
    public final m<Response<T>> f14041b;

    /* compiled from: BodyObservable.java */
    /* renamed from: e.t.a.i.o0.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0164a<R> implements r<Response<R>> {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super R> f14042b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f14043c;

        public C0164a(r<? super R> rVar) {
            this.f14042b = rVar;
        }

        /* renamed from: a */
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.f14042b.onNext(response.body());
                return;
            }
            this.f14043c = true;
            HttpException httpException = new HttpException(response);
            try {
                this.f14042b.onError(httpException);
            } catch (Throwable th) {
                f.a.z.a.b(th);
                f.a.e0.a.b(new CompositeException(httpException, th));
            }
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.f14043c) {
                this.f14042b.onComplete();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (!this.f14043c) {
                this.f14042b.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            f.a.e0.a.b(assertionError);
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            this.f14042b.onSubscribe(bVar);
        }
    }

    public a(m<Response<T>> mVar) {
        this.f14041b = mVar;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14041b.a(new C0164a(rVar));
    }
}
