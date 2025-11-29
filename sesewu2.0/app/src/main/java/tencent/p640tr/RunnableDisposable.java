package tencent.p640tr;

import tencent.p583s1.outline;

/* renamed from: tencent.tr.d */
/* loaded from: classes.dex */
public final class RunnableDisposable extends ReferenceDisposable<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    public RunnableDisposable(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        StringBuilder T = outline.m3646T("RunnableDisposable(disposed=");
        T.append(mo20i());
        T.append(", ");
        T.append(get());
        T.append(")");
        return T.toString();
    }
}
