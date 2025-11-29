package com.liulishuo.filedownloader.services;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.p246c.CustomComponentHolder;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p250g.ExtraKeys;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.lang.ref.WeakReference;

@SuppressLint({"Registered"})
/* loaded from: classes2.dex */
public class FileDownloadService extends Service {

    /* renamed from: a */
    private IFileDownloadServiceHandler f25426a;

    /* renamed from: b */
    private PauseAllMarker f25427b;

    /* loaded from: classes2.dex */
    public static class SeparateProcessService extends FileDownloadService {
    }

    /* loaded from: classes2.dex */
    public static class SharedMainProcessService extends FileDownloadService {
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        FileDownloadHelper.m11346a(this);
        try {
            FileDownloadUtils.m11318a(FileDownloadProperties.m11332a().f25252a);
            FileDownloadUtils.m11313a(FileDownloadProperties.m11332a().f25253b);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        FileDownloadManager gVar = new FileDownloadManager();
        if (FileDownloadProperties.m11332a().f25255d) {
            this.f25426a = new FDServiceSharedHandler(new WeakReference(this), gVar);
        } else {
            this.f25426a = new FDServiceSeparateHandler(new WeakReference(this), gVar);
        }
        PauseAllMarker.m11733b();
        this.f25427b = new PauseAllMarker((IFileDownloadIPCService) this.f25426a);
        this.f25427b.m11732c();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.f25426a.mo11007a(intent, i, i2);
        m11096a(intent);
        return 1;
    }

    /* renamed from: a */
    private void m11096a(Intent intent) {
        if (intent != null && intent.getBooleanExtra(ExtraKeys.f25233a, false)) {
            ForegroundServiceConfig d = CustomComponentHolder.m11647a().m11639d();
            if (d.m11015d() && Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(d.m11019b(), d.m11016c(), 2);
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.createNotificationChannel(notificationChannel);
                } else {
                    return;
                }
            }
            startForeground(d.m11025a(), d.m11022a(this));
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "run service foreground with config: %s", d);
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f25427b.m11731d();
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f25426a.mo11008a(intent);
    }
}
