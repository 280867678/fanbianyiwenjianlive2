package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.background.systemalarm.WorkTimer;
import androidx.work.impl.p061a.WorkConstraintsCallback;
import androidx.work.impl.p061a.WorkConstraintsTracker;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.d */
/* loaded from: classes.dex */
public class DelayMetCommandHandler implements ExecutionListener, WorkConstraintsCallback, WorkTimer.AbstractC1168a {

    /* renamed from: a */
    private static final String f8282a = Logger.m30898a("DelayMetCommandHandler");

    /* renamed from: b */
    private final Context f8283b;

    /* renamed from: c */
    private final int f8284c;

    /* renamed from: d */
    private final String f8285d;

    /* renamed from: e */
    private final SystemAlarmDispatcher f8286e;

    /* renamed from: f */
    private final WorkConstraintsTracker f8287f;
    @Nullable

    /* renamed from: i */
    private PowerManager.WakeLock f8290i;

    /* renamed from: j */
    private boolean f8291j = false;

    /* renamed from: h */
    private boolean f8289h = false;

    /* renamed from: g */
    private final Object f8288g = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DelayMetCommandHandler(@NonNull Context context, int i, @NonNull String str, @NonNull SystemAlarmDispatcher eVar) {
        this.f8283b = context;
        this.f8284c = i;
        this.f8286e = eVar;
        this.f8285d = str;
        this.f8287f = new WorkConstraintsTracker(this.f8283b, this);
    }

    @Override // androidx.work.impl.p061a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo30534a(@NonNull List<String> list) {
        if (list.contains(this.f8285d)) {
            Logger.m30900a().mo30896b(f8282a, String.format("onAllConstraintsMet for %s", this.f8285d), new Throwable[0]);
            if (this.f8286e.m30713b().m30690a(this.f8285d)) {
                this.f8286e.m30712c().m30703a(this.f8285d, 600000L, this);
            } else {
                m30719c();
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo30688a(@NonNull String str, boolean z) {
        Logger.m30900a().mo30896b(f8282a, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        m30719c();
        if (z) {
            Intent a = CommandHandler.m30735a(this.f8283b, this.f8285d);
            SystemAlarmDispatcher eVar = this.f8286e;
            eVar.m30715a(new SystemAlarmDispatcher.RunnableC1164a(eVar, a, this.f8284c));
        }
        if (this.f8291j) {
            Intent a2 = CommandHandler.m30736a(this.f8283b);
            SystemAlarmDispatcher eVar2 = this.f8286e;
            eVar2.m30715a(new SystemAlarmDispatcher.RunnableC1164a(eVar2, a2, this.f8284c));
        }
    }

    @Override // androidx.work.impl.background.systemalarm.WorkTimer.AbstractC1168a
    /* renamed from: a */
    public void mo30699a(@NonNull String str) {
        Logger.m30900a().mo30896b(f8282a, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        m30720b();
    }

    @Override // androidx.work.impl.p061a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo30533b(@NonNull List<String> list) {
        m30720b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public void m30721a() {
        this.f8290i = WakeLocks.m30535a(this.f8283b, String.format("%s (%s)", this.f8285d, Integer.valueOf(this.f8284c)));
        Logger.m30900a().mo30896b(f8282a, String.format("Acquiring wakelock %s for WorkSpec %s", this.f8290i, this.f8285d), new Throwable[0]);
        this.f8290i.acquire();
        WorkSpec b = this.f8286e.m30711d().m30654h().mo30872d().mo30781b(this.f8285d);
        if (b == null) {
            m30720b();
            return;
        }
        this.f8291j = b.m30796d();
        if (!this.f8291j) {
            Logger.m30900a().mo30896b(f8282a, String.format("No constraints for %s", this.f8285d), new Throwable[0]);
            mo30534a(Collections.singletonList(this.f8285d));
            return;
        }
        this.f8287f.m30821a(Collections.singletonList(b));
    }

    /* renamed from: b */
    private void m30720b() {
        synchronized (this.f8288g) {
            if (!this.f8289h) {
                Logger.m30900a().mo30896b(f8282a, String.format("Stopping work for workspec %s", this.f8285d), new Throwable[0]);
                this.f8286e.m30715a(new SystemAlarmDispatcher.RunnableC1164a(this.f8286e, CommandHandler.m30728c(this.f8283b, this.f8285d), this.f8284c));
                if (this.f8286e.m30713b().m30683e(this.f8285d)) {
                    Logger.m30900a().mo30896b(f8282a, String.format("WorkSpec %s needs to be rescheduled", this.f8285d), new Throwable[0]);
                    this.f8286e.m30715a(new SystemAlarmDispatcher.RunnableC1164a(this.f8286e, CommandHandler.m30735a(this.f8283b, this.f8285d), this.f8284c));
                } else {
                    Logger.m30900a().mo30896b(f8282a, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f8285d), new Throwable[0]);
                }
                this.f8289h = true;
            } else {
                Logger.m30900a().mo30896b(f8282a, String.format("Already stopped work for %s", this.f8285d), new Throwable[0]);
            }
        }
    }

    /* renamed from: c */
    private void m30719c() {
        synchronized (this.f8288g) {
            this.f8287f.m30823a();
            this.f8286e.m30712c().m30704a(this.f8285d);
            if (this.f8290i != null && this.f8290i.isHeld()) {
                Logger.m30900a().mo30896b(f8282a, String.format("Releasing wakelock %s for WorkSpec %s", this.f8290i, this.f8285d), new Throwable[0]);
                this.f8290i.release();
            }
        }
    }
}
