package com.one.cucumber.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.app.NotificationManagerCompat;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.one.cucumber.C8607R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.utils.aj */
/* loaded from: classes4.dex */
public class C10629aj {

    /* renamed from: a */
    private static final String f36120a = "NotifyHelper";

    /* renamed from: a */
    public static void m36604a(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 26 && !m36605a(context, str)) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, 3);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            notificationChannel.setSound(null, null);
            ((NotificationManager) context.getSystemService(TransferService.f7606c)).createNotificationChannel(notificationChannel);
        }
    }

    /* renamed from: a */
    public static NotificationCompat.Builder m36603a(Context context, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (TextUtils.isEmpty(str)) {
                throw new NullPointerException("channelId == null，android 版本高于8.0的设备必须创建频道ID才可以开启通知！");
            } else if (!m36605a(context, str)) {
                throw new RuntimeException("没有创建该通知频道：channelId = " + str + "，请创建后再调用该方法，建议创建方式：NotifyHelper#createNotificationChannel");
            }
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, str);
        builder.setContentTitle(str2).setContentText(str3).setSmallIcon(C8607R.mipmap.ic_launcher).setVibrate(null).setVibrate(new long[]{0}).setSound(null).setLights(0, 0, 0).setPriority(-1);
        return builder;
    }

    /* renamed from: a */
    public static boolean m36605a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((NotificationManager) context.getSystemService(TransferService.f7606c)).getNotificationChannel(str) != null;
        }
        C10624ag.m36655c(f36120a, "hasNotifyChannel: 该设备低于Android8.0，不需要通知频道");
        return true;
    }

    /* renamed from: a */
    public static List<String> m36606a(Context context) {
        List<NotificationChannel> notificationChannels;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 26 && (notificationChannels = ((NotificationManager) context.getSystemService(TransferService.f7606c)).getNotificationChannels()) != null && notificationChannels.size() > 0) {
            for (int i = 0; i < notificationChannels.size(); i++) {
                arrayList.add(notificationChannels.get(i).getName().toString());
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m36602b(Context context) {
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }
}
