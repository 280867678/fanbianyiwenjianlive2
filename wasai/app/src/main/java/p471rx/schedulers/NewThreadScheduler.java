package p471rx.schedulers;

import p471rx.Scheduler;

@Deprecated
/* renamed from: rx.schedulers.NewThreadScheduler */
/* loaded from: classes2.dex */
public final class NewThreadScheduler extends Scheduler {
    @Override // p471rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }

    private NewThreadScheduler() {
        throw new IllegalStateException("No instances!");
    }
}
