package f.a.b0.e.d;

import f.a.a0.h;
import f.a.p;
import f.a.y.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: ObservableOnErrorReturn.java */
/* loaded from: classes2.dex */
public final class r<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final h<? super Throwable, ? extends T> f14388c;

    /* compiled from: ObservableOnErrorReturn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements f.a.r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final f.a.r<? super T> f14389b;

        /* renamed from: c  reason: collision with root package name */
        public final h<? super Throwable, ? extends T> f14390c;

        /* renamed from: d  reason: collision with root package name */
        public b f14391d;

        public a(f.a.r<? super T> rVar, h<? super Throwable, ? extends T> hVar) {
            this.f14389b = rVar;
            this.f14390c = hVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14391d.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14391d.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14389b.onComplete();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            try {
                Object apply = this.f14390c.apply(th);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.f14389b.onError(nullPointerException);
                    return;
                }
                this.f14389b.onNext(apply);
                this.f14389b.onComplete();
            } catch (Throwable th2) {
                f.a.z.a.b(th2);
                this.f14389b.onError(new CompositeException(th, th2));
            }
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.f14389b.onNext(t);
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14391d, bVar)) {
                this.f14391d = bVar;
                this.f14389b.onSubscribe(this);
            }
        }
    }

    public r(p<T> pVar, h<? super Throwable, ? extends T> hVar) {
        super(pVar);
        this.f14388c = hVar;
    }

    @Override // f.a.m
    public void b(f.a.r<? super T> rVar) {
        this.f14330b.a(new a(rVar, this.f14388c));
    }
}
