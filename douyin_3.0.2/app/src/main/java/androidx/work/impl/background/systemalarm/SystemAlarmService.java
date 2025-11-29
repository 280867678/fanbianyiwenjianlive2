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
public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.AbstractC1165b {

    /* renamed from: a */
    private static final String f8261a = Logger.m30898a("SystemAlarmService");

    /* renamed from: b */
    private SystemAlarmDispatcher f8262b;

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f8262b = new SystemAlarmDispatcher(this);
        this.f8262b.m30716a(this);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f8262b.m30718a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (intent == null) {
            return 3;
        }
        this.f8262b.m30717a(intent, i2);
        return 3;
    }

    @Override // androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.AbstractC1165b
    @MainThread
    /* renamed from: a */
    public void mo30707a() {
        Logger.m30900a().mo30896b(f8261a, "All commands completed in dispatcher", new Throwable[0]);
        WakeLocks.m30536a();
        stopSelf();
    }
}
