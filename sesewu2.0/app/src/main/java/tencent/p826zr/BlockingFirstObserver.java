package tencent.p826zr;

import java.util.concurrent.CountDownLatch;
import tencent.p578rr.AbstractC5236i;
import tencent.p640tr.Disposable;

/* JADX WARN: Incorrect class signature, class is equals to this class: <T:Ljava/lang/Object;>Ltencent/zr/c<TT;>; */
/* renamed from: tencent.zr.c */
/* loaded from: classes.dex */
public final class BlockingFirstObserver<T> extends CountDownLatch implements AbstractC5236i, Disposable {

    /* renamed from: a */
    public T f27620a;

    /* renamed from: b */
    public Throwable f27621b;

    /* renamed from: c */
    public Disposable f27622c;

    /* renamed from: d */
    public volatile boolean f27623d;

    public BlockingFirstObserver() {
        super(1);
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: a */
    public void mo25a(Throwable th) {
        if (this.f27620a == null) {
            this.f27621b = th;
        }
        countDown();
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: b */
    public final void mo24b() {
        countDown();
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: c */
    public final void mo23c(Disposable bVar) {
        this.f27622c = bVar;
        if (this.f27623d) {
            bVar.mo21f();
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: d */
    public void mo22d(T t) {
        if (this.f27620a == null) {
            this.f27620a = t;
            this.f27622c.mo21f();
            countDown();
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public final void mo21f() {
        this.f27623d = true;
        Disposable bVar = this.f27622c;
        if (bVar != null) {
            bVar.mo21f();
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public final boolean mo20i() {
        return this.f27623d;
    }
}
