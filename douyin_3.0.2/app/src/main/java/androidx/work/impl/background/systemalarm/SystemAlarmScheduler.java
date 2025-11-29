package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.Scheduler;
import androidx.work.impl.p064b.WorkSpec;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.f */
/* loaded from: classes.dex */
public class SystemAlarmScheduler implements Scheduler {

    /* renamed from: b */
    private static final String f8310b = Logger.m30898a("SystemAlarmScheduler");

    /* renamed from: c */
    private final Context f8311c;

    public SystemAlarmScheduler(@NonNull Context context) {
        this.f8311c = context.getApplicationContext();
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo30681a(WorkSpec... jVarArr) {
        for (WorkSpec jVar : jVarArr) {
            m30706a(jVar);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo30682a(@NonNull String str) {
        this.f8311c.startService(CommandHandler.m30728c(this.f8311c, str));
    }

    /* renamed from: a */
    private void m30706a(@NonNull WorkSpec jVar) {
        Logger.m30900a().mo30896b(f8310b, String.format("Scheduling work with workSpecId %s", jVar.f8172b), new Throwable[0]);
        this.f8311c.startService(CommandHandler.m30735a(this.f8311c, jVar.f8172b));
    }
}
