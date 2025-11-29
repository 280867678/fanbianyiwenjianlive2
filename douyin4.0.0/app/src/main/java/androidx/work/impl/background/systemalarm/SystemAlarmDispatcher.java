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
import androidx.work.impl.utils.SerialExecutor;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import java.util.ArrayList;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemalarm.e */
/* loaded from: classes.dex */
public class SystemAlarmDispatcher implements ExecutionListener {

    /* renamed from: a */
    static final String f9721a = Logger.m34417a("SystemAlarmDispatcher");

    /* renamed from: f */
    private static final String f9722f = "ProcessCommand";

    /* renamed from: g */
    private static final String f9723g = "KEY_START_ID";

    /* renamed from: h */
    private static final int f9724h = 0;

    /* renamed from: b */
    final Context f9725b;

    /* renamed from: c */
    final CommandHandler f9726c;

    /* renamed from: d */
    final List<Intent> f9727d;

    /* renamed from: e */
    Intent f9728e;

    /* renamed from: i */
    private final AbstractC1391a f9729i;

    /* renamed from: j */
    private final WorkTimer f9730j;

    /* renamed from: k */
    private final Processor f9731k;

    /* renamed from: l */
    private final WorkManagerImpl f9732l;

    /* renamed from: m */
    private final Handler f9733m;
    @Nullable

