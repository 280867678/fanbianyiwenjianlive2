package p471rx.schedulers;

import p471rx.Scheduler;

@Deprecated
/* renamed from: rx.schedulers.ImmediateScheduler */
/* loaded from: classes2.dex */
public final class ImmediateScheduler extends Scheduler {
    @Override // p471rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }

    private ImmediateScheduler() {
        throw new IllegalStateException("No instances!");
    }
}
