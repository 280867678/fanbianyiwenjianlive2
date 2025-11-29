package p471rx.schedulers;

import p471rx.Scheduler;

@Deprecated
/* renamed from: rx.schedulers.TrampolineScheduler */
/* loaded from: classes2.dex */
public final class TrampolineScheduler extends Scheduler {
    @Override // p471rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }

    private TrampolineScheduler() {
        throw new IllegalStateException("No instances!");
    }
}
