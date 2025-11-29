package tencent.p826zr;

import java.util.concurrent.CountDownLatch;
import tencent.p578rr.CompletableObserver;
import tencent.p578rr.SingleObserver;
import tencent.p640tr.Disposable;

/* renamed from: tencent.zr.d */
/* loaded from: classes.dex */
public final class BlockingMultiObserver<T> extends CountDownLatch implements SingleObserver<T>, CompletableObserver {

    /* renamed from: a */
    public T f27624a;

    /* renamed from: b */
    public Throwable f27625b;

    /* renamed from: c */
    public Disposable f27626c;

    /* renamed from: d */
    public volatile boolean f27627d;

    public BlockingMultiObserver() {
        super(1);
    }

    @Override // tencent.p578rr.SingleObserver
    /* renamed from: a */
    public void mo31a(Throwable th) {
        this.f27625b = th;
        countDown();
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        countDown();
    }

    @Override // tencent.p578rr.SingleObserver
    /* renamed from: c */
    public void mo30c(Disposable bVar) {
        this.f27626c = bVar;
        if (this.f27627d) {
            bVar.mo21f();
        }
    }

    @Override // tencent.p578rr.SingleObserver
    /* renamed from: d */
    public void mo29d(T t) {
        this.f27624a = t;
        countDown();
    }
}
