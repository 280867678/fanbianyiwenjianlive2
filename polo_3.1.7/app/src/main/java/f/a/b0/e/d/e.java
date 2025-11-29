package f.a.b0.e.d;

import f.a.b0.c.b;
import f.a.p;
import f.a.r;
import f.a.t;
import f.a.u;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* compiled from: ObservableElementAtSingle.java */
/* loaded from: classes2.dex */
public final class e<T> extends t<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    public final p<T> f14348a;

    /* renamed from: b  reason: collision with root package name */
    public final long f14349b;

    /* renamed from: c  reason: collision with root package name */
    public final T f14350c;

    /* compiled from: ObservableElementAtSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, f.a.y.b {

        /* renamed from: b  reason: collision with root package name */
        public final u<? super T> f14351b;

        /* renamed from: c  reason: collision with root package name */
        public final long f14352c;

        /* renamed from: d  reason: collision with root package name */
        public final T f14353d;

        /* renamed from: e  reason: collision with root package name */
        public f.a.y.b f14354e;

        /* renamed from: f  reason: collision with root package name */
        public long f14355f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f14356g;

        public a(u<? super T> uVar, long j, T t) {
            this.f14351b = uVar;
            this.f14352c = j;
            this.f14353d = t;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14354e.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14354e.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.f14356g) {
                this.f14356g = true;
                T t = this.f14353d;
                if (t != null) {
                    this.f14351b.onSuccess(t);
                } else {
                    this.f14351b.onError(new NoSuchElementException());
                }
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.f14356g) {
                f.a.e0.a.b(th);
                return;
            }
            this.f14356g = true;
            this.f14351b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.f14356g) {
                long j = this.f14355f;
                if (j == this.f14352c) {
                    this.f14356g = true;
                    this.f14354e.dispose();
                    this.f14351b.onSuccess(t);
                    return;
                }
                this.f14355f = j + 1;
            }
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (DisposableHelper.validate(this.f14354e, bVar)) {
                this.f14354e = bVar;
                this.f14351b.onSubscribe(this);
            }
        }
    }

    public e(p<T> pVar, long j, T t) {
        this.f14348a = pVar;
        this.f14349b = j;
        this.f14350c = t;
    }

    @Override // f.a.t
    public void b(u<? super T> uVar) {
        this.f14348a.a(new a(uVar, this.f14349b, this.f14350c));
    }
}
