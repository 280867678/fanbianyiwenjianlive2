package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public class DownloadService extends Service {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4628b = "DownloadService";

    /* renamed from: a  reason: collision with root package name */
    protected o f4629a;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        c.a(this);
        o y = c.y();
        this.f4629a = y;
        y.a(new WeakReference(this));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String str = f4628b;
        StringBuilder sb = new StringBuilder();
        sb.append("onBind downloadServiceHandler != null:");
        sb.append(this.f4629a != null);
        com.ss.android.socialbase.downloader.c.a.b(str, sb.toString());
        o oVar = this.f4629a;
        if (oVar != null) {
            return oVar.a(intent);
        }
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, final int i, final int i2) {
        if (com.ss.android.socialbase.downloader.c.a.a()) {
            com.ss.android.socialbase.downloader.c.a.b(f4628b, "DownloadService onStartCommand");
        }
        this.f4629a.c();
        ExecutorService l = c.l();
        if (l != null) {
            l.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadService.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DownloadService.this.f4629a != null) {
                        DownloadService.this.f4629a.a(intent, i, i2);
                    }
                }
            });
        }
        return c.j() ? 2 : 3;
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (com.ss.android.socialbase.downloader.c.a.a()) {
            com.ss.android.socialbase.downloader.c.a.b(f4628b, "Service onDestroy");
        }
        o oVar = this.f4629a;
        if (oVar != null) {
            oVar.d();
            this.f4629a = null;
        }
        super.onDestroy();
    }
}
