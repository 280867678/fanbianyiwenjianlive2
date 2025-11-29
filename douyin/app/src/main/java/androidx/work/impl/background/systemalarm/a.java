package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.i;
import androidx.work.impl.utils.c;
import androidx.work.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Alarms.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2207a = j.a("Alarms");

    private a() {
    }

    public static void a(@NonNull Context context, @NonNull androidx.work.impl.j jVar, @NonNull String str, long j) {
        WorkDatabase k = jVar.k();
        androidx.work.impl.n.j d2 = k.d();
        i a2 = d2.a(str);
        if (a2 != null) {
            a(context, str, a2.f2288b);
            a(context, str, a2.f2288b, j);
            return;
        }
        int a3 = new c(k).a();
        d2.a(new i(str, a3));
        a(context, str, a3, j);
    }

    public static void a(@NonNull Context context, @NonNull androidx.work.impl.j jVar, @NonNull String str) {
        androidx.work.impl.n.j d2 = jVar.k().d();
        i a2 = d2.a(str);
        if (a2 != null) {
            a(context, str, a2.f2288b);
            j.a().a(f2207a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            d2.b(str);
        }
    }

    private static void a(@NonNull Context context, @NonNull String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.k0);
        PendingIntent service = PendingIntent.getService(context, i, b.a(context, str), 536870912);
        if (service != null && alarmManager != null) {
            j.a().a(f2207a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
            alarmManager.cancel(service);
        }
    }

    private static void a(@NonNull Context context, @NonNull String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.k0);
        PendingIntent service = PendingIntent.getService(context, i, b.a(context, str), 134217728);
        if (alarmManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            alarmManager.setExact(0, j, service);
        } else {
            alarmManager.set(0, j, service);
        }
    }
}
