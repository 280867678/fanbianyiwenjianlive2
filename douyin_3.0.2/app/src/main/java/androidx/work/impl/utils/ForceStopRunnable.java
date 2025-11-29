package androidx.work.impl.utils;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.work.Logger;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.p064b.WorkSpecDao;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    @VisibleForTesting

    /* renamed from: a */
    static final String f8431a = "ACTION_FORCE_STOP_RESCHEDULE";

    /* renamed from: c */
    private static final int f8433c = -1;

    /* renamed from: e */
    private final Context f8435e;

    /* renamed from: f */
    private final WorkManagerImpl f8436f;

    /* renamed from: b */
    private static final String f8432b = Logger.m30898a("ForceStopRunnable");

    /* renamed from: d */
    private static final long f8434d = TimeUnit.DAYS.toMillis(3650);

    public ForceStopRunnable(@NonNull Context context, @NonNull WorkManagerImpl hVar) {
        this.f8435e = context.getApplicationContext();
        this.f8436f = hVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public void run() {
        if (m30617b()) {
            Logger.m30900a().mo30896b(f8432b, "Rescheduling Workers.", new Throwable[0]);
            this.f8436f.m30647n();
            this.f8436f.m30648m().m30553a(false);
        } else if (m30620a()) {
            Logger.m30900a().mo30896b(f8432b, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f8436f.m30647n();
        } else {
            WorkDatabase h = this.f8436f.m30654h();
            WorkSpecDao d = h.mo30872d();
            try {
                h.beginTransaction();
                List<WorkSpec> e = d.mo30773e();
                if (e != null && !e.isEmpty()) {
                    Logger.m30900a().mo30896b(f8432b, "Found unfinished work, scheduling it.", new Throwable[0]);
                    for (WorkSpec jVar : e) {
                        d.mo30780b(jVar.f8172b, -1L);
                    }
                    Schedulers.m30678a(this.f8436f.m30652i(), h, this.f8436f.m30651j());
                }
                h.setTransactionSuccessful();
                h.endTransaction();
                Logger.m30900a().mo30896b(f8432b, "Unfinished Workers exist, rescheduling.", new Throwable[0]);
            } catch (Throwable th) {
                h.endTransaction();
                throw th;
            }
        }
        this.f8436f.m30646o();
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m30620a() {
        if (m30618a(this.f8435e, 536870912) != null) {
            return false;
        }
        m30616b(this.f8435e);
        return true;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m30617b() {
        return this.f8436f.m30648m().m30551c();
    }

    /* renamed from: a */
    private static PendingIntent m30618a(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, m30619a(context), i);
    }

    @VisibleForTesting
    /* renamed from: a */
    static Intent m30619a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction(f8431a);
        return intent;
    }

    /* renamed from: b */
    static void m30616b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.f2836ai);
        PendingIntent a = m30618a(context, 134217728);
        long currentTimeMillis = System.currentTimeMillis() + f8434d;
        if (alarmManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            alarmManager.setExact(0, currentTimeMillis, a);
        } else {
            alarmManager.set(0, currentTimeMillis, a);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a */
        private static final String f8437a = Logger.m30898a("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && ForceStopRunnable.f8431a.equals(intent.getAction())) {
                Logger.m30900a().mo30897a(f8437a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
                ForceStopRunnable.m30616b(context);
            }
        }
    }
}
