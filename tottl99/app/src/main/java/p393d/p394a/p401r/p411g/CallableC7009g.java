package p393d.p394a.p401r.p411g;

import java.util.concurrent.Callable;

/* renamed from: d.a.r.g.g */
/* loaded from: classes2.dex */
public final class CallableC7009g extends AbstractC6996a implements Callable<Void> {
    public CallableC7009g(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b */
    public Void call() {
        this.f26083d = Thread.currentThread();
        try {
            this.f26082c.run();
            return null;
        } finally {
            lazySet(AbstractC6996a.f26080a);
            this.f26083d = null;
        }
    }
}
