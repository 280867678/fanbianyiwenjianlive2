package tencent.p826zr;

import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5236i;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;
import tencent.p795yr.QueueDisposable;

/* renamed from: tencent.zr.a */
/* loaded from: classes.dex */
public abstract class BasicFuseableObserver<T, R> implements AbstractC5236i<T>, QueueDisposable<R> {

    /* renamed from: a */
    public final AbstractC5236i<? super R> f27615a;

    /* renamed from: b */
    public Disposable f27616b;

    /* renamed from: c */
    public QueueDisposable<T> f27617c;

    /* renamed from: d */
    public boolean f27618d;

    /* renamed from: e */
    public int f27619e;

    public BasicFuseableObserver(AbstractC5236i<? super R> iVar) {
        this.f27615a = iVar;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: a */
    public void mo25a(Throwable th) {
        if (this.f27618d) {
            RxJavaPlugins.m7678m(th);
            return;
        }
        this.f27618d = true;
        this.f27615a.mo25a(th);
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: b */
    public void mo24b() {
        if (!this.f27618d) {
            this.f27618d = true;
            this.f27615a.mo24b();
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: c */
    public final void mo23c(Disposable bVar) {
        if (DisposableHelper.m1732j(this.f27616b, bVar)) {
            this.f27616b = bVar;
            if (bVar instanceof QueueDisposable) {
                this.f27617c = (QueueDisposable) bVar;
            }
            this.f27615a.mo23c(this);
        }
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
        this.f27617c.clear();
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        this.f27616b.mo21f();
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public final boolean mo32h(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return this.f27616b.mo20i();
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return this.f27617c.isEmpty();
    }
}
