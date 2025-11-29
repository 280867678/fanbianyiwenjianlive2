package tencent.p269hs;

import java.util.concurrent.atomic.AtomicLong;
import tencent.p795yr.QueueSubscription;

/* renamed from: tencent.hs.b */
/* loaded from: classes.dex */
public abstract class BasicQueueSubscription<T> extends AtomicLong implements QueueSubscription<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public final boolean mo32h(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
