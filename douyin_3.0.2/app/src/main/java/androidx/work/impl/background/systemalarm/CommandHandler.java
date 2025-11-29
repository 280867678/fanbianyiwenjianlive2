package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.p064b.WorkSpec;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.b */
/* loaded from: classes.dex */
public class CommandHandler implements ExecutionListener {

    /* renamed from: a */
    static final String f8264a = "ACTION_SCHEDULE_WORK";

    /* renamed from: b */
    static final String f8265b = "ACTION_DELAY_MET";

    /* renamed from: c */
    static final String f8266c = "ACTION_STOP_WORK";

    /* renamed from: d */
    static final String f8267d = "ACTION_CONSTRAINTS_CHANGED";

    /* renamed from: e */
    static final String f8268e = "ACTION_RESCHEDULE";

    /* renamed from: f */
    static final String f8269f = "ACTION_EXECUTION_COMPLETED";

    /* renamed from: g */
    static final long f8270g = 600000;

    /* renamed from: h */
    private static final String f8271h = Logger.m30898a("CommandHandler");

    /* renamed from: i */
    private static final String f8272i = "KEY_WORKSPEC_ID";

    /* renamed from: j */
    private static final String f8273j = "KEY_NEEDS_RESCHEDULE";

    /* renamed from: k */
    private final Context f8274k;

    /* renamed from: l */
    private final Map<String, ExecutionListener> f8275l = new HashMap();

    /* renamed from: m */
    private final Object f8276m = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m30735a(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f8264a);
        intent.putExtra(f8272i, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Intent m30730b(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f8265b);
        intent.putExtra(f8272i, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static Intent m30728c(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f8266c);
        intent.putExtra(f8272i, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m30736a(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f8267d);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Intent m30731b(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f8268e);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m30734a(@NonNull Context context, @NonNull String str, boolean z) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f8269f);
        intent.putExtra(f8272i, str);
        intent.putExtra(f8273j, z);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommandHandler(@NonNull Context context) {
        this.f8274k = context;
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo30688a(@NonNull String str, boolean z) {
        synchronized (this.f8276m) {
            ExecutionListener remove = this.f8275l.remove(str);
            if (remove != null) {
                remove.mo30688a(str, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m30737a() {
        boolean z;
        synchronized (this.f8276m) {
            z = !this.f8275l.isEmpty();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public void m30733a(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        String action = intent.getAction();
        if (f8267d.equals(action)) {
            m30725e(intent, i, eVar);
        } else if (f8268e.equals(action)) {
            m30724f(intent, i, eVar);
        } else if (!m30732a(intent.getExtras(), f8272i)) {
            Logger.m30900a().mo30893e(f8271h, String.format("Invalid request for %s, requires %s.", action, f8272i), new Throwable[0]);
        } else if (f8264a.equals(action)) {
            m30729b(intent, i, eVar);
        } else if (f8265b.equals(action)) {
            m30727c(intent, i, eVar);
        } else if (f8266c.equals(action)) {
            m30726d(intent, i, eVar);
        } else if (f8269f.equals(action)) {
            m30723g(intent, i, eVar);
        } else {
            Logger.m30900a().mo30894d(f8271h, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }

    /* renamed from: b */
    private void m30729b(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        String string = intent.getExtras().getString(f8272i);
        Logger.m30900a().mo30896b(f8271h, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase h = eVar.m30711d().m30654h();
        h.beginTransaction();
        try {
            WorkSpec b = h.mo30872d().mo30781b(string);
            if (b == null) {
                Logger a = Logger.m30900a();
                String str = f8271h;
                a.mo30894d(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
            } else if (b.f8173c.isFinished()) {
                Logger a2 = Logger.m30900a();
                String str2 = f8271h;
                a2.mo30894d(str2, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
            } else {
                long c = b.m30797c();
                if (!b.m30796d()) {
                    Logger.m30900a().mo30896b(f8271h, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(c)), new Throwable[0]);
                    Alarms.m30740a(this.f8274k, eVar.m30711d(), string, c);
                } else {
                    Logger.m30900a().mo30896b(f8271h, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(c)), new Throwable[0]);
                    Alarms.m30740a(this.f8274k, eVar.m30711d(), string, c);
                    eVar.m30715a(new SystemAlarmDispatcher.RunnableC1164a(eVar, m30736a(this.f8274k), i));
                }
                h.setTransactionSuccessful();
            }
        } finally {
            h.endTransaction();
        }
    }

    /* renamed from: c */
    private void m30727c(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.f8276m) {
            String string = extras.getString(f8272i);
            Logger.m30900a().mo30896b(f8271h, String.format("Handing delay met for %s", string), new Throwable[0]);
            if (!this.f8275l.containsKey(string)) {
                DelayMetCommandHandler dVar = new DelayMetCommandHandler(this.f8274k, i, string, eVar);
                this.f8275l.put(string, dVar);
                dVar.m30721a();
            } else {
                Logger.m30900a().mo30896b(f8271h, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
            }
        }
    }

    /* renamed from: d */
    private void m30726d(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        String string = intent.getExtras().getString(f8272i);
        Logger.m30900a().mo30896b(f8271h, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        eVar.m30711d().m30653h(string);
        Alarms.m30741a(this.f8274k, eVar.m30711d(), string);
        eVar.mo30688a(string, false);
    }

    /* renamed from: e */
    private void m30725e(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Logger.m30900a().mo30896b(f8271h, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new ConstraintsCommandHandler(this.f8274k, i, eVar).m30722a();
    }

    /* renamed from: f */
    private void m30724f(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Logger.m30900a().mo30896b(f8271h, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        eVar.m30711d().m30647n();
    }

    /* renamed from: g */
    private void m30723g(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Bundle extras = intent.getExtras();
        String string = extras.getString(f8272i);
        boolean z = extras.getBoolean(f8273j);
        Logger.m30900a().mo30896b(f8271h, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        mo30688a(string, z);
    }

    /* renamed from: a */
    private static boolean m30732a(@Nullable Bundle bundle, @NonNull String... strArr) {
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
