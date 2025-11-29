package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface SchedulerMultiWorkerSupport {

    /* loaded from: classes2.dex */
    public interface WorkerCallback {
        /* renamed from: a */
        void mo4762a(int i, @NonNull Scheduler.Worker worker);
    }

    /* renamed from: a */
    void mo4763a(int i, @NonNull WorkerCallback workerCallback);
}
