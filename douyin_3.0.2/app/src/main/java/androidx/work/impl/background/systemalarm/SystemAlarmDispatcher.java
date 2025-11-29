package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.WakeLocks;
import java.util.ArrayList;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.e */
/* loaded from: classes.dex */
public class SystemAlarmDispatcher implements ExecutionListener {

    /* renamed from: a */
    static final String f8292a = Logger.m30898a("SystemAlarmDispatcher");

    /* renamed from: f */
    private static final String f8293f = "ProcessCommand";

    /* renamed from: g */
    private static final String f8294g = "KEY_START_ID";

    /* renamed from: h */
    private static final int f8295h = 0;

    /* renamed from: b */
    final Context f8296b;

    /* renamed from: c */
    final CommandHandler f8297c;

    /* renamed from: d */
    final List<Intent> f8298d;

    /* renamed from: e */
    Intent f8299e;

    /* renamed from: i */
    private final WorkTimer f8300i;

    /* renamed from: j */
    private final Processor f8301j;

    /* renamed from: k */
    private final WorkManagerImpl f8302k;

    /* renamed from: l */
    private final Handler f8303l;
    @Nullable

    /* renamed from: m */
    private AbstractC1165b f8304m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC1165b {
        /* renamed from: a */
        void mo30707a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemAlarmDispatcher(@NonNull Context context) {
        this(context, null, null);
    }

    @VisibleForTesting
    SystemAlarmDispatcher(@NonNull Context context, @Nullable Processor cVar, @Nullable WorkManagerImpl hVar) {
        this.f8296b = context.getApplicationContext();
        this.f8297c = new CommandHandler(this.f8296b);
        this.f8300i = new WorkTimer();
        this.f8302k = hVar == null ? WorkManagerImpl.m30657f() : hVar;
        this.f8301j = cVar == null ? this.f8302k.m30650k() : cVar;
        this.f8301j.m30691a(this);
        this.f8298d = new ArrayList();
        this.f8299e = null;
        this.f8303l = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m30718a() {
        this.f8301j.m30687b(this);
        this.f8300i.m30705a();
        this.f8304m = null;
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo30688a(@NonNull String str, boolean z) {
        m30715a(new RunnableC1164a(this, CommandHandler.m30734a(this.f8296b, str, z), 0));
    }

    @MainThread
    /* renamed from: a */
    public boolean m30717a(@NonNull Intent intent, int i) {
        boolean z = false;
        Logger.m30900a().mo30896b(f8292a, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        m30708g();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            Logger.m30900a().mo30894d(f8292a, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        } else if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m30714a("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        } else {
            intent.putExtra(f8294g, i);
            synchronized (this.f8298d) {
                if (!this.f8298d.isEmpty()) {
                    z = true;
                }
                this.f8298d.add(intent);
                if (!z) {
                    m30709f();
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m30716a(@NonNull AbstractC1165b bVar) {
        if (this.f8304m != null) {
            Logger.m30900a().mo30893e(f8292a, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f8304m = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Processor m30713b() {
        return this.f8301j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public WorkTimer m30712c() {
        return this.f8300i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public WorkManagerImpl m30711d() {
        return this.f8302k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m30715a(@NonNull Runnable runnable) {
        this.f8303l.post(runnable);
    }

    @MainThread
    /* renamed from: e */
    void m30710e() {
        Logger.m30900a().mo30896b(f8292a, "Checking if commands are complete.", new Throwable[0]);
        m30708g();
        synchronized (this.f8298d) {
            if (this.f8299e != null) {
                Logger.m30900a().mo30896b(f8292a, String.format("Removing command %s", this.f8299e), new Throwable[0]);
                if (this.f8298d.remove(0).equals(this.f8299e)) {
                    this.f8299e = null;
                } else {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
            }
            if (!this.f8297c.m30737a() && this.f8298d.isEmpty()) {
                Logger.m30900a().mo30896b(f8292a, "No more commands & intents.", new Throwable[0]);
                if (this.f8304m != null) {
                    this.f8304m.mo30707a();
                }
            } else if (!this.f8298d.isEmpty()) {
                m30709f();
            }
        }
    }

    @MainThread
    /* renamed from: f */
    private void m30709f() {
        m30708g();
        PowerManager.WakeLock a = WakeLocks.m30535a(this.f8296b, f8293f);
        try {
            a.acquire();
            this.f8302k.m30649l().mo30567b(new Runnable() { // from class: androidx.work.impl.background.systemalarm.e.1
                @Override // java.lang.Runnable
                public void run() {
                    RunnableC1166c cVar;
                    SystemAlarmDispatcher eVar;
                    synchronized (SystemAlarmDispatcher.this.f8298d) {
                        SystemAlarmDispatcher.this.f8299e = SystemAlarmDispatcher.this.f8298d.get(0);
                    }
                    if (SystemAlarmDispatcher.this.f8299e != null) {
                        String action = SystemAlarmDispatcher.this.f8299e.getAction();
                        int intExtra = SystemAlarmDispatcher.this.f8299e.getIntExtra(SystemAlarmDispatcher.f8294g, 0);
                        Logger.m30900a().mo30896b(SystemAlarmDispatcher.f8292a, String.format("Processing command %s, %s", SystemAlarmDispatcher.this.f8299e, Integer.valueOf(intExtra)), new Throwable[0]);
                        PowerManager.WakeLock a2 = WakeLocks.m30535a(SystemAlarmDispatcher.this.f8296b, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                        try {
                            Logger.m30900a().mo30896b(SystemAlarmDispatcher.f8292a, String.format("Acquiring operation wake lock (%s) %s", action, a2), new Throwable[0]);
                            a2.acquire();
                            SystemAlarmDispatcher.this.f8297c.m30733a(SystemAlarmDispatcher.this.f8299e, intExtra, SystemAlarmDispatcher.this);
                            Logger.m30900a().mo30896b(SystemAlarmDispatcher.f8292a, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                            a2.release();
                            eVar = SystemAlarmDispatcher.this;
                            cVar = new RunnableC1166c(eVar);
                        } catch (Throwable th) {
                            try {
                                Logger.m30900a().mo30893e(SystemAlarmDispatcher.f8292a, "Unexpected error in onHandleIntent", th);
                                Logger.m30900a().mo30896b(SystemAlarmDispatcher.f8292a, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                                a2.release();
                                eVar = SystemAlarmDispatcher.this;
                                cVar = new RunnableC1166c(eVar);
                            } catch (Throwable th2) {
                                Logger.m30900a().mo30896b(SystemAlarmDispatcher.f8292a, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                                a2.release();
                                SystemAlarmDispatcher eVar2 = SystemAlarmDispatcher.this;
                                eVar2.m30715a(new RunnableC1166c(eVar2));
                                throw th2;
                            }
                        }
                        eVar.m30715a(cVar);
                    }
                }
            });
        } finally {
            a.release();
        }
    }

    @MainThread
    /* renamed from: a */
    private boolean m30714a(@NonNull String str) {
        m30708g();
        synchronized (this.f8298d) {
            for (Intent intent : this.f8298d) {
                if (str.equals(intent.getAction())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: g */
    private void m30708g() {
        if (this.f8303l.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.e$c */
    /* loaded from: classes.dex */
    static class RunnableC1166c implements Runnable {

        /* renamed from: a */
        private final SystemAlarmDispatcher f8309a;

        RunnableC1166c(@NonNull SystemAlarmDispatcher eVar) {
            this.f8309a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8309a.m30710e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.e$a */
    /* loaded from: classes.dex */
    public static class RunnableC1164a implements Runnable {

        /* renamed from: a */
        private final SystemAlarmDispatcher f8306a;

        /* renamed from: b */
        private final Intent f8307b;

        /* renamed from: c */
        private final int f8308c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public RunnableC1164a(@NonNull SystemAlarmDispatcher eVar, @NonNull Intent intent, int i) {
            this.f8306a = eVar;
            this.f8307b = intent;
            this.f8308c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8306a.m30717a(this.f8307b, this.f8308c);
        }
    }
}
