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
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.b;
import androidx.work.impl.f;
import androidx.work.impl.i;
import androidx.work.impl.j;
import androidx.work.impl.n.p;
import androidx.work.impl.n.r;
import androidx.work.impl.n.s;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    @VisibleForTesting
    static final String r0 = "ACTION_FORCE_STOP_RESCHEDULE";
    private static final int s0 = -1;
    private final Context o0;
    private final j p0;
    private static final String q0 = androidx.work.j.a("ForceStopRunnable");
    private static final long t0 = TimeUnit.DAYS.toMillis(3650);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private static final String f2355a = androidx.work.j.a("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && ForceStopRunnable.r0.equals(intent.getAction())) {
                androidx.work.j.a().d(f2355a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
                ForceStopRunnable.b(context);
            }
        }
    }

    public ForceStopRunnable(@NonNull Context context, @NonNull j jVar) {
        this.o0 = context.getApplicationContext();
        this.p0 = jVar;
    }

    @VisibleForTesting
    public boolean a() {
        if (Build.VERSION.SDK_INT >= 23) {
            b.b(this.o0);
        }
        WorkDatabase k = this.p0.k();
        s g = k.g();
        p f = k.f();
        k.beginTransaction();
        try {
            List<r> d2 = g.d();
            boolean z = d2 != null && !d2.isEmpty();
            if (z) {
                for (r rVar : d2) {
                    g.a(WorkInfo.State.ENQUEUED, rVar.f2308a);
                    g.a(rVar.f2308a, -1L);
                }
            }
            f.deleteAll();
            k.setTransactionSuccessful();
            return z;
        } finally {
            k.endTransaction();
        }
    }

    @VisibleForTesting
    public boolean b() {
        if (a(this.o0, 536870912) != null) {
            return false;
        }
        b(this.o0);
        return true;
    }

    @VisibleForTesting
    boolean c() {
        return this.p0.h().c();
    }

    @Override // java.lang.Runnable
    public void run() {
        i.c(this.o0);
        androidx.work.j.a().a(q0, "Performing cleanup operations.", new Throwable[0]);
        try {
            boolean a2 = a();
            if (c()) {
                androidx.work.j.a().a(q0, "Rescheduling Workers.", new Throwable[0]);
                this.p0.n();
                this.p0.h().a(false);
            } else if (b()) {
                androidx.work.j.a().a(q0, "Application was force-stopped, rescheduling.", new Throwable[0]);
                this.p0.n();
            } else if (a2) {
                androidx.work.j.a().a(q0, "Found unfinished work, scheduling it.", new Throwable[0]);
                f.a(this.p0.g(), this.p0.k(), this.p0.j());
            }
            this.p0.m();
        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteDatabaseCorruptException e) {
            androidx.work.j.a().b(q0, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
            throw new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
        }
    }

    static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.k0);
        PendingIntent a2 = a(context, 134217728);
        long currentTimeMillis = System.currentTimeMillis() + t0;
        if (alarmManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            alarmManager.setExact(0, currentTimeMillis, a2);
        } else {
            alarmManager.set(0, currentTimeMillis, a2);
        }
    }

    private static PendingIntent a(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, a(context), i);
    }

    @VisibleForTesting
    static Intent a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction(r0);
        return intent;
    }
}
