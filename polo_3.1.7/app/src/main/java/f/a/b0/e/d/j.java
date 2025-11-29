package f.a.b0.e.d;

import f.a.b0.d.b;
import f.a.m;
import f.a.r;

/* compiled from: ObservableFromArray.java */
/* loaded from: classes2.dex */
public final class j<T> extends m<T> {

    /* renamed from: b  reason: collision with root package name */
    public final T[] f14361b;

    /* compiled from: ObservableFromArray.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends b<T> {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14362b;

        /* renamed from: c  reason: collision with root package name */
        public final T[] f14363c;

        /* renamed from: d  reason: collision with root package name */
        public int f14364d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f14365e;

        /* renamed from: f  reason: collision with root package name */
        public volatile boolean f14366f;

        public a(r<? super T> rVar, T[] tArr) {
            this.f14362b = rVar;
            this.f14363c = tArr;
        }

        public void a() {
            T[] tArr = this.f14363c;
            int length = tArr.length;
            for (int i2 = 0; i2 < length && !isDisposed(); i2++) {
                T t = tArr[i2];
                if (t == null) {
                    r<? super T> rVar = this.f14362b;
                    rVar.onError(new NullPointerException("The element at index " + i2 + " is null"));
                    return;
                }
                this.f14362b.onNext(t);
            }
            if (!isDisposed()) {
                this.f14362b.onComplete();
            }
        }

        @Override // f.a.b0.c.k
        public void clear() {
            this.f14364d = this.f14363c.length;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14366f = true;
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14366f;
        }

        @Override // f.a.b0.c.k
        public boolean isEmpty() {
            return this.f14364d == this.f14363c.length;
        }

        @Override // f.a.b0.c.k
        public T poll() {
            int i2 = this.f14364d;
            T[] tArr = this.f14363c;
            if (i2 == tArr.length) {
                return null;
            }
            this.f14364d = i2 + 1;
            T t = tArr[i2];
            f.a.b0.b.b.a((Object) t, "The array element is null");
            return t;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            if ((i2 & 1) == 0) {
                return 0;
            }
            this.f14365e = true;
            return 1;
        }
    }

    public j(T[] tArr) {
        this.f14361b = tArr;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        a aVar = new a(rVar, this.f14361b);
        rVar.onSubscribe(aVar);
        if (!aVar.f14365e) {
            aVar.a();
        }
    }
}
