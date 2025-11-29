package com.liulishuo.filedownloader.services;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.liulishuo.filedownloader.f0;
import com.liulishuo.filedownloader.j0.c;
import com.liulishuo.filedownloader.n0.b;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.f;
import com.liulishuo.filedownloader.n0.h;
import java.lang.ref.WeakReference;

@SuppressLint({"Registered"})
/* loaded from: classes2.dex */
public class FileDownloadService extends Service {
    private j o0;
    private f0 p0;

    /* loaded from: classes2.dex */
    public static class SeparateProcessService extends FileDownloadService {
    }

    /* loaded from: classes2.dex */
    public static class SharedMainProcessService extends FileDownloadService {
    }

    private void a(Intent intent) {
        if (intent != null && intent.getBooleanExtra(b.f7968a, false)) {
            i b2 = c.i().b();
            if (b2.d() && Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(b2.a(), b2.b(), 2);
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.createNotificationChannel(notificationChannel);
                } else {
                    return;
                }
            }
            startForeground(b2.c(), b2.a(this));
            if (e.f7971a) {
                e.a(this, "run service foreground with config: %s", b2);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.o0.a(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d.a(this);
        try {
            h.a(f.a().f7973a);
            h.a(f.a().f7974b);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        g gVar = new g();
        if (f.a().f7976d) {
            this.o0 = new e(new WeakReference(this), gVar);
        } else {
            this.o0 = new d(new WeakReference(this), gVar);
        }
        f0.c();
        this.p0 = new f0((com.liulishuo.filedownloader.k0.b) this.o0);
        this.p0.a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.p0.b();
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.o0.a(intent, i, i2);
        a(intent);
        return 1;
    }
}
