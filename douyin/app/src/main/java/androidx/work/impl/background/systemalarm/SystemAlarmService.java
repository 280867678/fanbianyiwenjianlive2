package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.impl.utils.n;
import androidx.work.j;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService implements e.c {
    private static final String r0 = j.a("SystemAlarmService");
    private e p0;
    private boolean q0;

    @MainThread
    private void b() {
        this.p0 = new e(this);
        this.p0.a(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    @MainThread
    public void a() {
        this.q0 = true;
        j.a().a(r0, "All commands completed in dispatcher", new Throwable[0]);
        n.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        b();
        this.q0 = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.q0 = true;
        this.p0.f();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.q0) {
            j.a().c(r0, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.p0.f();
            b();
            this.q0 = false;
        }
        if (intent == null) {
            return 3;
        }
        this.p0.a(intent, i2);
        return 3;
    }
}
