package tencent.p143ds;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p143ds.SingleMap;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.Single;
import tencent.p578rr.SingleObserver;
import tencent.p578rr.SingleSource;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5961d;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.ds.h */
/* loaded from: classes.dex */
public final class SingleZipArray<T, R> extends Single<R> {

    /* renamed from: a */
    public final SingleSource<? extends T>[] f8095a;

    /* renamed from: b */
    public final AbstractC5961d<? super Object[], ? extends R> f8096b;

    /* compiled from: SingleZipArray.java */
    /* renamed from: tencent.ds.h$a */
    /* loaded from: classes.dex */
    public final class C1673a implements AbstractC5961d<T, R> {
        public C1673a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // tencent.p702vr.AbstractC5961d
        public R apply(T t) {
            R apply = SingleZipArray.this.f8096b.apply(new Object[]{t});
            Objects.requireNonNull(apply, "The zipper returned a null value");
            return apply;
        }
    }

    /* compiled from: SingleZipArray.java */
    /* renamed from: tencent.ds.h$b */
    /* loaded from: classes.dex */
    public static final class C1674b<T, R> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = -5556924161382950569L;
        public final SingleObserver<? super R> downstream;
        public final C1675c<T>[] observers;
        public final Object[] values;
        public final AbstractC5961d<? super Object[], ? extends R> zipper;

        public C1674b(SingleObserver<? super R> mVar, int i, AbstractC5961d<? super Object[], ? extends R> dVar) {
            super(i);
            this.downstream = mVar;
            this.zipper = dVar;
            C1675c<T>[] cVarArr = new C1675c[i];
            for (int i2 = 0; i2 < i; i2++) {
                cVarArr[i2] = new C1675c<>(this, i2);
            }
            this.observers = cVarArr;
            this.values = new Object[i];
        }

        /* renamed from: a */
        public void m9021a(Throwable th, int i) {
            if (getAndSet(0) > 0) {
                C1675c<T>[] cVarArr = this.observers;
                int length = cVarArr.length;
                for (int i2 = 0; i2 < i; i2++) {
                    C1675c<T> cVar = cVarArr[i2];
                    Objects.requireNonNull(cVar);
                    DisposableHelper.m1736a(cVar);
                }
                while (true) {
                    i++;
                    if (i < length) {
                        C1675c<T> cVar2 = cVarArr[i];
                        Objects.requireNonNull(cVar2);
                        DisposableHelper.m1736a(cVar2);
                    } else {
                        this.downstream.mo31a(th);
                        return;
                    }
                }
            } else {
                RxJavaPlugins.m7678m(th);
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            C1675c<T>[] cVarArr;
            if (getAndSet(0) > 0) {
                for (C1675c<T> cVar : this.observers) {
                    Objects.requireNonNull(cVar);
                    DisposableHelper.m1736a(cVar);
                }
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return get() <= 0;
        }
    }

    /* compiled from: SingleZipArray.java */
    /* renamed from: tencent.ds.h$c */
    /* loaded from: classes.dex */
    public static final class C1675c<T> extends AtomicReference<Disposable> implements SingleObserver<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        public final int index;
        public final C1674b<T, ?> parent;

        public C1675c(C1674b<T, ?> bVar, int i) {
            this.parent = bVar;
            this.index = i;
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: a */
        public void mo31a(Throwable th) {
            this.parent.m9021a(th, this.index);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: c */
        public void mo30c(Disposable bVar) {
            DisposableHelper.m1733h(this, bVar);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: d */
        public void mo29d(T t) {
            C1674b<T, ?> bVar = this.parent;
            bVar.values[this.index] = t;
            if (bVar.decrementAndGet() == 0) {
                try {
                    Object apply = bVar.zipper.apply(bVar.values);
                    Objects.requireNonNull(apply, "The zipper returned a null value");
                    bVar.downstream.mo29d(apply);
                } catch (Throwable th) {
                    C4209e.m5271h(th);
                    bVar.downstream.mo31a(th);
                }
            }
        }
    }

    public SingleZipArray(SingleSource<? extends T>[] oVarArr, AbstractC5961d<? super Object[], ? extends R> dVar) {
        this.f8095a = oVarArr;
        this.f8096b = dVar;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super R> mVar) {
        SingleSource<? extends T>[] oVarArr = this.f8095a;
        int length = oVarArr.length;
        if (length == 1) {
            oVarArr[0].mo3705a(new SingleMap.C1669a(mVar, new C1673a()));
            return;
        }
        C1674b bVar = new C1674b(mVar, length, this.f8096b);
        mVar.mo30c(bVar);
        for (int i = 0; i < length && !bVar.mo20i(); i++) {
            SingleSource<? extends T> oVar = oVarArr[i];
            if (oVar == null) {
                bVar.m9021a(new NullPointerException("One of the sources is null"), i);
                return;
            } else {
                oVar.mo3705a(bVar.observers[i]);
            }
        }
    }
}
