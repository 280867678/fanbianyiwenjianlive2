package cn.jpush.android.p166y;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import java.util.Locale;

/* renamed from: cn.jpush.android.y.a */
/* loaded from: classes.dex */
public class C1523a {

    /* renamed from: cn.jpush.android.y.a$a */
    /* loaded from: classes.dex */
    public static class C1524a {

        /* renamed from: a */
        public String f7311a;

        /* renamed from: b */
        public CharSequence f7312b;

        /* renamed from: c */
        public int f7313c;

        /* renamed from: d */
        public int f7314d;

        /* renamed from: e */
        public int f7315e;

        /* renamed from: f */
        public String f7316f;

        /* renamed from: g */
        public Uri f7317g;

        /* renamed from: h */
        public boolean f7318h;

        public C1524a(String str, CharSequence charSequence, int i, int i2, String str2) {
            this.f7311a = str;
            this.f7312b = charSequence;
            this.f7313c = i;
            this.f7315e = i2;
            this.f7316f = str2;
        }
    }

    /* renamed from: a */
    private static int m17624a(int i) {
        switch (i) {
            case -2:
                return 1;
            case -1:
                return 2;
            case 0:
            default:
                return 3;
            case 1:
            case 2:
                return 4;
        }
    }

    /* renamed from: a */
    private static NotificationChannel m17617a(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 26 && !TextUtils.isEmpty(str)) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
                if (notificationChannel != null) {
                    Logger.m18397dd("ChannelHelper", "channel has created: " + str);
                    return notificationChannel;
                }
                Logger.m18397dd("ChannelHelper", "not found channed id from user set,will use sdk default channel ID");
            }
        } catch (Throwable th) {
            Logger.m18396e("ChannelHelper", "config channelID error,will use sdk default channel ID:" + th);
        }
        return null;
    }

    /* renamed from: a */
    private static String m17622a(Context context, int i) {
        String str;
        String str2;
        String str3;
        switch (i) {
            case -2:
                str = "MIN";
                break;
            case -1:
                str = "LOW";
                break;
            case 0:
            default:
                str = "DEFAULT";
                break;
            case 1:
            case 2:
                str = "HIGH";
                break;
        }
        String str4 = "";
        try {
            String str5 = "jg_channel_name_p_" + str.toLowerCase();
            int identifier = context.getResources().getIdentifier(str5, "string", context.getPackageName());
            if (identifier != 0) {
                str4 = context.getResources().getString(identifier);
                str2 = "ChannelHelper";
                str3 = "found " + str4 + " from resource by name:" + str5;
            } else {
                str2 = "ChannelHelper";
                str3 = "not found string value from resource by name:" + str5;
            }
            Logger.m18397dd(str2, str3);
        } catch (Throwable th) {
            Logger.m18387ww("ChannelHelper", "get resource channel ID failed:" + th.getMessage());
        }
        if (!TextUtils.isEmpty(str4)) {
            return str4;
        }
        boolean z = true;
        try {
            z = Locale.getDefault().getLanguage().contains("zh");
        } catch (Throwable th2) {
            Logger.m18387ww("ChannelHelper", "get language failed:" + th2.getMessage());
        }
        switch (i) {
            case -2:
            case -1:
                return z ? "不重要" : "LOW";
            case 0:
            default:
                return z ? "普通" : "NORMAL";
            case 1:
            case 2:
                return z ? "重要" : "HIGH";
        }
    }

    /* renamed from: a */
    private static String m17621a(Context context, int i, int i2) {
        int a = m17624a(i);
        String str = "JPush_" + a + "_" + i2;
        String a2 = m17622a(context, i);
        Logger.m18398d("ChannelHelper", "channelId:" + str + ",channelName:" + a2);
        return m17616a(context, str, a2, a, i2, null) ? str : "";
    }

    /* renamed from: a */
    private static String m17615a(C1524a aVar) {
        String str = "JPush_" + aVar.f7314d + "_" + aVar.f7315e;
        if (aVar.f7317g == null) {
            return str;
        }
        return str + "_" + aVar.f7316f;
    }

    /* renamed from: a */
    public static void m17623a(Context context) {
        m17621a(context, -1, 0);
        m17621a(context, 0, 7);
    }

    /* renamed from: a */
    public static void m17620a(Context context, Notification.Builder builder, String str, CharSequence charSequence, int i, int i2, String str2) {
        C1524a aVar = new C1524a(str, charSequence, i, i2, str2);
        m17618a(context, aVar);
        C1526c.m17597a(context, builder, aVar);
    }

    /* renamed from: a */
    public static void m17619a(Context context, Notification notification, String str, CharSequence charSequence, int i, int i2, String str2) {
        C1524a aVar = new C1524a(str, charSequence, i, i2, str2);
        m17618a(context, aVar);
        C1526c.m17603a(notification, aVar);
    }

    /* renamed from: a */
    public static void m17618a(Context context, C1524a aVar) {
        NotificationChannel a;
        NotificationChannel a2;
        if (C1526c.m17568c(context)) {
            Logger.m18398d("ChannelHelper", "in silence push time,change defaults to 0");
            aVar.f7311a = "";
            aVar.f7315e = 0;
            aVar.f7316f = null;
        } else if (Build.VERSION.SDK_INT >= 26 && (a2 = m17617a(context, aVar.f7311a)) != null) {
            aVar.f7311a = a2.getId();
            aVar.f7312b = a2.getName();
            aVar.f7314d = a2.getImportance();
            aVar.f7313c = m17614b(aVar.f7314d);
            aVar.f7317g = a2.getSound();
            if (aVar.f7317g != null) {
                aVar.f7316f = aVar.f7317g.getPath();
            }
            aVar.f7318h = true;
            return;
        }
        if (aVar.f7313c == -2 || aVar.f7313c == -1) {
            aVar.f7315e = 0;
            aVar.f7316f = null;
        } else if (aVar.f7313c >= 0 && aVar.f7315e == 0 && TextUtils.isEmpty(aVar.f7316f)) {
            aVar.f7313c = -1;
        }
        aVar.f7315e &= 7;
        if (aVar.f7313c == 2) {
            aVar.f7313c = 1;
        }
        aVar.f7314d = m17624a(aVar.f7313c);
        aVar.f7313c = m17614b(aVar.f7314d);
        aVar.f7317g = C1526c.m17588a(context, aVar.f7316f);
        if (aVar.f7317g != null) {
            aVar.f7315e &= -2;
        } else {
            aVar.f7316f = null;
        }
        if (TextUtils.isEmpty(aVar.f7311a)) {
            aVar.f7311a = m17615a(aVar);
            if (Build.VERSION.SDK_INT >= 26 && (a = m17617a(context, aVar.f7311a)) != null) {
                aVar.f7311a = a.getId();
                aVar.f7312b = a.getName();
                aVar.f7318h = true;
                return;
            }
        }
        if (TextUtils.isEmpty(aVar.f7312b)) {
            aVar.f7312b = (!"KG_channel_normal".equals(aVar.f7311a) || !"com.tencent.karaoke".equals(context.getPackageName())) ? m17622a(context, aVar.f7313c) : "普通_K歌";
        }
        Logger.m18398d("ChannelHelper", "create channelId:" + aVar.f7311a + ",channelName:" + ((Object) aVar.f7312b) + " soundUri:" + aVar.f7317g);
        aVar.f7318h = m17616a(context, aVar.f7311a, aVar.f7312b, aVar.f7314d, aVar.f7315e, aVar.f7317g);
    }

    /* renamed from: a */
    private static boolean m17616a(Context context, String str, CharSequence charSequence, int i, int i2, Uri uri) {
        if (Build.VERSION.SDK_INT < 26 || context.getApplicationInfo().targetSdkVersion < 26) {
            Logger.m18398d("ChannelHelper", "sdkversion < 26, no need use notificationChannel!");
            return false;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                Logger.m18394ee("ChannelHelper", "NotificationManager is null!");
                return false;
            }
            Logger.m18397dd("ChannelHelper", "prepare NotificationChannel, channelId=" + str + "");
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
            if (notificationChannel != null) {
                notificationChannel.setName(charSequence);
                notificationManager.createNotificationChannel(notificationChannel);
                return true;
            }
            NotificationChannel notificationChannel2 = new NotificationChannel(str, charSequence, i);
            if (Build.VERSION.SDK_INT < 28 || notificationManager.getNotificationChannelGroup("JIGUANG_CHANNEL_GROUP") == null) {
                notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("JIGUANG_CHANNEL_GROUP", C1320a.m18659b(context)));
            }
            notificationChannel2.setGroup("JIGUANG_CHANNEL_GROUP");
            notificationChannel2.enableLights((i2 & 4) != 0);
            notificationChannel2.enableVibration((i2 & 2) != 0);
            if (uri != null) {
                notificationChannel2.setSound(uri, null);
            } else {
                if (!((i2 & 1) != 0)) {
                    notificationChannel2.setSound(null, null);
                }
            }
            notificationManager.createNotificationChannel(notificationChannel2);
            return true;
        } catch (Throwable th) {
            Logger.m18394ee("ChannelHelper", "new NotificationChannel fail:" + th);
            return false;
        }
    }

    /* renamed from: b */
    private static int m17614b(int i) {
        switch (i) {
            case 1:
                return -2;
            case 2:
                return -1;
            case 3:
            default:
                return 0;
            case 4:
            case 5:
                return 1;
        }
    }
}
