package com.vivo.push.p424g;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.hwangjr.rxbus.Bus;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.vivo.push.PushClientManager;
import com.vivo.push.p419b.OnNotificationClickReceiveCommand;
import com.vivo.push.p420c.C4592y;
import com.vivo.push.p423f.InsideNotificationItem;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: com.vivo.push.g.d */
/* loaded from: classes2.dex */
public class NotifyAdapterUtil {

    /* renamed from: a */
    private static int f19217a = 20000000;

    /* renamed from: b */
    private static NotificationManager f19218b;

    /* renamed from: a */
    public static void m5198a(Context context, List<Bitmap> list, InsideNotificationItem aVar, long j, int i, C4592y.AbstractC4593a aVar2) {
        C4598s.m5122d("NotifyManager", "pushNotification");
        m5196b(context);
        int a = NotifyUtil.m5193a(context).mo5163a(aVar);
        if (!TextUtils.isEmpty(aVar.m5251n()) && list != null && list.size() > 1 && list.get(1) != null) {
            a = 1;
        }
        if (a == 2) {
            m5195b(context, list, aVar, j, i, aVar2);
        } else if (a == 1) {
            m5197a(context, list, aVar, j, aVar2);
        }
    }

    /* renamed from: b */
    private static synchronized void m5196b(Context context) {
        synchronized (NotifyAdapterUtil.class) {
            if (f19218b == null) {
                f19218b = (NotificationManager) context.getSystemService("notification");
            }
            if (Build.VERSION.SDK_INT >= 26 && f19218b != null) {
                NotificationChannel notificationChannel = f19218b.getNotificationChannel(Bus.DEFAULT_IDENTIFIER);
                if (notificationChannel != null) {
                    CharSequence name = notificationChannel.getName();
                    if ("推送通知".equals(name) || "PUSH".equals(name)) {
                        f19218b.deleteNotificationChannel(Bus.DEFAULT_IDENTIFIER);
                    }
                }
                NotificationChannel notificationChannel2 = new NotificationChannel("vivo_push_channel", m5194c(context) ? "推送通知" : "PUSH", 4);
                notificationChannel2.setLightColor(-16711936);
                notificationChannel2.enableVibration(true);
                notificationChannel2.setLockscreenVisibility(1);
                f19218b.createNotificationChannel(notificationChannel2);
            }
        }
    }

