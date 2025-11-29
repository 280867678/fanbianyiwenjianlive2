package p392d.p393a.p400r.p410g;

import java.util.concurrent.ThreadFactory;
import p392d.p393a.AbstractC6915k;

/* renamed from: d.a.r.g.d */
/* loaded from: classes2.dex */
public final class C7032d extends AbstractC6915k {

    /* renamed from: b */
    private static final ThreadFactoryC7034f f28966b = new ThreadFactoryC7034f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: c */
    final ThreadFactory f28967c;

    public C7032d() {
        this(f28966b);
    }

    public C7032d(ThreadFactory threadFactory) {
        this.f28967c = threadFactory;
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: a */
    public AbstractC6915k.AbstractC6917b mo2317a() {
        return new C7033e(this.f28967c);
    }
}
