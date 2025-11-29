package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.impl.n.r;
import androidx.work.j;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommandHandler.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b implements androidx.work.impl.b {
    static final long A0 = 600000;
    private static final String r0 = j.a("CommandHandler");
    static final String s0 = "ACTION_SCHEDULE_WORK";
    static final String t0 = "ACTION_DELAY_MET";
    static final String u0 = "ACTION_STOP_WORK";
    static final String v0 = "ACTION_CONSTRAINTS_CHANGED";
    static final String w0 = "ACTION_RESCHEDULE";
    static final String x0 = "ACTION_EXECUTION_COMPLETED";
    private static final String y0 = "KEY_WORKSPEC_ID";
    private static final String z0 = "KEY_NEEDS_RESCHEDULE";
    private final Context o0;
    private final Map<String, androidx.work.impl.b> p0 = new HashMap();
    private final Object q0 = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(@NonNull Context context) {
        this.o0 = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(t0);
        intent.putExtra(y0, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(s0);
        intent.putExtra(y0, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent c(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(u0);
        intent.putExtra(y0, str);
        return intent;
    }

    private void d(@NonNull Intent intent, int i, @NonNull e eVar) {
        j.a().a(r0, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        eVar.d().n();
    }

    private void e(@NonNull Intent intent, int i, @NonNull e eVar) {
        String string = intent.getExtras().getString(y0);
        j.a().a(r0, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase k = eVar.d().k();
        k.beginTransaction();
        try {
            r g = k.g().g(string);
            if (g == null) {
                j a2 = j.a();
                String str = r0;
                a2.e(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
            } else if (g.f2309b.isFinished()) {
                j a3 = j.a();
                String str2 = r0;
                a3.e(str2, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
            } else {
                long a4 = g.a();
                if (!g.b()) {
                    j.a().a(r0, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(a4)), new Throwable[0]);
                    a.a(this.o0, eVar.d(), string, a4);
                } else {
                    j.a().a(r0, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(a4)), new Throwable[0]);
                    a.a(this.o0, eVar.d(), string, a4);
                    eVar.a(new e.b(eVar, a(this.o0), i));
                }
                k.setTransactionSuccessful();
            }
        } finally {
            k.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(v0);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(w0);
        return intent;
    }

    private void c(@NonNull Intent intent, int i, @NonNull e eVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.q0) {
            String string = extras.getString(y0);
            j.a().a(r0, String.format("Handing delay met for %s", string), new Throwable[0]);
            if (!this.p0.containsKey(string)) {
                d dVar = new d(this.o0, i, string, eVar);
                this.p0.put(string, dVar);
                dVar.a();
            } else {
                j.a().a(r0, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(@NonNull Context context, @NonNull String str, boolean z) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(x0);
        intent.putExtra(y0, str);
        intent.putExtra(z0, z);
        return intent;
    }

    private void b(@NonNull Intent intent, int i, @NonNull e eVar) {
        j.a().a(r0, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new c(this.o0, i, eVar).a();
    }

    @Override // androidx.work.impl.b
    public void a(@NonNull String str, boolean z) {
        synchronized (this.q0) {
            androidx.work.impl.b remove = this.p0.remove(str);
            if (remove != null) {
                remove.a(str, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        boolean z;
        synchronized (this.q0) {
            z = !this.p0.isEmpty();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public void a(@NonNull Intent intent, int i, @NonNull e eVar) {
        String action = intent.getAction();
        if (v0.equals(action)) {
            b(intent, i, eVar);
        } else if (w0.equals(action)) {
            d(intent, i, eVar);
        } else if (!a(intent.getExtras(), y0)) {
            j.a().b(r0, String.format("Invalid request for %s, requires %s.", action, y0), new Throwable[0]);
        } else if (s0.equals(action)) {
            e(intent, i, eVar);
        } else if (t0.equals(action)) {
            c(intent, i, eVar);
        } else if (u0.equals(action)) {
            a(intent, eVar);
        } else if (x0.equals(action)) {
            a(intent, i);
        } else {
            j.a().e(r0, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }

    private void a(@NonNull Intent intent, @NonNull e eVar) {
        String string = intent.getExtras().getString(y0);
        j.a().a(r0, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        eVar.d().i(string);
        a.a(this.o0, eVar.d(), string);
        eVar.a(string, false);
    }

    private void a(@NonNull Intent intent, int i) {
        Bundle extras = intent.getExtras();
        String string = extras.getString(y0);
        boolean z = extras.getBoolean(z0);
        j.a().a(r0, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        a(string, z);
    }

    private static boolean a(@Nullable Bundle bundle, @NonNull String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }
}
