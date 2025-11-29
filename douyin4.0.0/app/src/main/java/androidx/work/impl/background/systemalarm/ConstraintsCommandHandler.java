package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.p063a.WorkConstraintsTracker;
import androidx.work.impl.p066b.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.c */
/* loaded from: classes.dex */
public class ConstraintsCommandHandler {

    /* renamed from: a */
    private static final String f9703a = Logger.m34417a("ConstraintsCmdHandler");

    /* renamed from: b */
    private final Context f9704b;

    /* renamed from: c */
    private final int f9705c;

    /* renamed from: d */
    private final SystemAlarmDispatcher f9706d;

    /* renamed from: e */
    private final WorkConstraintsTracker f9707e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintsCommandHandler(@NonNull Context context, int i, @NonNull SystemAlarmDispatcher eVar) {
        this.f9704b = context;
        this.f9705c = i;
        this.f9706d = eVar;
        this.f9707e = new WorkConstraintsTracker(this.f9704b, this.f9706d.m34650e(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public void m34662a() {
        List<WorkSpec> e = this.f9706d.m34651d().m34562h().mo34846d().mo34719e();
        ConstraintProxy.m34684a(this.f9704b, e);
        this.f9707e.m34789a(e);
        ArrayList<WorkSpec> arrayList = new ArrayList(e.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (WorkSpec rVar : e) {
            String str = rVar.f9587b;
            if (currentTimeMillis >= rVar.m34746c() && (!rVar.m34745d() || this.f9707e.m34788a(str))) {
                arrayList.add(rVar);
            }
        }
        for (WorkSpec rVar2 : arrayList) {
            String str2 = rVar2.f9587b;
            Intent b = CommandHandler.m34668b(this.f9704b, str2);
            Logger.m34419a().mo34415b(f9703a, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            SystemAlarmDispatcher eVar = this.f9706d;
            eVar.m34655a(new SystemAlarmDispatcher.RunnableC1349a(eVar, b, this.f9705c));
        }
        this.f9707e.m34790a();
    }
}
