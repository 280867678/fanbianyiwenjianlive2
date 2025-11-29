package androidx.work.impl;

import android.annotation.SuppressLint;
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
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.p064b.WorkSpecDao;
import androidx.work.impl.utils.PackageManagerHelper;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.e */
/* loaded from: classes.dex */
public class Schedulers {

    /* renamed from: a */
    public static final String f8350a = "androidx.work.impl.background.gcm.GcmScheduler";

    /* renamed from: b */
    private static final String f8351b = Logger.m30898a("Schedulers");

    /* renamed from: a */
    public static void m30678a(@NonNull Configuration aVar, @NonNull WorkDatabase workDatabase, List<Scheduler> list) {
        if (list != null && list.size() != 0) {
            WorkSpecDao d = workDatabase.mo30872d();
            workDatabase.beginTransaction();
            try {
                List<WorkSpec> a = d.mo30792a(aVar.m30980f());
                if (a != null && a.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    for (WorkSpec jVar : a) {
                        d.mo30780b(jVar.f8172b, currentTimeMillis);
                    }
                }
                workDatabase.setTransactionSuccessful();
                if (a != null && a.size() > 0) {
                    WorkSpec[] jVarArr = (WorkSpec[]) a.toArray(new WorkSpec[0]);
                    for (Scheduler dVar : list) {
                        dVar.mo30681a(jVarArr);
                    }
                }
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static Scheduler m30679a(@NonNull Context context, @NonNull WorkManagerImpl hVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler bVar = new SystemJobScheduler(context, hVar);
            PackageManagerHelper.m30557a(context, SystemJobService.class, true);
            Logger.m30900a().mo30896b(f8351b, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            return bVar;
        }
        Scheduler a = m30680a(context);
        if (a != null) {
            return a;
        }
        SystemAlarmScheduler fVar = new SystemAlarmScheduler(context);
        PackageManagerHelper.m30557a(context, SystemAlarmService.class, true);
        Logger.m30900a().mo30896b(f8351b, "Created SystemAlarmScheduler", new Throwable[0]);
        return fVar;
    }

    @Nullable
    /* renamed from: a */
    private static Scheduler m30680a(@NonNull Context context) {
        try {
            Scheduler dVar = (Scheduler) Class.forName(f8350a).getConstructor(Context.class).newInstance(context);
            Logger.m30900a().mo30896b(f8351b, String.format("Created %s", f8350a), new Throwable[0]);
            return dVar;
        } catch (Throwable th) {
            Logger.m30900a().mo30896b(f8351b, "Unable to create GCM Scheduler", th);
            return null;
        }
    }

    private Schedulers() {
    }
}
