package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.Scheduler;
import androidx.work.impl.p066b.WorkSpec;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.f */
/* loaded from: classes.dex */
public class SystemAlarmScheduler implements Scheduler {

    /* renamed from: b */
    private static final String f9740b = Logger.m34417a("SystemAlarmScheduler");

    /* renamed from: c */
    private final Context f9741c;

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public boolean mo34619a() {
        return true;
    }

    public SystemAlarmScheduler(@NonNull Context context) {
        this.f9741c = context.getApplicationContext();
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo34617a(@NonNull WorkSpec... rVarArr) {
        for (WorkSpec rVar : rVarArr) {
            m34645a(rVar);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo34618a(@NonNull String str) {
        this.f9741c.startService(CommandHandler.m34666c(this.f9741c, str));
    }

    /* renamed from: a */
    private void m34645a(@NonNull WorkSpec rVar) {
        Logger.m34419a().mo34415b(f9740b, String.format("Scheduling work with workSpecId %s", rVar.f9587b), new Throwable[0]);
        this.f9741c.startService(CommandHandler.m34675a(this.f9741c, rVar.f9587b));
    }
}
