package p392d.p393a.p400r.p410g;

import java.util.concurrent.Callable;

/* renamed from: d.a.r.g.g */
/* loaded from: classes2.dex */
public final class CallableC7036g extends AbstractC7023a implements Callable<Void> {
    public CallableC7036g(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b */
    public Void call() {
        this.f28932d = Thread.currentThread();
        try {
            this.f28931c.run();
            return null;
        } finally {
            lazySet(AbstractC7023a.f28929a);
            this.f28932d = null;
        }
    }
}
