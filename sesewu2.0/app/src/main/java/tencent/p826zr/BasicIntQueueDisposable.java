package tencent.p826zr;

import java.util.concurrent.atomic.AtomicInteger;
import tencent.p795yr.QueueDisposable;

/* renamed from: tencent.zr.b */
/* loaded from: classes.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements QueueDisposable<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public final boolean mo32h(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
