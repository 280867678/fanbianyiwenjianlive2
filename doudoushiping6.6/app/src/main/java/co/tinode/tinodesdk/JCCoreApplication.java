package co.tinode.tinodesdk;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.p019v4.content.LocalBroadcastManager;
import android.util.Log;
import co.tinode.tinodesdk.basic.network.NetBroadcastReceiver;
import java.io.IOException;
import p477jc.dtoast.ToastUtil;

/* loaded from: classes2.dex */
public class JCCoreApplication extends Application {
    private static final int MIN_DELAY_TIME = 600;
    private static final String TAG = "co.tinode.tinodesdk.JCCoreApplication";
    public static Context context;
    private static long lastClickTime;
    private static NetBroadcastReceiver netBroadcastReceiver;
    private static Application sContext;
    private static Tinode sTinodeCache;
    private static String toastText;
    private static Handler handler = new Handler(Looper.getMainLooper()) { // from class: co.tinode.tinodesdk.JCCoreApplication.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 99) {
                ToastUtil.show(JCCoreApplication.sContext, JCCoreApplication.toastText);
            } else if (message.what == 88) {
                JCDialogUtil.showBanDialog(JCCoreApplication.context);
            }
        }
    };
    private static String sAppVersion = null;

    public static Context getAppContext() {
        return sContext;
    }

    public static String getAppVersion() {
        return sAppVersion;
    }

    public static void jcInitApplication(Application application) {
        if (application != null) {
            sContext = application;
            initJc();
        }
    }

    public static boolean isFastClick() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastClickTime < 600) {
            return true;
        }
        lastClickTime = currentTimeMillis;
        return false;
    }

    public static void showJcToast(String str) {
        if (!JCCoreHttpInterface.isNull(str)) {
            Handler handler2 = handler;
            if (handler2 == null) {
                ToastUtil.show(sContext, str);
                return;
            }
            toastText = str;
            if (!handler2.hasMessages(99)) {
                handler.sendEmptyMessage(99);
            }
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        sContext = this;
        initJc();
    }

    public static void initJc() {
        Application application = sContext;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: co.tinode.tinodesdk.JCCoreApplication.2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    if (!Cache.getTinode().isAuthenticated() && !Cache.getTinode().isReconnecting()) {
                        try {
                            Cache.getTinode().reconnectNow();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    JCCoreApplication.listenerNetwork();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    JCCoreInterface.getInstance().cleanNotification();
                }
            });
            SPUtils.getInstance(sContext, "JCCore");
            try {
                sAppVersion = sContext.getPackageManager().getPackageInfo(sContext.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("TindroidApp", "Failed to retrieve app version");
            }
            LocalBroadcastManager.getInstance(sContext).registerReceiver(new BroadcastReceiver() { // from class: co.tinode.tinodesdk.JCCoreApplication.3
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String stringExtra = intent.getStringExtra("token");
                    if (stringExtra != null && !stringExtra.equals("")) {
                        JCCoreApplication.sTinodeCache.setDeviceToken(stringExtra);
                    }
                }
            }, new IntentFilter("FCM_REFRESH_TOKEN"));
            createNotificationChannel();
            listenerNetwork();
        }
    }

    public static void retainTinodeCache(Tinode tinode) {
        sTinodeCache = tinode;
    }

    private static void createNotificationChannel() {
        if (sContext != null && Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("new_message", "New mesage", 3);
            notificationChannel.setDescription("New message was received");
            NotificationManager notificationManager = (NotificationManager) sContext.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
    }

    public static void listenerNetwork() {
        if (sContext != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                netBroadcastReceiver = new NetBroadcastReceiver();
                netBroadcastReceiver.setsContext(sContext);
                sContext.registerReceiver(netBroadcastReceiver, intentFilter);
                return;
            }
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            netBroadcastReceiver = new NetBroadcastReceiver();
            netBroadcastReceiver.setsContext(sContext);
            sContext.registerReceiver(netBroadcastReceiver, intentFilter2);
        }
    }

    public static void setCurrentContext(Context context2) {
        context = context2;
    }

    public Context getCurrentContext() {
        return context;
    }

    public static void showJcBanDialog() {
        Handler handler2 = handler;
        if (handler2 != null && !handler2.hasMessages(88)) {
            handler.sendEmptyMessage(88);
        }
    }
}
