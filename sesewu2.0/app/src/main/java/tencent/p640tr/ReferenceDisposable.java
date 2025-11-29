package tencent.p640tr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: tencent.tr.c */
/* loaded from: classes.dex */
public abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceDisposable(T t) {
        super(t);
        Objects.requireNonNull(t, "value is null");
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public final void mo21f() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            ((Runnable) andSet).run();
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public final boolean mo20i() {
        return get() == null;
    }
}
