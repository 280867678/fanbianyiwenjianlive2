package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes2.dex */
public final class NewThreadScheduler extends Scheduler {

    /* renamed from: b */
    public static final RxThreadFactory f39671b = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: c */
    public final ThreadFactory f39672c;

    public NewThreadScheduler() {
        this(f39671b);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new NewThreadWorker(this.f39672c);
    }

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.f39672c = threadFactory;
    }
}
