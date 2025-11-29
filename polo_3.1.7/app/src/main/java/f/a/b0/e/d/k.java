package f.a.b0.e.d;

import f.a.b0.d.b;
import f.a.m;
import f.a.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;

/* compiled from: ObservableFromIterable.java */
/* loaded from: classes2.dex */
public final class k<T> extends m<T> {

    /* renamed from: b  reason: collision with root package name */
    public final Iterable<? extends T> f14367b;

    /* compiled from: ObservableFromIterable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends b<T> {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14368b;

        /* renamed from: c  reason: collision with root package name */
        public final Iterator<? extends T> f14369c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14370d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f14371e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f14372f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f14373g;

        public a(r<? super T> rVar, Iterator<? extends T> it) {
            this.f14368b = rVar;
            this.f14369c = it;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    Object next = this.f14369c.next();
                    f.a.b0.b.b.a(next, "The iterator returned a null value");
                    this.f14368b.onNext(next);
                    if (!isDisposed()) {
                        try {
                            if (!this.f14369c.hasNext()) {
                                if (!isDisposed()) {
                                    this.f14368b.onComplete();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            f.a.z.a.b(th);
                            this.f14368b.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    f.a.z.a.b(th2);
                    this.f14368b.onError(th2);
                    return;
                }
            }
        }

        @Override // f.a.b0.c.k
        public void clear() {
            this.f14372f = true;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14370d = true;
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14370d;
        }

        @Override // f.a.b0.c.k
        public boolean isEmpty() {
            return this.f14372f;
        }

        @Override // f.a.b0.c.k
        public T poll() {
            if (this.f14372f) {
                return null;
            }
            if (!this.f14373g) {
                this.f14373g = true;
            } else if (!this.f14369c.hasNext()) {
                this.f14372f = true;
                return null;
            }
            T t = (T) this.f14369c.next();
            f.a.b0.b.b.a((Object) t, "The iterator returned a null value");
            return t;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            if ((i2 & 1) == 0) {
                return 0;
            }
            this.f14371e = true;
            return 1;
        }
    }

    public k(Iterable<? extends T> iterable) {
        this.f14367b = iterable;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        try {
            Iterator<? extends T> it = this.f14367b.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(rVar);
                    return;
                }
                a aVar = new a(rVar, it);
                rVar.onSubscribe(aVar);
                if (!aVar.f14371e) {
                    aVar.a();
                }
            } catch (Throwable th) {
                f.a.z.a.b(th);
                EmptyDisposable.error(th, rVar);
            }
        } catch (Throwable th2) {
            f.a.z.a.b(th2);
            EmptyDisposable.error(th2, rVar);
        }
    }
}
