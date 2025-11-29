package f.a.b0.e.d;

import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* compiled from: ObservableTake.java */
/* loaded from: classes2.dex */
public final class w<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final long f14403c;

    /* compiled from: ObservableTake.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14404b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f14405c;

        /* renamed from: d  reason: collision with root package name */
        public b f14406d;

        /* renamed from: e  reason: collision with root package name */
        public long f14407e;

        public a(r<? super T> rVar, long j) {
            this.f14404b = rVar;
            this.f14407e = j;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14406d.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14406d.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.f14405c) {
                this.f14405c = true;
                this.f14406d.dispose();
                this.f14404b.onComplete();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.f14405c) {
                f.a.e0.a.b(th);
                return;
            }
            this.f14405c = true;
            this.f14406d.dispose();
            this.f14404b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.f14405c) {
                long j = this.f14407e;
                this.f14407e = j - 1;
                if (j > 0) {
                    boolean z = this.f14407e == 0;
                    this.f14404b.onNext(t);
                    if (z) {
                        onComplete();
                    }
                }
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14406d, bVar)) {
                this.f14406d = bVar;
                if (this.f14407e == 0) {
                    this.f14405c = true;
                    bVar.dispose();
                    EmptyDisposable.complete(this.f14404b);
                    return;
                }
                this.f14404b.onSubscribe(this);
            }
        }
    }

    public w(p<T> pVar, long j) {
        super(pVar);
        this.f14403c = j;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14330b.a(new a(rVar, this.f14403c));
    }
}
