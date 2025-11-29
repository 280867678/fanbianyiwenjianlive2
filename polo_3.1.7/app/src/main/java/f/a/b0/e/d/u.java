package f.a.b0.e.d;

import f.a.p;
import f.a.r;
import f.a.t;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* compiled from: ObservableSingleSingle.java */
/* loaded from: classes2.dex */
public final class u<T> extends t<T> {

    /* renamed from: a  reason: collision with root package name */
    public final p<? extends T> f14392a;

    /* renamed from: b  reason: collision with root package name */
    public final T f14393b;

    /* compiled from: ObservableSingleSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final f.a.u<? super T> f14394b;

        /* renamed from: c  reason: collision with root package name */
        public final T f14395c;

        /* renamed from: d  reason: collision with root package name */
        public b f14396d;

        /* renamed from: e  reason: collision with root package name */
        public T f14397e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f14398f;

        public a(f.a.u<? super T> uVar, T t) {
            this.f14394b = uVar;
            this.f14395c = t;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14396d.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14396d.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.f14398f) {
                this.f14398f = true;
                T t = this.f14397e;
                this.f14397e = null;
                if (t == null) {
                    t = this.f14395c;
                }
                if (t != null) {
                    this.f14394b.onSuccess(t);
                } else {
                    this.f14394b.onError(new NoSuchElementException());
                }
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.f14398f) {
                f.a.e0.a.b(th);
                return;
            }
            this.f14398f = true;
            this.f14394b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.f14398f) {
                if (this.f14397e != null) {
                    this.f14398f = true;
                    this.f14396d.dispose();
                    this.f14394b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f14397e = t;
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14396d, bVar)) {
                this.f14396d = bVar;
                this.f14394b.onSubscribe(this);
            }
        }
    }

    public u(p<? extends T> pVar, T t) {
        this.f14392a = pVar;
        this.f14393b = t;
    }

    @Override // f.a.t
    public void b(f.a.u<? super T> uVar) {
        this.f14392a.a(new a(uVar, this.f14393b));
    }
}
