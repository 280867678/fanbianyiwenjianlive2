package com.huawei.hms.support.api.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.push.BundleUtil;
import com.huawei.hms.push.NotificationUtil;
import com.huawei.hms.push.SelfShow;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.Objects;

/* loaded from: classes.dex */
public class HmsMsgService extends Service {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m8006c(Context context, Bundle bundle) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.android.push.intent.RECEIVE");
            intent.putExtra("msg_data", BundleUtil.m8169c(bundle, "msg_data"));
            intent.putExtra("device_token", BundleUtil.m8169c(bundle, "device_token"));
            intent.putExtra("msgIdStr", BundleUtil.m8170b(bundle, "msgIdStr"));
            intent.setFlags(32);
            intent.setPackage(BundleUtil.m8170b(bundle, "push_package"));
            context.sendBroadcast(intent, context.getPackageName() + ".permission.PROCESS_PUSH_MSG");
            HMSLog.m7977b("HmsMsgService", "send broadcast passby done");
        } catch (SecurityException unused) {
            HMSLog.m7977b("HmsMsgService", "send broadcast SecurityException");
        } catch (Exception unused2) {
            HMSLog.m7977b("HmsMsgService", "send broadcast Exception");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m8005d(Context context, Bundle bundle) {
        if (!NotificationUtil.m8071a(context)) {
            HMSLog.m7977b("HmsMsgService", context.getPackageName() + " disable display notification.");
        }
        Intent intent = new Intent();
        intent.setAction("com.huawei.push.msg.NOTIFY_MSG");
        intent.putExtra("selfshow_info", BundleUtil.m8169c(bundle, "selfshow_info"));
        intent.putExtra("selfshow_token", BundleUtil.m8169c(bundle, "selfshow_token"));
        intent.setPackage(BundleUtil.m8170b(bundle, "push_package"));
        SelfShow.m8162a(context, intent);
        HMSLog.m7977b("HmsMsgService", "invokeSelfShow done");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.m7977b("HmsMsgService", "onBind");
        Messenger messenger = new Messenger(new HandlerC3446a(this));
        stopService(intent);
        return messenger.getBinder();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        HMSLog.m7977b("HmsMsgService", "Enter onStartCommand.");
        if (Build.VERSION.SDK_INT < 26) {
            return 2;
        }
        NotificationChannel notificationChannel = new NotificationChannel("HwPushChannelID", "pushKit", 3);
        notificationChannel.enableVibration(false);
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Notification.Builder builder = new Notification.Builder(this, "HwPushChannelID");
        builder.setAutoCancel(true);
        startForeground(1, builder.build());
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
    }

    /* renamed from: com.huawei.hms.support.api.push.service.HmsMsgService$a */
    /* loaded from: classes.dex */
    static class HandlerC3446a extends Handler {

        /* renamed from: a */
        private Context f16269a;

        HandlerC3446a(Context context) {
            this.f16269a = context;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            if (Build.VERSION.SDK_INT >= 21) {
                if (Objects.equals(this.f16269a.getApplicationContext().getPackageManager().getNameForUid(message.sendingUid), HMSPackageManager.m8279a(this.f16269a).m8277b()) && data != null) {
                    if (HMSPackageManager.m8279a(this.f16269a).m8281a() != PackageManagerHelper.EnumC3418a.ENABLED) {
                        HMSLog.m7977b("HmsMsgService", "service not start by hms");
                    } else {
                        HMSLog.m7977b("HmsMsgService", "chose push type");
                        if (Objects.equals(BundleUtil.m8171a(data, "push_action"), "com.huawei.push.msg.NOTIFY_MSG")) {
                            if (ResourceLoaderUtil.m8242a() == null) {
                                ResourceLoaderUtil.m8241a(this.f16269a.getApplicationContext());
                            }
                            HMSLog.m7977b("HmsMsgService", "invokeSelfShow");
                            HmsMsgService.m8005d(this.f16269a, data);
                        } else if (Objects.equals(BundleUtil.m8171a(data, "push_action"), "com.huawei.push.msg.PASSBY_MSG")) {
                            HMSLog.m7977b("HmsMsgService", "sendBroadcastToHms");
                            HmsMsgService.m8006c(this.f16269a, data);
                        }
                    }
                }
                super.handleMessage(message);
            }
        }
    }
}
