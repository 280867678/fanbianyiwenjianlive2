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
import androidx.work.impl.p066b.WorkSpec;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.b */
/* loaded from: classes.dex */
public class CommandHandler implements ExecutionListener {

    /* renamed from: a */
    static final String f9690a = "ACTION_SCHEDULE_WORK";

    /* renamed from: b */
    static final String f9691b = "ACTION_DELAY_MET";

    /* renamed from: c */
    static final String f9692c = "ACTION_STOP_WORK";

    /* renamed from: d */
    static final String f9693d = "ACTION_CONSTRAINTS_CHANGED";

    /* renamed from: e */
    static final String f9694e = "ACTION_RESCHEDULE";

    /* renamed from: f */
    static final String f9695f = "ACTION_EXECUTION_COMPLETED";

    /* renamed from: g */
    static final long f9696g = 600000;

    /* renamed from: h */
    private static final String f9697h = Logger.m34417a("CommandHandler");

    /* renamed from: i */
    private static final String f9698i = "KEY_WORKSPEC_ID";

    /* renamed from: j */
    private static final String f9699j = "KEY_NEEDS_RESCHEDULE";

    /* renamed from: k */
    private final Context f9700k;

    /* renamed from: l */
    private final Map<String, ExecutionListener> f9701l = new HashMap();

    /* renamed from: m */
    private final Object f9702m = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m34675a(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f9690a);
        intent.putExtra(f9698i, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Intent m34668b(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f9691b);
        intent.putExtra(f9698i, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static Intent m34666c(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f9692c);
        intent.putExtra(f9698i, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m34676a(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f9693d);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Intent m34669b(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f9694e);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m34674a(@NonNull Context context, @NonNull String str, boolean z) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction(f9695f);
        intent.putExtra(f9698i, str);
        intent.putExtra(f9699j, z);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommandHandler(@NonNull Context context) {
        this.f9700k = context;
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        synchronized (this.f9702m) {
            ExecutionListener remove = this.f9701l.remove(str);
            if (remove != null) {
                remove.mo34603a(str, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m34677a() {
        boolean z;
        synchronized (this.f9702m) {
            z = !this.f9701l.isEmpty();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public void m34672a(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        String action = intent.getAction();
        if (f9693d.equals(action)) {
            m34664d(intent, i, eVar);
        } else if (f9694e.equals(action)) {
            m34663e(intent, i, eVar);
        } else if (!m34670a(intent.getExtras(), f9698i)) {
            Logger.m34419a().mo34412e(f9697h, String.format("Invalid request for %s, requires %s.", action, f9698i), new Throwable[0]);
        } else if (f9690a.equals(action)) {
            m34667b(intent, i, eVar);
        } else if (f9691b.equals(action)) {
            m34665c(intent, i, eVar);
        } else if (f9692c.equals(action)) {
            m34671a(intent, eVar);
        } else if (f9695f.equals(action)) {
            m34673a(intent, i);
        } else {
            Logger.m34419a().mo34413d(f9697h, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }

    /* renamed from: b */
    private void m34667b(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        String string = intent.getExtras().getString(f9698i);
        Logger.m34419a().mo34415b(f9697h, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase h = eVar.m34651d().m34562h();
        h.beginTransaction();
        try {
            WorkSpec b = h.mo34846d().mo34727b(string);
            if (b == null) {
                Logger a = Logger.m34419a();
                String str = f9697h;
                a.mo34413d(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
            } else if (b.f9588c.isFinished()) {
                Logger a2 = Logger.m34419a();
                String str2 = f9697h;
                a2.mo34413d(str2, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
            } else {
                long c = b.m34746c();
                if (!b.m34745d()) {
                    Logger.m34419a().mo34415b(f9697h, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(c)), new Throwable[0]);
                    Alarms.m34680a(this.f9700k, eVar.m34651d(), string, c);
                } else {
                    Logger.m34419a().mo34415b(f9697h, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(c)), new Throwable[0]);
                    Alarms.m34680a(this.f9700k, eVar.m34651d(), string, c);
                    eVar.m34655a(new SystemAlarmDispatcher.RunnableC1349a(eVar, m34676a(this.f9700k), i));
                }
                h.setTransactionSuccessful();
            }
        } finally {
            h.endTransaction();
        }
    }

    /* renamed from: c */
    private void m34665c(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.f9702m) {
            String string = extras.getString(f9698i);
            Logger.m34419a().mo34415b(f9697h, String.format("Handing delay met for %s", string), new Throwable[0]);
            if (!this.f9701l.containsKey(string)) {
                DelayMetCommandHandler dVar = new DelayMetCommandHandler(this.f9700k, i, string, eVar);
                this.f9701l.put(string, dVar);
                dVar.m34661a();
            } else {
                Logger.m34419a().mo34415b(f9697h, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
            }
        }
    }

    /* renamed from: a */
    private void m34671a(@NonNull Intent intent, @NonNull SystemAlarmDispatcher eVar) {
        String string = intent.getExtras().getString(f9698i);
        Logger.m34419a().mo34415b(f9697h, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        eVar.m34651d().m34561h(string);
        Alarms.m34681a(this.f9700k, eVar.m34651d(), string);
        eVar.mo34603a(string, false);
    }

    /* renamed from: d */
    private void m34664d(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Logger.m34419a().mo34415b(f9697h, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new ConstraintsCommandHandler(this.f9700k, i, eVar).m34662a();
    }

    /* renamed from: e */
    private void m34663e(@NonNull Intent intent, int i, @NonNull SystemAlarmDispatcher eVar) {
        Logger.m34419a().mo34415b(f9697h, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        eVar.m34651d().m34554n();
    }

    /* renamed from: a */
    private void m34673a(@NonNull Intent intent, int i) {
        Bundle extras = intent.getExtras();
        String string = extras.getString(f9698i);
        boolean z = extras.getBoolean(f9699j);
        Logger.m34419a().mo34415b(f9697h, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        mo34603a(string, z);
    }

    /* renamed from: a */
    private static boolean m34670a(@Nullable Bundle bundle, @NonNull String... strArr) {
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
