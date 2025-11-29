package cd;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import rxc.Scheduler;
import rxc.Subscription;
import rxc.functions.Action0;
import rxc.subscriptions.Subscriptions;

/* renamed from: cd.̖̗̙̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22518 extends Scheduler.Worker {
    private final Handler handler;
    private volatile boolean unsubscribed;

    /* renamed from: ̙̙̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    private final C22515 f68346 = C22509.m72908().m72909();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22518(Handler handler) {
        this.handler = handler;
    }

    @Override // rxc.Subscription
    public void unsubscribe() {
        this.unsubscribed = true;
        this.handler.removeCallbacksAndMessages(this);
    }

    @Override // rxc.Subscription
    public boolean isUnsubscribed() {
        return this.unsubscribed;
    }

    @Override // rxc.Scheduler.Worker
    public Subscription schedule(Action0 action0, long j, TimeUnit timeUnit) {
        if (this.unsubscribed) {
            return Subscriptions.unsubscribed();
        }
        RunnableC22517 r0 = new RunnableC22517(this.f68346.onSchedule(action0), this.handler);
        Message obtain = Message.obtain(this.handler, r0);
        obtain.obj = this;
        this.handler.sendMessageDelayed(obtain, timeUnit.toMillis(j));
        if (!this.unsubscribed) {
            return r0;
        }
        this.handler.removeCallbacks(r0);
        return Subscriptions.unsubscribed();
    }

    @Override // rxc.Scheduler.Worker
    public Subscription schedule(Action0 action0) {
        return schedule(action0, 0L, TimeUnit.MILLISECONDS);
    }
}
