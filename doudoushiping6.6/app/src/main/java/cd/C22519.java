package cd;

import android.os.Handler;
import android.os.Looper;
import rxc.Scheduler;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̙̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22519 extends Scheduler {
    private final Handler handler;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22519(Looper looper) {
        this.handler = new Handler(looper);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22519(Handler handler) {
        this.handler = handler;
    }

    @Override // rxc.Scheduler
    public Scheduler.Worker createWorker() {
        return new C22518(this.handler);
    }
}
