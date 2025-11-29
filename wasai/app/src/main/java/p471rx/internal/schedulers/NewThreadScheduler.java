package p471rx.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import p471rx.Scheduler;

/* renamed from: rx.internal.schedulers.NewThreadScheduler */
/* loaded from: classes2.dex */
public final class NewThreadScheduler extends Scheduler {
    private final ThreadFactory threadFactory;

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.threadFactory = threadFactory;
    }

    @Override // p471rx.Scheduler
    public Scheduler.Worker createWorker() {
        return new NewThreadWorker(this.threadFactory);
    }
}
