package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.foreground.SystemForegroundDispatcher;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService implements SystemForegroundDispatcher.AbstractC1361a {

    /* renamed from: c */
    private static final String f9777c = Logger.m34417a("SystemFgService");
    @Nullable

    /* renamed from: d */
    private static SystemForegroundService f9778d = null;

    /* renamed from: a */
    SystemForegroundDispatcher f9779a;

    /* renamed from: b */
    NotificationManager f9780b;

    /* renamed from: e */
    private Handler f9781e;

    /* renamed from: f */
    private boolean f9782f;

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        f9778d = this;
        m34611d();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f9782f) {
            Logger.m34419a().mo34414c(f9777c, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f9779a.m34602b();
            m34611d();
            this.f9782f = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f9779a.m34605a(intent);
        return 3;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f9779a.m34602b();
    }

    @MainThread
    /* renamed from: d */
    private void m34611d() {
        this.f9781e = new Handler(Looper.getMainLooper());
        this.f9780b = (NotificationManager) getApplicationContext().getSystemService("notification");
        this.f9779a = new SystemForegroundDispatcher(getApplicationContext());
        this.f9779a.m34604a(this);
    }

    /* renamed from: b */
    public void m34613b() {
        this.f9781e.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.1
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.f9779a.m34599c();
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.AbstractC1361a
    @MainThread
    /* renamed from: a */
    public void mo34596a() {
        this.f9782f = true;
        Logger.m34419a().mo34415b(f9777c, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f9778d = null;
        stopSelf();
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.AbstractC1361a
    /* renamed from: a */
    public void mo34594a(final int i, final int i2, @NonNull final Notification notification) {
        this.f9781e.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.2
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 29) {
                    SystemForegroundService.this.startForeground(i, notification, i2);
                } else {
                    SystemForegroundService.this.startForeground(i, notification);
                }
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.AbstractC1361a
    /* renamed from: a */
    public void mo34593a(final int i, @NonNull final Notification notification) {
        this.f9781e.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.3
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.f9780b.notify(i, notification);
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.AbstractC1361a
    /* renamed from: a */
    public void mo34595a(final int i) {
        this.f9781e.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.4
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.f9780b.cancel(i);
            }
        });
    }

    @Nullable
    /* renamed from: c */
    public static SystemForegroundService m34612c() {
        return f9778d;
    }
}
