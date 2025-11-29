package io1.reactivex.p484b0.p495g;

import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import io1.reactivex.AbstractC6211s;

/* renamed from: f.a.b0.g.d */
/* loaded from: classes2.dex */
public final class NewThreadScheduler extends AbstractC6211s {

    /* renamed from: d */
    public static final RxThreadFactory f20723d = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: c */
    public final ThreadFactory f20724c;

    public NewThreadScheduler() {
        this(f20723d);
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public AbstractC6211s.AbstractC6214c mo452a() {
        return new NewThreadWorker(this.f20724c);
    }

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.f20724c = threadFactory;
    }
}
