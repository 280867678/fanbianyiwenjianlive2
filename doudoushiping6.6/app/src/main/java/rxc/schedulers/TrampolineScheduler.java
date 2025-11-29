package rxc.schedulers;

import rxc.Scheduler;
import rxc.internal.operators.CryptoBox;

@Deprecated
/* loaded from: classes6.dex */
public final class TrampolineScheduler extends Scheduler {
    @Override // rxc.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }

    private TrampolineScheduler() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }
}
