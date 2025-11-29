package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.work.Logger;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p066b.SystemIdInfo;
import androidx.work.impl.p066b.SystemIdInfoDao;
import androidx.work.impl.utils.IdGenerator;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.a */
/* loaded from: classes.dex */
public class Alarms {

    /* renamed from: a */
    private static final String f9689a = Logger.m34417a("Alarms");

    /* renamed from: a */
    public static void m34680a(@NonNull Context context, @NonNull WorkManagerImpl jVar, @NonNull String str, long j) {
        WorkDatabase h = jVar.m34562h();
        SystemIdInfoDao g = h.mo34840g();
        SystemIdInfo a = g.mo34764a(str);
        if (a != null) {
            m34679a(context, str, a.f9564b);
            m34678a(context, str, a.f9564b, j);
            return;
        }
        int a2 = new IdGenerator(h).m34477a();
        g.mo34765a(new SystemIdInfo(str, a2));
        m34678a(context, str, a2, j);
    }

    /* renamed from: a */
    public static void m34681a(@NonNull Context context, @NonNull WorkManagerImpl jVar, @NonNull String str) {
        SystemIdInfoDao g = jVar.m34562h().mo34840g();
        SystemIdInfo a = g.mo34764a(str);
        if (a != null) {
            m34679a(context, str, a.f9564b);
            Logger.m34419a().mo34415b(f9689a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            g.mo34763b(str);
        }
    }

    /* renamed from: a */
    private static void m34679a(@NonNull Context context, @NonNull String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.f4167ak);
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.m34668b(context, str), 536870912);
        if (service != null && alarmManager != null) {
            Logger.m34419a().mo34415b(f9689a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
            alarmManager.cancel(service);
        }
    }

    /* renamed from: a */
    private static void m34678a(@NonNull Context context, @NonNull String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.f4167ak);
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.m34668b(context, str), 134217728);
        if (alarmManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            alarmManager.setExact(0, j, service);
        } else {
            alarmManager.set(0, j, service);
        }
    }

    private Alarms() {
    }
}
