package tencent.p393ls;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5236i;
import tencent.p640tr.Disposable;

/* renamed from: tencent.ls.a */
/* loaded from: classes.dex */
public final class PublishSubject<T> extends Subject<T> {

    /* renamed from: c */
    public static final C3197a[] f13558c = new C3197a[0];

    /* renamed from: d */
    public static final C3197a[] f13559d = new C3197a[0];

    /* renamed from: a */
    public final AtomicReference<C3197a<T>[]> f13560a = new AtomicReference<>(f13559d);

    /* renamed from: b */
    public Throwable f13561b;

    /* compiled from: PublishSubject.java */
    /* renamed from: tencent.ls.a$a */
    /* loaded from: classes.dex */
    public static final class C3197a<T> extends AtomicBoolean implements Disposable {
        private static final long serialVersionUID = 3562861878281475070L;
        public final AbstractC5236i<? super T> downstream;
        public final PublishSubject<T> parent;

        public C3197a(AbstractC5236i<? super T> iVar, PublishSubject<T> aVar) {
            this.downstream = iVar;
            this.parent = aVar;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (compareAndSet(false, true)) {
                this.parent.m7116n(this);
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return get();
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: a */
    public void mo25a(Throwable th) {
        C3197a<T>[] andSet;
        Objects.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        C3197a<T>[] aVarArr = this.f13560a.get();
        C3197a<T>[] aVarArr2 = f13558c;
        if (aVarArr == aVarArr2) {
            RxJavaPlugins.m7678m(th);
            return;
        }
        this.f13561b = th;
        for (C3197a<T> aVar : this.f13560a.getAndSet(aVarArr2)) {
            if (aVar.get()) {
                RxJavaPlugins.m7678m(th);
            } else {
                aVar.downstream.mo25a(th);
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: b */
    public void mo24b() {
        C3197a<T>[] andSet;
        C3197a<T>[] aVarArr = this.f13560a.get();
        C3197a<T>[] aVarArr2 = f13558c;
        if (aVarArr != aVarArr2) {
            for (C3197a<T> aVar : this.f13560a.getAndSet(aVarArr2)) {
                if (!aVar.get()) {
                    aVar.downstream.mo24b();
                }
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: c */
    public void mo23c(Disposable bVar) {
        if (this.f13560a.get() == f13558c) {
            bVar.mo21f();
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: d */
    public void mo22d(T t) {
        C3197a<T>[] aVarArr;
        Objects.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (C3197a<T> aVar : this.f13560a.get()) {
            if (!aVar.get()) {
                aVar.downstream.mo22d(t);
            }
        }
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        boolean z;
        C3197a<T> aVar = new C3197a<>(iVar, this);
        iVar.mo23c(aVar);
        while (true) {
            C3197a<T>[] aVarArr = this.f13560a.get();
            z = false;
            if (aVarArr != f13558c) {
                int length = aVarArr.length;
                C3197a<T>[] aVarArr2 = new C3197a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
                if (this.f13560a.compareAndSet(aVarArr, aVarArr2)) {
                    z = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (!z) {
            Throwable th = this.f13561b;
            if (th != null) {
                iVar.mo25a(th);
            } else {
                iVar.mo24b();
            }
        } else if (aVar.get()) {
            m7116n(aVar);
        }
    }

    /* renamed from: n */
    public void m7116n(C3197a<T> aVar) {
        C3197a<T>[] aVarArr;
        C3197a<T>[] aVarArr2;
        do {
            aVarArr = this.f13560a.get();
            if (aVarArr != f13558c && aVarArr != f13559d) {
                int length = aVarArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (aVarArr[i] == aVar) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        aVarArr2 = f13559d;
                    } else {
                        C3197a<T>[] aVarArr3 = new C3197a[length - 1];
                        System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                        System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                        aVarArr2 = aVarArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f13560a.compareAndSet(aVarArr, aVarArr2));
    }
}
