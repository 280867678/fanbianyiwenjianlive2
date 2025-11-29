package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* compiled from: CommFun.java */
/* renamed from: com.huawei.hms.push.t */
/* loaded from: classes.dex */
public class C3432t {
    /* renamed from: a */
    public static String m8082a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7977b("PushSelfShowLog", "get the app name of package:" + str + " failed.");
            return null;
        }
    }

    /* renamed from: b */
    public static Intent m8078b(Context context, String str) {
        try {
            return context.getPackageManager().getLaunchIntentForPackage(str);
        } catch (Exception unused) {
            HMSLog.m7976c("PushSelfShowLog", str + "not have launch activity");
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m8077c(Context context, String str) {
        if (context == null || str == null || "".equals(str)) {
            return false;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(str, 8192) == null) {
                return false;
            }
            HMSLog.m7979a("PushSelfShowLog", str + " is installed");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static Boolean m8081a(Context context, String str, Intent intent) {
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
                int size = queryIntentActivities.size();
                for (int i = 0; i < size; i++) {
                    if (queryIntentActivities.get(i).activityInfo != null && str.equals(queryIntentActivities.get(i).activityInfo.applicationInfo.packageName)) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            HMSLog.m7978a("PushSelfShowLog", e.toString(), e);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m8087a() {
        return Build.VERSION.SDK_INT >= 11;
    }

    /* renamed from: a */
    public static long m8080a(String str) {
        if (str == null) {
            str = "";
        }
        try {
            Date date = new Date();
            int hours = (date.getHours() * 2) + (date.getMinutes() / 30);
            String concat = str.concat(str);
            HMSLog.m7977b("PushSelfShowLog", "startIndex is " + hours + ",ap is:" + concat + ",length is:" + concat.length());
            int length = concat.length();
            for (int i = hours; i < length; i++) {
                if (concat.charAt(i) != '0') {
                    long minutes = JConstants.MIN * (((i - hours) * 30) - (date.getMinutes() % 30));
                    HMSLog.m7979a("PushSelfShowLog", "startIndex is:" + hours + " i is:" + i + " delay:" + minutes);
                    if (minutes >= 0) {
                        return minutes;
                    }
                    return 0L;
                }
            }
        } catch (Exception e) {
            HMSLog.m7978a("PushSelfShowLog", "error ", e);
        }
        return 0L;
    }

    @SuppressLint({"TrulyRandom"})
    /* renamed from: a */
    public static void m8083a(Context context, Intent intent, long j) {
        try {
            HMSLog.m7979a("PushSelfShowLog", "enter setAPDelayAlarm(intent:" + intent.toURI() + " interval:" + j + "ms, context:" + context);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.set(0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(context, new SecureRandom().nextInt(), intent, 0));
            }
        } catch (Exception e) {
            HMSLog.m7976c("PushSelfShowLog", "set DelayAlarm error" + e.toString());
        }
    }

    /* renamed from: a */
    public static boolean m8086a(Context context) {
        return "com.huawei.hwid".equals(context.getPackageName());
    }

    /* renamed from: a */
    public static boolean m8084a(Context context, Intent intent) {
        if (context == null) {
            HMSLog.m7977b("PushSelfShowLog", "context is null");
            return false;
        } else if (intent == null) {
            HMSLog.m7977b("PushSelfShowLog", "intent is null");
            return false;
        } else {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, GlMapUtil.DEVICE_DISPLAY_DPI_XXHIGH);
            if (queryIntentActivities == null || queryIntentActivities.size() == 0) {
                HMSLog.m7975d("PushSelfShowLog", "no activity exist, may be system Err!! pkgName:");
                return false;
            }
            boolean z = queryIntentActivities.get(0).activityInfo.exported;
            HMSLog.m7977b("PushSelfShowLog", "exportedFlag:" + z);
            String str = queryIntentActivities.get(0).activityInfo.permission;
            HMSLog.m7977b("PushSelfShowLog", "need permission:" + str);
            if (!z) {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            HMSLog.m7975d("PushSelfShowLog", "does't have the permission to open this activity");
            return false;
        }
    }

    /* renamed from: a */
    public static void m8085a(Context context, int i) {
        if (context == null) {
            HMSLog.m7975d("PushSelfShowLog", "context is null");
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(i);
            }
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", "removeNotifiCationById err:" + e.toString());
        }
    }

    /* renamed from: b */
    public static void m8079b(Context context, Intent intent) {
        try {
            int i = 0;
            if (intent.hasExtra("selfshow_notify_id")) {
                i = intent.getIntExtra("selfshow_notify_id", 0) + 3;
            }
            HMSLog.m7979a("PushSelfShowLog", "setDelayAlarm(cancel) alarmNotityId " + i + " and intent is " + intent.toURI());
            Intent intent2 = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
            intent2.setPackage(context.getPackageName()).setFlags(32);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent2, NTLMConstants.FLAG_NEGOTIATE_128_BIT_ENCRYPTION);
            if (broadcast == null || alarmManager == null) {
                HMSLog.m7979a("PushSelfShowLog", "alarm not exist");
                return;
            }
            HMSLog.m7979a("PushSelfShowLog", "  alarm cancel");
            alarmManager.cancel(broadcast);
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", "cancelAlarm err:" + e.toString());
        }
    }

    /* renamed from: d */
    public static void m8076d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            HMSLog.m7977b("PushSelfShowLog", "url is null.");
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.setFlags(402653184);
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            String str2 = null;
            Iterator<ResolveInfo> it2 = queryIntentActivities.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str3 = it2.next().activityInfo.packageName;
                if (m8075e(context, str3)) {
                    str2 = str3;
                    break;
                }
            }
            if (str2 == null) {
                Iterator<ResolveInfo> it3 = queryIntentActivities.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    String str4 = it3.next().activityInfo.packageName;
                    if ("com.android.browser".equalsIgnoreCase(str4)) {
                        str2 = str4;
                        break;
                    }
                }
            }
            if (str2 != null) {
                intent.setPackage(str2);
            }
            context.startActivity(intent);
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", "start browser activity failed, exception:" + e.getMessage());
        }
    }

    /* renamed from: e */
    public static boolean m8075e(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        context.getPackageManager().getPreferredActivities(arrayList, arrayList2, str);
        return arrayList2.size() > 0;
    }
}
