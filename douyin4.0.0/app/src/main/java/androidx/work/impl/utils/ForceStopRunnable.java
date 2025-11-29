package androidx.work.impl.utils;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabasePathHelper;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.p066b.WorkProgressDao;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.p066b.WorkSpecDao;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    @VisibleForTesting

    /* renamed from: a */
    static final String f9910a = "ACTION_FORCE_STOP_RESCHEDULE";

    /* renamed from: c */
    private static final int f9912c = -1;

    /* renamed from: e */
    private final Context f9914e;

    /* renamed from: f */
    private final WorkManagerImpl f9915f;

    /* renamed from: b */
    private static final String f9911b = Logger.m34417a("ForceStopRunnable");

    /* renamed from: d */
    private static final long f9913d = TimeUnit.DAYS.toMillis(3650);

    public ForceStopRunnable(@NonNull Context context, @NonNull WorkManagerImpl jVar) {
        this.f9914e = context.getApplicationContext();
        this.f9915f = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WorkDatabasePathHelper.m34579a(this.f9914e);
        Logger.m34419a().mo34415b(f9911b, "Performing cleanup operations.", new Throwable[0]);
        try {
            boolean b = m34529b();
            if (m34527c()) {
                Logger.m34419a().mo34415b(f9911b, "Rescheduling Workers.", new Throwable[0]);
                this.f9915f.m34554n();
                this.f9915f.m34555m().m34465a(false);
            } else if (m34532a()) {
                Logger.m34419a().mo34415b(f9911b, "Application was force-stopped, rescheduling.", new Throwable[0]);
                this.f9915f.m34554n();
            } else if (b) {
                Logger.m34419a().mo34415b(f9911b, "Found unfinished work, scheduling it.", new Throwable[0]);
                Schedulers.m34614a(this.f9915f.m34560i(), this.f9915f.m34562h(), this.f9915f.m34558j());
            }
            this.f9915f.m34553o();
        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteDatabaseCorruptException e) {
            Logger.m34419a().mo34412e(f9911b, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
            throw new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m34532a() {
        if (m34530a(this.f9914e, 536870912) != null) {
            return false;
        }
        m34528b(this.f9914e);
        return true;
    }

    @VisibleForTesting
    /* renamed from: b */
    public boolean m34529b() {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler.m34634b(this.f9914e);
        }
        WorkDatabase h = this.f9915f.m34562h();
        WorkSpecDao d = h.mo34846d();
        WorkProgressDao i = h.mo34836i();
        h.beginTransaction();
        try {
            List<WorkSpec> f = d.mo34717f();
            boolean z = f != null && !f.isEmpty();
            if (z) {
                for (WorkSpec rVar : f) {
                    d.mo34738a(WorkInfo.State.ENQUEUED, rVar.f9587b);
                    d.mo34726b(rVar.f9587b, -1L);
                }
            }
            i.mo34757a();
            h.setTransactionSuccessful();
            return z;
        } finally {
            h.endTransaction();
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    boolean m34527c() {
        return this.f9915f.m34555m().m34463c();
    }

    /* renamed from: a */
    private static PendingIntent m34530a(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, m34531a(context), i);
    }

    @VisibleForTesting
    /* renamed from: a */
    static Intent m34531a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction(f9910a);
        return intent;
    }

    /* renamed from: b */
    static void m34528b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.f4167ak);
        PendingIntent a = m34530a(context, 134217728);
        long currentTimeMillis = System.currentTimeMillis() + f9913d;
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
        private static final String f9916a = Logger.m34417a("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && ForceStopRunnable.f9910a.equals(intent.getAction())) {
                Logger.m34419a().mo34416a(f9916a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
                ForceStopRunnable.m34528b(context);
            }
        }
    }
}
