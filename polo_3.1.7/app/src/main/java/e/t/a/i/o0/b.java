package e.t.a.i.o0;

import f.a.m;
import f.a.r;
import io.reactivex.exceptions.CompositeException;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: CallEnqueueObservable.java */
/* loaded from: classes2.dex */
public final class b<T> extends m<Response<T>> {

    /* renamed from: b  reason: collision with root package name */
    public final Call<T> f14044b;

    /* compiled from: CallEnqueueObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements f.a.y.b, Callback<T> {

        /* renamed from: b  reason: collision with root package name */
        public final Call<?> f14045b;

        /* renamed from: c  reason: collision with root package name */
        public final r<? super Response<T>> f14046c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14047d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f14048e = false;

        public a(Call<?> call, r<? super Response<T>> rVar) {
            this.f14045b = call;
            this.f14046c = rVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14047d = true;
            this.f14045b.cancel();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14047d;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<T> call, Throwable th) {
            if (!call.isCanceled()) {
                try {
                    this.f14046c.onError(th);
                } catch (Throwable th2) {
                    f.a.z.a.b(th2);
                    f.a.e0.a.b(new CompositeException(th, th2));
                }
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<T> call, Response<T> response) {
            if (!this.f14047d) {
                try {
                    this.f14046c.onNext(response);
                    if (!this.f14047d) {
                        this.f14048e = true;
                        this.f14046c.onComplete();
                    }
                } catch (Throwable th) {
                    f.a.z.a.b(th);
                    if (this.f14048e) {
                        f.a.e0.a.b(th);
                    } else if (!this.f14047d) {
                        try {
                            this.f14046c.onError(th);
                        } catch (Throwable th2) {
                            f.a.z.a.b(th2);
                            f.a.e0.a.b(new CompositeException(th, th2));
                        }
                    }
                }
            }
        }
    }

    public b(Call<T> call) {
        this.f14044b = call;
    }

    @Override // f.a.m
    public void b(r<? super Response<T>> rVar) {
        Call<T> clone = this.f14044b.clone();
        a aVar = new a(clone, rVar);
        rVar.onSubscribe(aVar);
        if (!aVar.isDisposed()) {
            clone.enqueue(aVar);
        }
    }
}
