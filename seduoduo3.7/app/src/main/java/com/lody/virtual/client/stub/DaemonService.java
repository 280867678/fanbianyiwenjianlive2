package com.lody.virtual.client.stub;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.lody.virtual.C4379R;
import com.lody.virtual.VAConfig;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.Constants;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.io.File;

/* loaded from: classes2.dex */
public class DaemonService extends Service {
    public static final int NOTIFY_ID = 1001;
    public static boolean showNotification = true;

    /* loaded from: classes2.dex */
    public static final class InnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel("com.hex.wanshiwu", "下载任务", 4);
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(-65536);
                notificationChannel.setShowBadge(true);
                notificationChannel.setLockscreenVisibility(1);
                ((NotificationManager) getSystemService(ServiceManagerNative.NOTIFICATION)).createNotificationChannel(notificationChannel);
                Notification notification = new Notification.Builder(this).setChannelId("com.hex.wanshiwu").setTicker("Nature").setSmallIcon(C4379R.C4380drawable.push_small).setContentTitle(VAConfig.Name).setContentText("").getNotification();
                notification.flags |= 32;
                startForeground(1001, notification);
            } else {
                startForeground(1001, new Notification());
            }
            stopForeground(true);
            stopSelf();
            return super.onStartCommand(intent, i, i2);
        }
    }

    public static void startup(Context context) {
        if (context != null) {
            try {
                File fileStreamPath = context.getFileStreamPath(Constants.NO_NOTIFICATION_FLAG);
                if (Build.VERSION.SDK_INT >= 25 && fileStreamPath.exists()) {
                    showNotification = false;
                }
                context.startService(new Intent(context, DaemonService.class));
                if (VirtualCore.get().isServerProcess()) {
                    DaemonJobService.scheduleJob(context);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (showNotification) {
            startService(new Intent(this, InnerService.class));
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel("com.hex.wanshiwu", "下载任务", 4);
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(-65536);
                notificationChannel.setShowBadge(true);
                notificationChannel.setLockscreenVisibility(1);
                ((NotificationManager) getSystemService(ServiceManagerNative.NOTIFICATION)).createNotificationChannel(notificationChannel);
                Notification notification = new Notification.Builder(this).setChannelId("com.hex.wanshiwu").setTicker("Nature").setSmallIcon(C4379R.C4380drawable.push_small).setContentTitle(VAConfig.Name).setContentText("").getNotification();
                notification.flags |= 32;
                startForeground(1001, notification);
                return;
            }
            startForeground(1001, new Notification());
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        startup(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }
}
