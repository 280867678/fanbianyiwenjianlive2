package f.a.b0.e.d;

import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: ObservableSkip.java */
/* loaded from: classes2.dex */
public final class v<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final long f14399c;

    /* compiled from: ObservableSkip.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14400b;

        /* renamed from: c  reason: collision with root package name */
        public long f14401c;

        /* renamed from: d  reason: collision with root package name */
        public b f14402d;

        public a(r<? super T> rVar, long j) {
            this.f14400b = rVar;
            this.f14401c = j;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14402d.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14402d.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14400b.onComplete();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14400b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            long j = this.f14401c;
            if (j != 0) {
                this.f14401c = j - 1;
            } else {
                this.f14400b.onNext(t);
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14402d, bVar)) {
                this.f14402d = bVar;
                this.f14400b.onSubscribe(this);
            }
        }
    }

    public v(p<T> pVar, long j) {
        super(pVar);
        this.f14399c = j;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14330b.a(new a(rVar, this.f14399c));
    }
}
