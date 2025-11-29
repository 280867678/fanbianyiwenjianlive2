package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.utils.WakeLocks;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.AbstractC1350b {

    /* renamed from: a */
    private static final String f9686a = Logger.m34417a("SystemAlarmService");

    /* renamed from: b */
    private SystemAlarmDispatcher f9687b;

    /* renamed from: c */
    private boolean f9688c;

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m34682b();
        this.f9688c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f9688c = true;
        this.f9687b.m34658a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f9688c) {
            Logger.m34419a().mo34414c(f9686a, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f9687b.m34658a();
            m34682b();
            this.f9688c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f9687b.m34657a(intent, i2);
        return 3;
    }

    @Override // androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.AbstractC1350b
    @MainThread
    /* renamed from: a */
    public void mo34646a() {
        this.f9688c = true;
        Logger.m34419a().mo34415b(f9686a, "All commands completed in dispatcher", new Throwable[0]);
        WakeLocks.m34442a();
        stopSelf();
    }

    @MainThread
    /* renamed from: b */
    private void m34682b() {
        this.f9687b = new SystemAlarmDispatcher(this);
        this.f9687b.m34656a(this);
    }
}
