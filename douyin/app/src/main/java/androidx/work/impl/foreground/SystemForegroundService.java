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
import androidx.work.impl.foreground.b;
import androidx.work.j;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService implements b.AbstractC0068b {
    private static final String t0 = j.a("SystemFgService");
    @Nullable
    private static SystemForegroundService u0 = null;
    private Handler p0;
    private boolean q0;
    androidx.work.impl.foreground.b r0;
    NotificationManager s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.r0.b();
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ Notification p0;
        final /* synthetic */ int q0;

        b(int i, Notification notification, int i2) {
            this.o0 = i;
            this.p0 = notification;
            this.q0 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.o0, this.p0, this.q0);
            } else {
                SystemForegroundService.this.startForeground(this.o0, this.p0);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ Notification p0;

        c(int i, Notification notification) {
            this.o0 = i;
            this.p0 = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.s0.notify(this.o0, this.p0);
        }
    }

    /* loaded from: classes.dex */
    class d implements Runnable {
        final /* synthetic */ int o0;

        d(int i) {
            this.o0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.s0.cancel(this.o0);
        }
    }

    @Nullable
    public static SystemForegroundService c() {
        return u0;
    }

    @MainThread
    private void d() {
        this.p0 = new Handler(Looper.getMainLooper());
        this.s0 = (NotificationManager) getApplicationContext().getSystemService("notification");
        this.r0 = new androidx.work.impl.foreground.b(getApplicationContext());
        this.r0.a(this);
    }

    @Override // androidx.work.impl.foreground.b.AbstractC0068b
    public void a(int i, int i2, @NonNull Notification notification) {
        this.p0.post(new b(i, notification, i2));
    }

    public void b() {
        this.p0.post(new a());
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        u0 = this;
        d();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.r0.c();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.q0) {
            j.a().c(t0, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.r0.c();
            d();
            this.q0 = false;
        }
        if (intent == null) {
            return 3;
        }
        this.r0.a(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.b.AbstractC0068b
    @MainThread
    public void stop() {
        this.q0 = true;
        j.a().a(t0, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        u0 = null;
        stopSelf();
    }

    @Override // androidx.work.impl.foreground.b.AbstractC0068b
    public void a(int i, @NonNull Notification notification) {
        this.p0.post(new c(i, notification));
    }

    @Override // androidx.work.impl.foreground.b.AbstractC0068b
    public void a(int i) {
        this.p0.post(new d(i));
    }
}
