package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p064b.SystemIdInfo;
import androidx.work.impl.p064b.SystemIdInfoDao;
import androidx.work.impl.utils.IdGenerator;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.a */
/* loaded from: classes.dex */
public class Alarms {

    /* renamed from: a */
    private static final String f8263a = Logger.m30898a("Alarms");

    /* renamed from: a */
    public static void m30740a(@NonNull Context context, @NonNull WorkManagerImpl hVar, @NonNull String str, long j) {
        SystemIdInfoDao g = hVar.m30654h().mo30866g();
        SystemIdInfo a = g.mo30808a(str);
        if (a != null) {
            m30739a(context, str, a.f8158b);
            m30738a(context, str, a.f8158b, j);
            return;
        }
        int a2 = new IdGenerator(context).m30565a();
        g.mo30809a(new SystemIdInfo(str, a2));
        m30738a(context, str, a2, j);
    }

    /* renamed from: a */
    public static void m30741a(@NonNull Context context, @NonNull WorkManagerImpl hVar, @NonNull String str) {
        SystemIdInfoDao g = hVar.m30654h().mo30866g();
        SystemIdInfo a = g.mo30808a(str);
        if (a != null) {
            m30739a(context, str, a.f8158b);
            Logger.m30900a().mo30896b(f8263a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            g.mo30807b(str);
        }
    }

    /* renamed from: a */
    private static void m30739a(@NonNull Context context, @NonNull String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.f2836ai);
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.m30730b(context, str), 536870912);
        if (service != null && alarmManager != null) {
            Logger.m30900a().mo30896b(f8263a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
            alarmManager.cancel(service);
        }
    }

    /* renamed from: a */
    private static void m30738a(@NonNull Context context, @NonNull String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.f2836ai);
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.m30730b(context, str), 1073741824);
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
