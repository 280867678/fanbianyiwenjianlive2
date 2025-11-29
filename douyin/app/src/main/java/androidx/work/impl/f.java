package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.background.systemjob.b;
import androidx.work.impl.n.r;
import androidx.work.impl.n.s;
import androidx.work.impl.utils.e;
import androidx.work.j;
import java.util.List;

/* compiled from: Schedulers.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2221a = "androidx.work.impl.background.gcm.GcmScheduler";

    /* renamed from: b  reason: collision with root package name */
    private static final String f2222b = j.a("Schedulers");

    private f() {
    }

    public static void a(@NonNull a aVar, @NonNull WorkDatabase workDatabase, List<e> list) {
        if (list != null && list.size() != 0) {
            s g = workDatabase.g();
            workDatabase.beginTransaction();
            try {
                List<r> a2 = g.a(aVar.d());
                List<r> a3 = g.a();
                if (a2 != null && a2.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    for (r rVar : a2) {
                        g.a(rVar.f2308a, currentTimeMillis);
                    }
                }
                workDatabase.setTransactionSuccessful();
                if (a2 != null && a2.size() > 0) {
                    r[] rVarArr = (r[]) a2.toArray(new r[a2.size()]);
                    for (e eVar : list) {
                        if (eVar.a()) {
                            eVar.a(rVarArr);
                        }
                    }
                }
                if (a3 != null && a3.size() > 0) {
                    r[] rVarArr2 = (r[]) a3.toArray(new r[a3.size()]);
                    for (e eVar2 : list) {
                        if (!eVar2.a()) {
                            eVar2.a(rVarArr2);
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
    public static e a(@NonNull Context context, @NonNull j jVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            b bVar = new b(context, jVar);
            e.a(context, SystemJobService.class, true);
            j.a().a(f2222b, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            return bVar;
        }
        e a2 = a(context);
        if (a2 != null) {
            return a2;
        }
        androidx.work.impl.background.systemalarm.f fVar = new androidx.work.impl.background.systemalarm.f(context);
        e.a(context, SystemAlarmService.class, true);
        j.a().a(f2222b, "Created SystemAlarmScheduler", new Throwable[0]);
        return fVar;
    }

    @Nullable
    private static e a(@NonNull Context context) {
        try {
            e eVar = (e) Class.forName(f2221a).getConstructor(Context.class).newInstance(context);
            j.a().a(f2222b, String.format("Created %s", f2221a), new Throwable[0]);
            return eVar;
        } catch (Throwable th) {
            j.a().a(f2222b, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