    /* renamed from: a */
    private static void m5197a(Context context, List<Bitmap> list, InsideNotificationItem aVar, long j, C4592y.AbstractC4593a aVar2) {
        Notification notification;
        Bitmap bitmap;
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        String r = aVar.m5247r();
        int a = NotifyUtil.m5193a(context).mo5166a();
        int i = context.getApplicationInfo().icon;
        if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder builder = new Notification.Builder(context, "vivo_push_channel");
            if (a > 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("vivo.summaryIconRes", a);
                builder.setExtras(bundle);
            }
            notification = builder.build();
        } else {
            notification = new Notification();
        }
        notification.priority = 2;
        notification.flags = 16;
        notification.tickerText = r;
        int b = NotifyUtil.m5193a(context).mo5160b();
        if (b <= 0) {
            b = i;
        }
        notification.icon = b;
        RemoteViews remoteViews = new RemoteViews(packageName, NotifyUtil.m5191b(context).mo5159a());
        remoteViews.setTextViewText(resources.getIdentifier("notify_title", "id", packageName), r);
        remoteViews.setTextColor(resources.getIdentifier("notify_title", "id", packageName), NotifyUtil.m5191b(context).mo5157b());
        remoteViews.setTextViewText(resources.getIdentifier("notify_msg", "id", packageName), aVar.m5255j());
        if (aVar.m5250o()) {
            remoteViews.setTextViewText(resources.getIdentifier("notify_when", "id", packageName), new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date()));
            remoteViews.setViewVisibility(resources.getIdentifier("notify_when", "id", packageName), 0);
        } else {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_when", "id", packageName), 8);
        }
        int c = NotifyUtil.m5191b(context).mo5156c();
        remoteViews.setViewVisibility(c, 0);
        if (list == null || list.isEmpty() || (bitmap = list.get(0)) == null) {
            if (a <= 0) {
                a = i;
            }
            remoteViews.setImageViewResource(c, a);
        } else {
            remoteViews.setImageViewBitmap(c, bitmap);
        }
        Bitmap bitmap2 = null;
        if (list != null && list.size() > 1) {
            bitmap2 = list.get(1);
        }
        if (bitmap2 == null) {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_cover", "id", packageName), 8);
        } else if (!TextUtils.isEmpty(aVar.m5251n())) {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_content", "id", packageName), 8);
            remoteViews.setViewVisibility(resources.getIdentifier("notify_cover", "id", packageName), 8);
            remoteViews.setViewVisibility(resources.getIdentifier("notify_pure_cover", "id", packageName), 0);
            remoteViews.setImageViewBitmap(resources.getIdentifier("notify_pure_cover", "id", packageName), bitmap2);
        } else {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_cover", "id", packageName), 0);
            remoteViews.setImageViewBitmap(resources.getIdentifier("notify_cover", "id", packageName), bitmap2);
        }
        notification.contentView = remoteViews;
        if (Build.VERSION.SDK_INT >= 16 && TextUtils.isEmpty(aVar.m5251n())) {
            notification.bigContentView = remoteViews;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService(ImCustomMessage.Call_Type_Audio);
        int ringerMode = audioManager.getRingerMode();
        int vibrateSetting = audioManager.getVibrateSetting(0);
        C4598s.m5122d("NotifyManager", "ringMode=" + ringerMode + " callVibrateSetting=" + vibrateSetting);
        switch (aVar.m5252m()) {
            case 2:
                if (ringerMode == 2) {
                    notification.defaults = 1;
                    break;
                }
                break;
            case 3:
                if (vibrateSetting == 1) {
                    notification.defaults = 2;
                    notification.vibrate = new long[]{0, 100, 200, 300};
                    break;
                }
                break;
            case 4:
                if (ringerMode == 2) {
                    notification.defaults = 1;
                }
                if (vibrateSetting == 1) {
                    notification.defaults |= 2;
                    notification.vibrate = new long[]{0, 100, 200, 300};
                    break;
                }
                break;
        }
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        intent.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
        intent.putExtra("command_type", "reflect_receiver");
        try {
            intent.putExtra("security_avoid_pull", AESParseManager.m5188a(context).m5187a("com.vivo.pushservice"));
        } catch (Exception e) {
            C4598s.m5133a("NotifyManager", "pushNotificationByCustom encrypt ：" + e.getMessage());
        }
        new OnNotificationClickReceiveCommand(packageName, j, aVar).m5066b(intent);
        notification.contentIntent = PendingIntent.getService(context, (int) SystemClock.uptimeMillis(), intent, 268435456);
        if (f19218b != null) {
            int h = PushClientManager.m5098a().m5079h();
            try {
                if (h == 0) {
                    f19218b.notify(f19217a, notification);
                    if (aVar2 != null) {
                        aVar2.mo5329a();
                    }
                } else if (h == 1) {
                    f19218b.notify((int) j, notification);
                    if (aVar2 != null) {
                        aVar2.mo5329a();
                    }
                } else {
                    C4598s.m5133a("NotifyManager", "unknow notify style ".concat(String.valueOf(h)));
                }
            } catch (Exception e2) {
                C4598s.m5131a("NotifyManager", e2);
                if (aVar2 != null) {
                    aVar2.mo5328b();
                }
            }
        }
    }

    /* renamed from: b */
    private static void m5195b(Context context, List<Bitmap> list, InsideNotificationItem aVar, long j, int i, C4592y.AbstractC4593a aVar2) {
        Bitmap bitmap;
        Notification.Builder builder;
        int i2;
        Bitmap decodeResource;
        String packageName = context.getPackageName();
        String r = aVar.m5247r();
        String j2 = aVar.m5255j();
        int i3 = context.getApplicationInfo().icon;
        boolean o = aVar.m5250o();
        AudioManager audioManager = (AudioManager) context.getSystemService(ImCustomMessage.Call_Type_Audio);
        int a = NotifyUtil.m5193a(context).mo5166a();
        Bitmap bitmap2 = null;
        if (list == null || list.isEmpty()) {
            bitmap = null;
        } else {
            bitmap = list.get(0);
            if (!(bitmap == null || a <= 0 || (decodeResource = BitmapFactory.decodeResource(context.getResources(), a)) == null)) {
                int width = decodeResource.getWidth();
                int height = decodeResource.getHeight();
                decodeResource.recycle();
                bitmap = BitmapUtil.m5172a(bitmap, width, height);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(context, "vivo_push_channel");
            if (a > 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("vivo.summaryIconRes", a);
                builder.setExtras(bundle);
            }
            if (bitmap != null) {
                builder.setLargeIcon(bitmap);
            }
        } else {
            builder = new Notification.Builder(context);
            if (bitmap != null) {
                builder.setLargeIcon(bitmap);
            } else if (Build.VERSION.SDK_INT <= 22) {
                builder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), i3));
            }
        }
        int b = NotifyUtil.m5193a(context).mo5160b();
        if (b <= 0) {
            b = i3;
        }
        builder.setSmallIcon(b);
        if (aVar.m5241x() != 1) {
            builder.setContentTitle(r);
        }
        builder.setPriority(2);
        builder.setContentText(j2);
        builder.setWhen(o ? System.currentTimeMillis() : 0L);
        builder.setShowWhen(o);
        builder.setTicker(r);
        int ringerMode = audioManager.getRingerMode();
        switch (aVar.m5252m()) {
            case 2:
                if (ringerMode == 2) {
                    builder.setDefaults(1);
                    break;
                }
                break;
            case 3:
                if (ringerMode == 2) {
                    builder.setDefaults(2);
                    builder.setVibrate(new long[]{0, 100, 200, 300});
                    break;
                }
                break;
            case 4:
                if (ringerMode != 2) {
                    if (ringerMode == 1) {
                        builder.setDefaults(2);
                        builder.setVibrate(new long[]{0, 100, 200, 300});
                        break;
                    }
                } else {
                    builder.setDefaults(3);
                    builder.setVibrate(new long[]{0, 100, 200, 300});
                    break;
                }
                break;
        }
        if (list == null || list.size() <= 1) {
            i2 = i;
        } else {
            bitmap2 = list.get(1);
            i2 = i;
        }
        if (!(i2 == 1 || bitmap2 == null)) {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.setBigContentTitle(r);
            bigPictureStyle.setSummaryText(j2);
            bigPictureStyle.bigPicture(bitmap2);
            builder.setStyle(bigPictureStyle);
        }
        builder.setAutoCancel(true);
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        intent.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
        intent.putExtra("command_type", "reflect_receiver");
        try {
            intent.putExtra("security_avoid_pull", AESParseManager.m5188a(context).m5187a("com.vivo.pushservice"));
        } catch (Exception e) {
            C4598s.m5133a("NotifyManager", "pushNotificationBySystem encrypt ：" + e.getMessage());
        }
        new OnNotificationClickReceiveCommand(packageName, j, aVar).m5066b(intent);
        builder.setContentIntent(PendingIntent.getService(context, (int) SystemClock.uptimeMillis(), intent, 268435456));
        Notification build = builder.build();
        int h = PushClientManager.m5098a().m5079h();
        NotificationManager notificationManager = f19218b;
        if (notificationManager != null) {
            try {
                if (h == 0) {
                    notificationManager.notify(f19217a, build);
                    if (aVar2 != null) {
                        aVar2.mo5329a();
                    }
                } else if (h == 1) {
                    notificationManager.notify((int) j, build);
                    if (aVar2 != null) {
                        aVar2.mo5329a();
                    }
                } else {
                    C4598s.m5133a("NotifyManager", "unknow notify style ".concat(String.valueOf(h)));
                }
            } catch (Exception e2) {
                C4598s.m5131a("NotifyManager", e2);
                if (aVar2 != null) {
                    aVar2.mo5328b();
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m5199a(Context context, long j) {
        int h = PushClientManager.m5098a().m5079h();
        if (h == 0) {
            long b = SharePreferenceManager.m5224b().m5174b("com.vivo.push.notify_key", -1L);
            if (b == j) {
                C4598s.m5122d("NotifyManager", "undo showed message ".concat(String.valueOf(j)));
                C4598s.m5134a(context, "回收已展示的通知： ".concat(String.valueOf(j)));
                return m5200a(context, f19217a);
            }
            C4598s.m5122d("NotifyManager", "current showing message id " + b + " not match " + j);
            C4598s.m5134a(context, "与已展示的通知" + b + "与待回收的通知" + j + "不匹配");
            return false;
        } else if (h == 1) {
            return m5200a(context, (int) j);
        } else {
            C4598s.m5133a("NotifyManager", "unknow cancle notify style ".concat(String.valueOf(h)));
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m5200a(Context context, int i) {
        m5196b(context);
        NotificationManager notificationManager = f19218b;
        if (notificationManager == null) {
            return false;
        }
        notificationManager.cancel(i);
        return true;
    }

    /* renamed from: a */
    public static void m5201a(Context context) {
        m5200a(context, f19217a);
    }

    /* renamed from: c */
    private static boolean m5194c(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage().endsWith("zh");
    }
}
