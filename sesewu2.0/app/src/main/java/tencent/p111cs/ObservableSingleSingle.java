package tencent.p111cs;

import java.util.NoSuchElementException;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.ObservableSource;
import tencent.p578rr.Single;
import tencent.p578rr.SingleObserver;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.cs.n */
/* loaded from: classes.dex */
public final class ObservableSingleSingle<T> extends Single<T> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f7098a;

    /* compiled from: ObservableSingleSingle.java */
    /* renamed from: tencent.cs.n$a */
    /* loaded from: classes.dex */
    public static final class C1449a<T> implements AbstractC5236i<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f7099a;

        /* renamed from: b */
        public final T f7100b;

        /* renamed from: c */
        public Disposable f7101c;

        /* renamed from: d */
        public T f7102d;

        /* renamed from: e */
        public boolean f7103e;

        public C1449a(SingleObserver<? super T> mVar, T t) {
            this.f7099a = mVar;
            this.f7100b = t;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            if (this.f7103e) {
                RxJavaPlugins.m7678m(th);
                return;
            }
            this.f7103e = true;
            this.f7099a.mo31a(th);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            if (!this.f7103e) {
                this.f7103e = true;
                T t = this.f7102d;
                this.f7102d = null;
                if (t == null) {
                    t = this.f7100b;
                }
                if (t != null) {
                    this.f7099a.mo29d(t);
                } else {
                    this.f7099a.mo31a(new NoSuchElementException());
                }
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            if (DisposableHelper.m1732j(this.f7101c, bVar)) {
                this.f7101c = bVar;
                this.f7099a.mo30c(this);
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            if (!this.f7103e) {
                if (this.f7102d != null) {
                    this.f7103e = true;
                    this.f7101c.mo21f();
                    this.f7099a.mo31a(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f7102d = t;
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            this.f7101c.mo21f();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f7101c.mo20i();
        }
    }

    public ObservableSingleSingle(ObservableSource<? extends T> hVar, T t) {
        this.f7098a = hVar;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super T> mVar) {
        this.f7098a.mo3717f(new C1449a(mVar, null));
    }
}
