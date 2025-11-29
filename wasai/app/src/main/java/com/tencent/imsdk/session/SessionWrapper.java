package com.tencent.imsdk.session;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.manager.NativeManager;
import com.tencent.imsdk.session.IBaseService;
import com.tencent.imsdk.session.IWrapperCallback;
import com.tencent.imsdk.session.NetConnectInfoCenter;
import com.tencent.imsdk.session.remote.SessionService;
import com.zhihu.matisse.filter.Filter;
import java.util.List;

/* loaded from: classes.dex */
public class SessionWrapper implements ServiceConnection {
    private static final String TAG = "SessionWrapper";
    private IBaseService baseService;
    private IConnectionListener connectionListener;
    private Context context;
    private IBinder.DeathRecipient mDeathRecipient;
    private IUserStatusListener userStatusListener;
    private IWrapperCallback wrapperCallback;

    private SessionWrapper() {
        this.wrapperCallback = new IWrapperCallback.Stub() { // from class: com.tencent.imsdk.session.SessionWrapper.3
            @Override // com.tencent.imsdk.session.IWrapperCallback
            public void onLog(int i, String str, String str2) throws RemoteException {
                switch (i) {
                    case 2:
                        QLog.m5691v(str, str2);
                        return;
                    case 3:
                        QLog.m5694d(str, str2);
                        return;
                    case 4:
                        QLog.m5692i(str, str2);
                        return;
                    case 5:
                        QLog.m5690w(str, str2);
                        return;
                    case 6:
                        QLog.m5693e(str, str2);
                        return;
                    default:
                        String str3 = SessionWrapper.TAG;
                        QLog.m5693e(str3, "onLog Unkown log level for tag:" + str + " msg:" + str2);
                        return;
                }
            }
        };
        this.mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.tencent.imsdk.session.SessionWrapper.4
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                if (SessionWrapper.this.baseService != null) {
                    SessionWrapper.this.baseService.asBinder().unlinkToDeath(SessionWrapper.this.mDeathRecipient, 0);
                    SessionWrapper.this.baseService = null;
                    SessionWrapper.this.attemptToBindService();
                }
            }
        };
    }

    /* loaded from: classes.dex */
    private static class Holder {
        static SessionWrapper instance = new SessionWrapper();

        private Holder() {
        }
    }

    public static SessionWrapper getInstance() {
        return Holder.instance;
    }

    public boolean init(Context context) {
        if (context == null) {
            return false;
        }
        this.context = context.getApplicationContext();
        NetConnectInfoCenter.getInstance().init(context.getApplicationContext());
        NetConnectInfoCenter.getInstance().setEventListener(new NetConnectInfoCenter.EventListener() { // from class: com.tencent.imsdk.session.SessionWrapper.1
            @Override // com.tencent.imsdk.session.NetConnectInfoCenter.EventListener
            public void onTimeChanged() {
            }

            @Override // com.tencent.imsdk.session.NetConnectInfoCenter.EventListener
            public void onNetworkChanged(boolean z) {
                NativeManager.nativeOnNetworkChanged(z);
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        context.getApplicationContext().registerReceiver(NetConnectInfoCenter.getInstance(), intentFilter);
        String str = TAG;
        QLog.m5692i(str, "bind service=============" + System.currentTimeMillis());
        attemptToBindService();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.imsdk.session.SessionWrapper$2] */
    public void attemptToBindService() {
        new Thread() { // from class: com.tencent.imsdk.session.SessionWrapper.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                int i = 0;
                while (i < 5) {
                    String str = SessionWrapper.TAG;
                    QLog.m5692i(str, "try to bind service, main: " + SessionWrapper.this.context.getPackageName());
                    i++;
                    boolean bindService = SessionWrapper.this.context.bindService(new Intent(SessionWrapper.this.context, SessionService.class), SessionWrapper.this, 1);
                    try {
                        sleep(500L);
                        continue;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        continue;
                    }
                    if (bindService) {
                        return;
                    }
                }
            }
        }.start();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.baseService = IBaseService.Stub.asInterface(iBinder);
        String str = TAG;
        QLog.m5692i(str, "onServiceConnected, service name: " + componentName + " baseService " + this.baseService);
        IBaseService iBaseService = this.baseService;
        if (iBaseService != null) {
            try {
                iBaseService.init(this.wrapperCallback);
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (Throwable th) {
                QLog.writeException(TAG, "onServiceConnected, throwable: \n", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        String str = TAG;
        QLog.m5692i(str, "onServiceDisconnected, service name: " + componentName);
    }

    public boolean uninit() {
        this.context.getApplicationContext().unregisterReceiver(NetConnectInfoCenter.getInstance());
        return true;
    }

    public void setUserStatusListener(IUserStatusListener iUserStatusListener) {
        this.userStatusListener = iUserStatusListener;
    }

    public IUserStatusListener getUserStatusListener() {
        return this.userStatusListener;
    }

    public void setConnectionListener(IConnectionListener iConnectionListener) {
        this.connectionListener = iConnectionListener;
    }

    public IConnectionListener getConnectionListener() {
        return this.connectionListener;
    }

    public static boolean isServiceRunning(Class<?> cls, Context context) {
        for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) context.getSystemService("activity")).getRunningServices(Filter.MAX)) {
            String str = TAG;
            QLog.m5692i(str, "target package: " + context.getPackageName() + ", class: " + cls.getName());
            if (context.getPackageName().equals(runningServiceInfo.service.getPackageName()) && cls.getName().equals(runningServiceInfo.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMainProcess(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String packageName = context.getPackageName();
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            QLog.m5692i(TAG, "isMainProcess get getRunningAppProcesses null");
            List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Filter.MAX);
            if (runningServices == null) {
                QLog.m5692i(TAG, "isMainProcess get getRunningServices null");
                return false;
            }
            for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                if (runningServiceInfo.pid == myPid && packageName.equals(runningServiceInfo.service.getPackageName())) {
                    return true;
                }
            }
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid && packageName.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }
}
