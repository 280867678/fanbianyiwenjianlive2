package f.a.b0.e.d;

import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: ObservableHide.java */
/* loaded from: classes2.dex */
public final class m<T> extends f.a.b0.e.d.a<T, T> {

    /* compiled from: ObservableHide.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14375b;

        /* renamed from: c  reason: collision with root package name */
        public b f14376c;

        public a(r<? super T> rVar) {
            this.f14375b = rVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14376c.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14376c.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14375b.onComplete();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14375b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.f14375b.onNext(t);
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14376c, bVar)) {
                this.f14376c = bVar;
                this.f14375b.onSubscribe(this);
            }
        }
    }

    public m(p<T> pVar) {
        super(pVar);
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14330b.a(new a(rVar));
    }
}
