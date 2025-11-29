package p397d.p398a.p405r.p415g;

import java.util.concurrent.Callable;

/* renamed from: d.a.r.g.g */
/* loaded from: classes2.dex */
public final class CallableC7378g extends AbstractC7365a implements Callable<Void> {
    public CallableC7378g(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b */
    public Void call() {
        this.f29690d = Thread.currentThread();
        try {
            this.f29689c.run();
            return null;
        } finally {
            lazySet(AbstractC7365a.f29687a);
            this.f29690d = null;
        }
    }
}
