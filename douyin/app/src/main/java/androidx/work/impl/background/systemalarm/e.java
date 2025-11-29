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
import androidx.work.impl.utils.i;
import androidx.work.impl.utils.n;
import androidx.work.impl.utils.q;
import androidx.work.j;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SystemAlarmDispatcher.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class e implements androidx.work.impl.b {
    private static final String A0 = "KEY_START_ID";
    private static final int B0 = 0;
    static final String y0 = j.a("SystemAlarmDispatcher");
    private static final String z0 = "ProcessCommand";
    final Context o0;
    private final androidx.work.impl.utils.t.a p0;
    private final q q0;
    private final androidx.work.impl.d r0;
    private final androidx.work.impl.j s0;
    final androidx.work.impl.background.systemalarm.b t0;
    private final Handler u0;
    final List<Intent> v0;
    Intent w0;
    @Nullable
    private c x0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            e eVar;
            synchronized (e.this.v0) {
                e.this.w0 = e.this.v0.get(0);
            }
            Intent intent = e.this.w0;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.w0.getIntExtra(e.A0, 0);
                j.a().a(e.y0, String.format("Processing command %s, %s", e.this.w0, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock a2 = n.a(e.this.o0, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    j.a().a(e.y0, String.format("Acquiring operation wake lock (%s) %s", action, a2), new Throwable[0]);
                    a2.acquire();
                    e.this.t0.a(e.this.w0, intExtra, e.this);
                    j.a().a(e.y0, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                    a2.release();
                    eVar = e.this;
                    dVar = new d(eVar);
                } catch (Throwable th) {
                    try {
                        j.a().b(e.y0, "Unexpected error in onHandleIntent", th);
                        j.a().a(e.y0, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                        a2.release();
                        eVar = e.this;
                        dVar = new d(eVar);
                    } catch (Throwable th2) {
                        j.a().a(e.y0, String.format("Releasing operation wake lock (%s) %s", action, a2), new Throwable[0]);
                        a2.release();
                        e eVar2 = e.this;
                        eVar2.a(new d(eVar2));
                        throw th2;
                    }
                }
                eVar.a(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {
        private final e o0;
        private final Intent p0;
        private final int q0;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(@NonNull e eVar, @NonNull Intent intent, int i) {
            this.o0 = eVar;
            this.p0 = intent;
            this.q0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.a(this.p0, this.q0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    static class d implements Runnable {
        private final e o0;

        d(@NonNull e eVar) {
            this.o0 = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@NonNull Context context) {
        this(context, null, null);
    }

    private void g() {
        if (this.u0.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @MainThread
    private void h() {
        g();
        PowerManager.WakeLock a2 = n.a(this.o0, z0);
        try {
            a2.acquire();
            this.s0.l().b(new a());
        } finally {
            a2.release();
        }
    }

    @Override // androidx.work.impl.b
    public void a(@NonNull String str, boolean z) {
        a(new b(this, androidx.work.impl.background.systemalarm.b.a(this.o0, str, z), 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.work.impl.d b() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.work.impl.utils.t.a c() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.work.impl.j d() {
        return this.s0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q e() {
        return this.q0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        j.a().a(y0, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.r0.b(this);
        this.q0.d();
        this.x0 = null;
    }

    @VisibleForTesting
    e(@NonNull Context context, @Nullable androidx.work.impl.d dVar, @Nullable androidx.work.impl.j jVar) {
        this.o0 = context.getApplicationContext();
        this.t0 = new androidx.work.impl.background.systemalarm.b(this.o0);
        this.q0 = new q();
        this.s0 = jVar == null ? androidx.work.impl.j.a(context) : jVar;
        this.r0 = dVar == null ? this.s0.i() : dVar;
        this.p0 = this.s0.l();
        this.r0.a(this);
        this.v0 = new ArrayList();
        this.w0 = null;
        this.u0 = new Handler(Looper.getMainLooper());
    }

    @MainThread
    public boolean a(@NonNull Intent intent, int i) {
        boolean z = false;
        j.a().a(y0, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        g();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            j.a().e(y0, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        } else if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && a("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        } else {
            intent.putExtra(A0, i);
            synchronized (this.v0) {
                if (!this.v0.isEmpty()) {
                    z = true;
                }
                this.v0.add(intent);
                if (!z) {
                    h();
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@NonNull c cVar) {
        if (this.x0 != null) {
            j.a().b(y0, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.x0 = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@NonNull Runnable runnable) {
        this.u0.post(runnable);
    }

    @MainThread
    void a() {
        j.a().a(y0, "Checking if commands are complete.", new Throwable[0]);
        g();
        synchronized (this.v0) {
            if (this.w0 != null) {
                j.a().a(y0, String.format("Removing command %s", this.w0), new Throwable[0]);
                if (this.v0.remove(0).equals(this.w0)) {
                    this.w0 = null;
                } else {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
            }
            i b2 = this.p0.b();
            if (!this.t0.a() && this.v0.isEmpty() && !b2.b()) {
                j.a().a(y0, "No more commands & intents.", new Throwable[0]);
                if (this.x0 != null) {
                    this.x0.a();
                }
            } else if (!this.v0.isEmpty()) {
                h();
            }
        }
    }

    @MainThread
    private boolean a(@NonNull String str) {
        g();
        synchronized (this.v0) {
            for (Intent intent : this.v0) {
                if (str.equals(intent.getAction())) {
                    return true;
                }
            }
            return false;
        }
    }
}
