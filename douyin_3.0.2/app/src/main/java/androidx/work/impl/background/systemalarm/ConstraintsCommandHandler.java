package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.p061a.WorkConstraintsCallback;
import androidx.work.impl.p061a.WorkConstraintsTracker;
import androidx.work.impl.p064b.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.c */
/* loaded from: classes.dex */
public class ConstraintsCommandHandler {

    /* renamed from: a */
    private static final String f8277a = Logger.m30898a("ConstraintsCmdHandler");

    /* renamed from: b */
    private final Context f8278b;

    /* renamed from: c */
    private final int f8279c;

    /* renamed from: d */
    private final SystemAlarmDispatcher f8280d;

    /* renamed from: e */
    private final WorkConstraintsTracker f8281e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintsCommandHandler(@NonNull Context context, int i, @NonNull SystemAlarmDispatcher eVar) {
        this.f8278b = context;
        this.f8279c = i;
        this.f8280d = eVar;
        this.f8281e = new WorkConstraintsTracker(this.f8278b, (WorkConstraintsCallback) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public void m30722a() {
        List<WorkSpec> d = this.f8280d.m30711d().m30654h().mo30872d().mo30775d();
        ConstraintProxy.m30743a(this.f8278b, d);
        this.f8281e.m30821a(d);
        ArrayList<WorkSpec> arrayList = new ArrayList(d.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (WorkSpec jVar : d) {
            String str = jVar.f8172b;
            if (currentTimeMillis >= jVar.m30797c() && (!jVar.m30796d() || this.f8281e.m30822a(str))) {
                arrayList.add(jVar);
            }
        }
        for (WorkSpec jVar2 : arrayList) {
            String str2 = jVar2.f8172b;
            Intent b = CommandHandler.m30730b(this.f8278b, str2);
            Logger.m30900a().mo30896b(f8277a, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            SystemAlarmDispatcher eVar = this.f8280d;
            eVar.m30715a(new SystemAlarmDispatcher.RunnableC1164a(eVar, b, this.f8279c));
        }
        this.f8281e.m30823a();
    }
}
