package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmScheduler;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.p066b.WorkSpecDao;
import androidx.work.impl.utils.PackageManagerHelper;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.f */
/* loaded from: classes.dex */
public class Schedulers {

    /* renamed from: a */
    public static final String f9775a = "androidx.work.impl.background.gcm.GcmScheduler";

    /* renamed from: b */
    private static final String f9776b = Logger.m34417a("Schedulers");

    /* renamed from: a */
    public static void m34614a(@NonNull Configuration aVar, @NonNull WorkDatabase workDatabase, List<Scheduler> list) {
        if (list != null && list.size() != 0) {
            WorkSpecDao d = workDatabase.mo34846d();
            workDatabase.beginTransaction();
            try {
                List<WorkSpec> a = d.mo34741a(aVar.m34957i());
                List<WorkSpec> d2 = d.mo34721d();
                if (a != null && a.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    for (WorkSpec rVar : a) {
                        d.mo34726b(rVar.f9587b, currentTimeMillis);
                    }
                }
                workDatabase.setTransactionSuccessful();
                if (a != null && a.size() > 0) {
                    WorkSpec[] rVarArr = (WorkSpec[]) a.toArray(new WorkSpec[a.size()]);
                    for (Scheduler eVar : list) {
                        if (eVar.mo34619a()) {
                            eVar.mo34617a(rVarArr);
                        }
                    }
                }
                if (d2 != null && d2.size() > 0) {
                    WorkSpec[] rVarArr2 = (WorkSpec[]) d2.toArray(new WorkSpec[d2.size()]);
                    for (Scheduler eVar2 : list) {
                        if (!eVar2.mo34619a()) {
                            eVar2.mo34617a(rVarArr2);
                        }
                    }
                }
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public static Scheduler m34615a(@NonNull Context context, @NonNull WorkManagerImpl jVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler bVar = new SystemJobScheduler(context, jVar);
            PackageManagerHelper.m34470a(context, SystemJobService.class, true);
            Logger.m34419a().mo34415b(f9776b, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            return bVar;
        }
        Scheduler a = m34616a(context);
        if (a != null) {
            return a;
        }
        SystemAlarmScheduler fVar = new SystemAlarmScheduler(context);
        PackageManagerHelper.m34470a(context, SystemAlarmService.class, true);
        Logger.m34419a().mo34415b(f9776b, "Created SystemAlarmScheduler", new Throwable[0]);
        return fVar;
    }

    @Nullable
    /* renamed from: a */
    private static Scheduler m34616a(@NonNull Context context) {
        try {
            Scheduler eVar = (Scheduler) Class.forName(f9775a).getConstructor(Context.class).newInstance(context);
            Logger.m34419a().mo34415b(f9776b, String.format("Created %s", f9775a), new Throwable[0]);
            return eVar;
        } catch (Throwable th) {
            Logger.m34419a().mo34415b(f9776b, "Unable to create GCM Scheduler", th);
            return null;
        }
    }

    private Schedulers() {
    }
}