    /* renamed from: n */
    private AbstractC1350b f9734n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC1350b {
        /* renamed from: a */
        void mo34646a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemAlarmDispatcher(@NonNull Context context) {
        this(context, null, null);
    }

    @VisibleForTesting
    SystemAlarmDispatcher(@NonNull Context context, @Nullable Processor dVar, @Nullable WorkManagerImpl jVar) {
        this.f9725b = context.getApplicationContext();
        this.f9726c = new CommandHandler(this.f9725b);
        this.f9730j = new WorkTimer();
        this.f9732l = jVar == null ? WorkManagerImpl.m34569b(context) : jVar;
        this.f9731k = dVar == null ? this.f9732l.m34557k() : dVar;
        this.f9729i = this.f9732l.m34556l();
        this.f9731k.m34631a(this);
        this.f9727d = new ArrayList();
        this.f9728e = null;
        this.f9733m = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34658a() {
        Logger.m34419a().mo34415b(f9721a, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f9731k.m34626b(this);
        this.f9730j.m34439a();
        this.f9734n = null;
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        m34655a(new RunnableC1349a(this, CommandHandler.m34674a(this.f9725b, str, z), 0));
    }

    @MainThread
    /* renamed from: a */
    public boolean m34657a(@NonNull Intent intent, int i) {
        boolean z = false;
        Logger.m34419a().mo34415b(f9721a, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        m34647h();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            Logger.m34419a().mo34413d(f9721a, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        } else if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m34654a("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        } else {
            intent.putExtra(f9723g, i);
            synchronized (this.f9727d) {
                if (!this.f9727d.isEmpty()) {
                    z = true;
                }
                this.f9727d.add(intent);
                if (!z) {
                    m34648g();
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34656a(@NonNull AbstractC1350b bVar) {
        if (this.f9734n != null) {
            Logger.m34419a().mo34412e(f9721a, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f9734n = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Processor m34653b() {
        return this.f9731k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public WorkTimer m34652c() {
        return this.f9730j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public WorkManagerImpl m34651d() {
        return this.f9732l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public AbstractC1391a m34650e() {
        return this.f9729i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34655a(@NonNull Runnable runnable) {
        this.f9733m.post(runnable);
    }

    @MainThread
    /* renamed from: f */
    void m34649f() {
        Logger.m34419a().mo34415b(f9721a, "Checking if commands are complete.", new Throwable[0]);
        m34647h();
        synchronized (this.f9727d) {
            if (this.f9728e != null) {
                Logger.m34419a().mo34415b(f9721a, String.format("Removing command %s", this.f9728e), new Throwable[0]);
                if (this.f9727d.remove(0).equals(this.f9728e)) {
                    this.f9728e = null;
                } else {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
            }
            SerialExecutor b = this.f9729i.mo34479b();
            if (!this.f9726c.m34677a() && this.f9727d.isEmpty() && !b.m34456b()) {
                Logger.m34419a().mo34415b(f9721a, "No more commands & intents.", new Throwable[0]);
                if (this.f9734n != null) {
                    this.f9734n.mo34646a();
                }
            } else if (!this.f9727d.isEmpty()) {
                m34648g();
            }
        }
    }

    @MainThread
    /* renamed from: g */
    private void m34648g() {
        m34647h();
        PowerManager.WakeLock a = WakeLocks.m34441a(this.f9725b, f9722f);
        try {
            a.acquire();
            this.f9732l.m34556l().mo34478b(new Runnable() { // from class: androidx.work.impl.background.systemalarm.e.1
                @Override // java.lang.Runnable
                public void run() {
                    RunnableC1351c cVar;
                    SystemAlarmDispatcher eVar;
                    synchronized (SystemAlarmDispatcher.this.f9727d) {
                        SystemAlarmDispatcher.this.f9728e = SystemAlarmDispatcher.this.f9727d.get(0);
                    }
                    if (SystemAlarmDispatcher.this.f9728e != null) {
                        String action = SystemAlarmDispatcher.this.f9728e.getAction();
                        int intExtra = SystemAlarmDispatcher.this.f9728e.getIntExtra(SystemAlarmDispatcher.f9723g, 0);
                        Logger.m34419a().mo34415b(SystemAlarmDispatcher.f9721a, String.format("Processing command %s, %s", SystemAlarmDispatcher.this.f9728e, Integer.valueOf(intExtra)), new Throwable[0]);
                        PowerManager.WakeLock a2 = WakeLocks.m34441a(SystemAlarmDispatcher.this.f9725b, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                        try {
                            Logger.m34419a().mo34415b(SystemAlarmDispatcher.f9721a, String.format("Acquiring operation wake lock (%s) %s", action, a2), new Throwable[0]);
                            a2.acquire();
                            SystemAlarmDispatcher.this.f9726c.m34672a(SystemAlarmDispatcher.this.f9728e, intExtra, SystemAlarmDispatcher.this);
                            Logger.m34419a().mo34415b(SystemAlarmDispatcher.f9721a, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                            a2.release();
                            eVar = SystemAlarmDispatcher.this;
                            cVar = new RunnableC1351c(eVar);
                        } catch (Throwable th) {
                            try {
                                Logger.m34419a().mo34412e(SystemAlarmDispatcher.f9721a, "Unexpected error in onHandleIntent", th);
                                Logger.m34419a().mo34415b(SystemAlarmDispatcher.f9721a, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                                a2.release();
                                eVar = SystemAlarmDispatcher.this;
                                cVar = new RunnableC1351c(eVar);
                            } catch (Throwable th2) {
                                Logger.m34419a().mo34415b(SystemAlarmDispatcher.f9721a, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                                a2.release();
                                SystemAlarmDispatcher eVar2 = SystemAlarmDispatcher.this;
                                eVar2.m34655a(new RunnableC1351c(eVar2));
                                throw th2;
                            }
                        }
                        eVar.m34655a(cVar);
                    }
                }
            });
        } finally {
            a.release();
        }
    }

    @MainThread
    /* renamed from: a */
    private boolean m34654a(@NonNull String str) {
        m34647h();
        synchronized (this.f9727d) {
            for (Intent intent : this.f9727d) {
                if (str.equals(intent.getAction())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: h */
    private void m34647h() {
        if (this.f9733m.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.e$c */
    /* loaded from: classes.dex */
    static class RunnableC1351c implements Runnable {

        /* renamed from: a */
        private final SystemAlarmDispatcher f9739a;

        RunnableC1351c(@NonNull SystemAlarmDispatcher eVar) {
            this.f9739a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9739a.m34649f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.e$a */
    /* loaded from: classes.dex */
    public static class RunnableC1349a implements Runnable {

        /* renamed from: a */
        private final SystemAlarmDispatcher f9736a;

        /* renamed from: b */
        private final Intent f9737b;

        /* renamed from: c */
        private final int f9738c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public RunnableC1349a(@NonNull SystemAlarmDispatcher eVar, @NonNull Intent intent, int i) {
            this.f9736a = eVar;
            this.f9737b = intent;
            this.f9738c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9736a.m34657a(this.f9737b, this.f9738c);
        }
    }
}
