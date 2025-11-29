package com.tencent.imsdk.session.remote;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.imsdk.session.IBaseService;
import com.tencent.imsdk.session.IWrapperCallback;
import com.tencent.imsdk.session.SessionBroadcastReceiver;
import com.tencent.imsdk.session.remote.AssistService;

@Deprecated
/* loaded from: classes.dex */
public class SessionService extends Service {
    private static final int FLAG_RECEIVER_INCLUDE_BACKGROUND = 16777216;
    private static final String TAG = "SessionService";
    private AssistServiceConnection assistServiceConnection;
    Binder binder = new IBaseService.Stub() { // from class: com.tencent.imsdk.session.remote.SessionService.1
        @Override // com.tencent.imsdk.session.IBaseService
        public void init(IWrapperCallback iWrapperCallback) throws RemoteException {
            RLog.getInstance().SetWrapperCallback(iWrapperCallback);
            RLog.m5687i(SessionService.TAG, "----- IBaseService init -----");
        }

        @Override // com.tencent.imsdk.session.IBaseService
        public void uninit() throws RemoteException {
            RLog.m5687i(SessionService.TAG, "----- IBaseService uninit -----");
        }
    };

    @Override // android.app.Service
    public void onCreate() {
        RLog.m5687i(TAG, "----- SessionService OnCreate -----");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        RLog.m5687i(TAG, "----- SessionService onStartCommand -----");
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        RLog.m5687i(TAG, "----- SessionService onDestroy -----");
        super.onDestroy();
        System.exit(0);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        RLog.m5687i(TAG, "----- SessionService onBind -----");
        return this.binder;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        RLog.m5687i(TAG, "----- SessionService onUnbind -----");
        RLog.getInstance().SetWrapperCallback(null);
        attemptToBootApp();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        RLog.m5687i(TAG, "onTaskRemoved, restarting SessionService...");
        RLog.getInstance().SetWrapperCallback(null);
        attemptToBootApp();
        super.onTaskRemoved(intent);
    }

    private void cancelRebootTimer() {
        if (Build.VERSION.SDK_INT < 21) {
            cancelAlarmer();
        } else if (Build.VERSION.SDK_INT < 26) {
            cancelJob();
        }
    }

    private void addRebootTimer() {
        if (Build.VERSION.SDK_INT < 21) {
            addAlarmer();
        } else if (Build.VERSION.SDK_INT < 26) {
            addJob();
        }
    }

    @TargetApi(21)
    private void addJob() {
        try {
            JobInfo.Builder builder = new JobInfo.Builder(0, new ComponentName(getApplicationContext(), KeepAliveJobService.class));
            builder.setRequiredNetworkType(1);
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setMinimumLatency(5000L);
                builder.setOverrideDeadline(10000L);
            } else {
                builder.setPeriodic(5000L);
                builder.setPersisted(true);
            }
            JobScheduler jobScheduler = (JobScheduler) getSystemService("jobscheduler");
            if (jobScheduler != null) {
                jobScheduler.schedule(builder.build());
            }
        } catch (Exception e) {
            String str = TAG;
            RLog.m5688e(str, "addJob exception = " + e);
        }
    }

    @TargetApi(21)
    private void cancelJob() {
        JobScheduler jobScheduler = (JobScheduler) getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(0);
        }
    }

    private void addAlarmer() {
        PendingIntent service = PendingIntent.getService(getApplicationContext(), 0, new Intent(getApplicationContext(), SessionService.class), 134217728);
        AlarmManager alarmManager = (AlarmManager) getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.cancel(service);
            alarmManager.setRepeating(0, System.currentTimeMillis() + 5000, 5000L, service);
        }
    }

    private void cancelAlarmer() {
        PendingIntent service = PendingIntent.getService(getApplicationContext(), 0, new Intent(getApplicationContext(), SessionService.class), 134217728);
        AlarmManager alarmManager = (AlarmManager) getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.cancel(service);
        }
    }

    private void startForegroudCompat() {
        if (Build.VERSION.SDK_INT < 18) {
            startForeground(1, getNotification());
        } else if (Build.VERSION.SDK_INT <= 24) {
            this.assistServiceConnection = new AssistServiceConnection();
            bindService(new Intent(this, AssistService.class), this.assistServiceConnection, 1);
        }
    }

    /* loaded from: classes.dex */
    private class AssistServiceConnection implements ServiceConnection {
        private AssistServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            RLog.m5687i(SessionService.TAG, "AssistService onServiceConnected");
            AssistService service = ((AssistService.LocalBinder) iBinder).getService();
            if (service != null) {
                try {
                    SessionService.this.startForeground(102400, SessionService.this.getNotification());
                    service.startForeground(102400, SessionService.this.getNotification());
                    service.stopForeground(true);
                    service.stopSelf();
                } catch (Exception e) {
                    String str = SessionService.TAG;
                    RLog.m5688e(str, "AssistServiceConnection onServiceConnected exception = " + e);
                }
            }
            SessionService sessionService = SessionService.this;
            sessionService.unbindService(sessionService.assistServiceConnection);
            SessionService.this.assistServiceConnection = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            RLog.m5687i(SessionService.TAG, "AssistService onServiceDisconnected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Notification getNotification() {
        Notification.Builder builder;
        PendingIntent service = PendingIntent.getService(getApplicationContext(), 0, new Intent(getApplicationContext(), SessionService.class), 0);
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(getApplicationContext(), "FakeNotification");
            NotificationChannel notificationChannel = new NotificationChannel("FakeNotification", "FakeNotificationName", 4);
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        } else {
            builder = new Notification.Builder(getApplicationContext());
        }
        builder.setContentIntent(service);
        return builder.build();
    }

    @SuppressLint({"WrongConstant"})
    private void attemptToBootApp() {
        RLog.m5687i(TAG, "attemptToBootApp Start");
        Intent intent = new Intent("com.tencent.imsdk.session.boot");
        Context applicationContext = getApplicationContext();
        intent.setClass(applicationContext, SessionBroadcastReceiver.class);
        intent.putExtra("packageName", applicationContext.getPackageName());
        intent.setFlags(16777248);
        applicationContext.sendBroadcast(intent);
    }
}
