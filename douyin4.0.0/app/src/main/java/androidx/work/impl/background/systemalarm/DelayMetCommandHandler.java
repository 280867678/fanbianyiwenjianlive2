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
import androidx.work.impl.p063a.WorkConstraintsCallback;
import androidx.work.impl.p063a.WorkConstraintsTracker;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.d */
/* loaded from: classes.dex */
public class DelayMetCommandHandler implements WorkConstraintsCallback, ExecutionListener, WorkTimer.AbstractC1406a {

    /* renamed from: a */
    private static final String f9708a = Logger.m34417a("DelayMetCommandHandler");

    /* renamed from: b */
    private static final int f9709b = 0;

    /* renamed from: c */
    private static final int f9710c = 1;

    /* renamed from: d */
    private static final int f9711d = 2;

    /* renamed from: e */
    private final Context f9712e;

    /* renamed from: f */
    private final int f9713f;

    /* renamed from: g */
    private final String f9714g;

    /* renamed from: h */
    private final SystemAlarmDispatcher f9715h;

    /* renamed from: i */
    private final WorkConstraintsTracker f9716i;
    @Nullable

    /* renamed from: l */
    private PowerManager.WakeLock f9719l;

    /* renamed from: m */
    private boolean f9720m = false;

    /* renamed from: k */
    private int f9718k = 0;

    /* renamed from: j */
    private final Object f9717j = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DelayMetCommandHandler(@NonNull Context context, int i, @NonNull String str, @NonNull SystemAlarmDispatcher eVar) {
        this.f9712e = context;
        this.f9713f = i;
        this.f9715h = eVar;
        this.f9714g = str;
        this.f9716i = new WorkConstraintsTracker(this.f9712e, eVar.m34650e(), this);
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo34432a(@NonNull List<String> list) {
        if (list.contains(this.f9714g)) {
            synchronized (this.f9717j) {
                if (this.f9718k == 0) {
                    this.f9718k = 1;
                    Logger.m34419a().mo34415b(f9708a, String.format("onAllConstraintsMet for %s", this.f9714g), new Throwable[0]);
                    if (this.f9715h.m34653b().m34630a(this.f9714g)) {
                        this.f9715h.m34652c().m34437a(this.f9714g, 600000L, this);
                    } else {
                        m34659c();
                    }
                } else {
                    Logger.m34419a().mo34415b(f9708a, String.format("Already started work for %s", this.f9714g), new Throwable[0]);
                }
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        Logger.m34419a().mo34415b(f9708a, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        m34659c();
        if (z) {
            Intent a = CommandHandler.m34675a(this.f9712e, this.f9714g);
            SystemAlarmDispatcher eVar = this.f9715h;
            eVar.m34655a(new SystemAlarmDispatcher.RunnableC1349a(eVar, a, this.f9713f));
        }
        if (this.f9720m) {
            Intent a2 = CommandHandler.m34676a(this.f9712e);
            SystemAlarmDispatcher eVar2 = this.f9715h;
            eVar2.m34655a(new SystemAlarmDispatcher.RunnableC1349a(eVar2, a2, this.f9713f));
        }
    }

    @Override // androidx.work.impl.utils.WorkTimer.AbstractC1406a
    /* renamed from: a */
    public void mo34433a(@NonNull String str) {
        Logger.m34419a().mo34415b(f9708a, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        m34660b();
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo34431b(@NonNull List<String> list) {
        m34660b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public void m34661a() {
        this.f9719l = WakeLocks.m34441a(this.f9712e, String.format("%s (%s)", this.f9714g, Integer.valueOf(this.f9713f)));
        Logger.m34419a().mo34415b(f9708a, String.format("Acquiring wakelock %s for WorkSpec %s", this.f9719l, this.f9714g), new Throwable[0]);
        this.f9719l.acquire();
        WorkSpec b = this.f9715h.m34651d().m34562h().mo34846d().mo34727b(this.f9714g);
        if (b == null) {
            m34660b();
            return;
        }
        this.f9720m = b.m34745d();
        if (!this.f9720m) {
            Logger.m34419a().mo34415b(f9708a, String.format("No constraints for %s", this.f9714g), new Throwable[0]);
            mo34432a(Collections.singletonList(this.f9714g));
            return;
        }
        this.f9716i.m34789a((Iterable<WorkSpec>) Collections.singletonList(b));
    }

    /* renamed from: b */
    private void m34660b() {
        synchronized (this.f9717j) {
            if (this.f9718k < 2) {
                this.f9718k = 2;
                Logger.m34419a().mo34415b(f9708a, String.format("Stopping work for WorkSpec %s", this.f9714g), new Throwable[0]);
                this.f9715h.m34655a(new SystemAlarmDispatcher.RunnableC1349a(this.f9715h, CommandHandler.m34666c(this.f9712e, this.f9714g), this.f9713f));
                if (this.f9715h.m34653b().m34621g(this.f9714g)) {
                    Logger.m34419a().mo34415b(f9708a, String.format("WorkSpec %s needs to be rescheduled", this.f9714g), new Throwable[0]);
                    this.f9715h.m34655a(new SystemAlarmDispatcher.RunnableC1349a(this.f9715h, CommandHandler.m34675a(this.f9712e, this.f9714g), this.f9713f));
                } else {
                    Logger.m34419a().mo34415b(f9708a, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f9714g), new Throwable[0]);
                }
            } else {
                Logger.m34419a().mo34415b(f9708a, String.format("Already stopped work for %s", this.f9714g), new Throwable[0]);
            }
        }
    }

    /* renamed from: c */
    private void m34659c() {
        synchronized (this.f9717j) {
            this.f9716i.m34790a();
            this.f9715h.m34652c().m34438a(this.f9714g);
            if (this.f9719l != null && this.f9719l.isHeld()) {
                Logger.m34419a().mo34415b(f9708a, String.format("Releasing wakelock %s for WorkSpec %s", this.f9719l, this.f9714g), new Throwable[0]);
                this.f9719l.release();
            }
        }
    }
}
