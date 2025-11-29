package e.t.a.i.o0;

import f.a.m;
import f.a.r;
import f.a.y.b;
import io.reactivex.exceptions.CompositeException;
import retrofit2.Call;
import retrofit2.Response;

/* compiled from: CallExecuteObservable.java */
/* loaded from: classes2.dex */
public final class c<T> extends m<Response<T>> {

    /* renamed from: b  reason: collision with root package name */
    public final Call<T> f14049b;

    /* compiled from: CallExecuteObservable.java */
    /* loaded from: classes2.dex */
    public static final class a implements b {

        /* renamed from: b  reason: collision with root package name */
        public final Call<?> f14050b;

        /* renamed from: c  reason: collision with root package name */
        public volatile boolean f14051c;

        public a(Call<?> call) {
            this.f14050b = call;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14051c = true;
            this.f14050b.cancel();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14051c;
        }
    }

    public c(Call<T> call) {
        this.f14049b = call;
    }

    @Override // f.a.m
    public void b(r<? super Response<T>> rVar) {
        boolean z;
        Throwable th;
        Call<T> clone = this.f14049b.clone();
        a aVar = new a(clone);
        rVar.onSubscribe(aVar);
        if (!aVar.isDisposed()) {
            try {
                Response<T> execute = clone.execute();
                if (!aVar.isDisposed()) {
                    rVar.onNext(execute);
                }
                if (!aVar.isDisposed()) {
                    try {
                        rVar.onComplete();
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        f.a.z.a.b(th);
                        if (z) {
                            f.a.e0.a.b(th);
                        } else if (!aVar.isDisposed()) {
                            try {
                                rVar.onError(th);
                            } catch (Throwable th3) {
                                f.a.z.a.b(th3);
                                f.a.e0.a.b(new CompositeException(th, th3));
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
    }
}
