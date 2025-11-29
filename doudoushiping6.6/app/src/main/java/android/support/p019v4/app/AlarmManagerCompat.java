package android.support.p019v4.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.support.v4.app.AlarmManagerCompat */
/* loaded from: classes3.dex */
public final class AlarmManagerCompat {
    public static void setAlarmClock(@AbstractC0208af AlarmManager alarmManager, long j, @AbstractC0208af PendingIntent pendingIntent, @AbstractC0208af PendingIntent pendingIntent2) {
        if (Build.VERSION.SDK_INT >= 21) {
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, pendingIntent), pendingIntent2);
        } else {
            setExact(alarmManager, 0, j, pendingIntent2);
        }
    }

    public static void setAndAllowWhileIdle(@AbstractC0208af AlarmManager alarmManager, int i, long j, @AbstractC0208af PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(i, j, pendingIntent);
        } else {
            alarmManager.set(i, j, pendingIntent);
        }
    }

    public static void setExact(@AbstractC0208af AlarmManager alarmManager, int i, long j, @AbstractC0208af PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 19) {
            alarmManager.setExact(i, j, pendingIntent);
        } else {
            alarmManager.set(i, j, pendingIntent);
        }
    }

    public static void setExactAndAllowWhileIdle(@AbstractC0208af AlarmManager alarmManager, int i, long j, @AbstractC0208af PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setExactAndAllowWhileIdle(i, j, pendingIntent);
        } else {
            setExact(alarmManager, i, j, pendingIntent);
        }
    }

    private AlarmManagerCompat() {
    }
}
