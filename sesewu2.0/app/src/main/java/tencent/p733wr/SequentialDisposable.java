package tencent.p733wr;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p640tr.Disposable;

/* renamed from: tencent.wr.e */
/* loaded from: classes.dex */
public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable {
    private static final long serialVersionUID = -754898800686245608L;

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        DisposableHelper.m1736a(this);
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return DisposableHelper.m1735b(get());
    }
}
