package com.liulishuo.filedownloader.services;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.p270c.CustomComponentHolder;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p274g.ExtraKeys;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.lang.ref.WeakReference;

@SuppressLint({"Registered"})
/* loaded from: classes2.dex */
public class FileDownloadService extends Service {

    /* renamed from: a */
    private IFileDownloadServiceHandler f27610a;

    /* renamed from: b */
    private PauseAllMarker f27611b;

    /* loaded from: classes2.dex */
    public static class SeparateProcessService extends FileDownloadService {
    }

    /* loaded from: classes2.dex */
    public static class SharedMainProcessService extends FileDownloadService {
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        FileDownloadHelper.m13748a(this);
        try {
            FileDownloadUtils.m13720a(FileDownloadProperties.m13734a().f27436a);
            FileDownloadUtils.m13715a(FileDownloadProperties.m13734a().f27437b);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        FileDownloadManager gVar = new FileDownloadManager();
        if (FileDownloadProperties.m13734a().f27439d) {
            this.f27610a = new FDServiceSharedHandler(new WeakReference(this), gVar);
        } else {
            this.f27610a = new FDServiceSeparateHandler(new WeakReference(this), gVar);
        }
        PauseAllMarker.m14135b();
        this.f27611b = new PauseAllMarker((IFileDownloadIPCService) this.f27610a);
        this.f27611b.m14134c();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.f27610a.mo13409a(intent, i, i2);
        m13498a(intent);
        return 1;
    }

    /* renamed from: a */
    private void m13498a(Intent intent) {
        if (intent != null && intent.getBooleanExtra(ExtraKeys.f27417a, false)) {
            ForegroundServiceConfig d = CustomComponentHolder.m14049a().m14041d();
            if (d.m13417d() && Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(d.m13421b(), d.m13418c(), 2);
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.createNotificationChannel(notificationChannel);
                } else {
                    return;
                }
            }
            startForeground(d.m13427a(), d.m13424a(this));
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "run service foreground with config: %s", d);
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f27611b.m14133d();
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f27610a.mo13410a(intent);
    }
}
