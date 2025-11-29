package p471rx.android.schedulers;

import android.os.Handler;
import p471rx.Scheduler;

@Deprecated
/* renamed from: rx.android.schedulers.HandlerScheduler */
/* loaded from: classes2.dex */
public final class HandlerScheduler extends LooperScheduler {
    @Override // p471rx.android.schedulers.LooperScheduler, p471rx.Scheduler
    public /* bridge */ /* synthetic */ Scheduler.Worker createWorker() {
        return super.createWorker();
    }

    @Deprecated
    public static HandlerScheduler from(Handler handler) {
        if (handler != null) {
            return new HandlerScheduler(handler);
        }
        throw new NullPointerException("handler == null");
    }

    private HandlerScheduler(Handler handler) {
        super(handler);
    }
}
