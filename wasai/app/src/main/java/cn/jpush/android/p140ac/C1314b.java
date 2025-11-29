package cn.jpush.android.p140ac;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.p166y.C1530e;
import com.p416ut.device.AidConstants;
import java.util.LinkedList;

/* renamed from: cn.jpush.android.ac.b */
/* loaded from: classes.dex */
public class C1314b {

    /* renamed from: a */
    public static int f6499a;

    /* renamed from: a */
    public static C1356d m18704a(Context context, String str, String str2) {
        return C1356d.m18429a(context, str, str2);
    }

    /* renamed from: a */
    private static void m18706a(Context context, C1356d dVar) {
        Intent b = 2 == dVar.f6641Y ? C1526c.m17570b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : C1526c.m17586a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
        if (b != null) {
            b.addFlags(268435456);
            context.getApplicationContext().startActivity(b);
        }
    }

    /* renamed from: a */
    private static void m18705a(Context context, C1356d dVar, String str, int i) {
        Logger.m18390v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageArrived");
        C1526c.m17585a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
        C1374c.m18375a(dVar.f6711c, str, dVar.f6673ad, 1018, context);
    }

    /* renamed from: a */
    public static void m18703a(Context context, String str, String str2, int i, byte b, int i2) {
        String str3;
        String str4;
        if (context == null) {
            str3 = "PluginPlatformsNotificationHelper";
            str4 = "context was null";
        } else if (TextUtils.isEmpty(str)) {
            str3 = "PluginPlatformsNotificationHelper";
            str4 = "content was null";
        } else {
            Logger.m18390v("PluginPlatformsNotificationHelper", "message content:" + str);
            C1356d a = m18704a(context, str, str2);
            Logger.m18390v("PluginPlatformsNotificationHelper", "entity:" + a);
            if (a == null) {
                str3 = "PluginPlatformsNotificationHelper";
                str4 = "entity was null";
            } else if (TextUtils.isEmpty(a.f6711c)) {
                str3 = "PluginPlatformsNotificationHelper";
                str4 = "message id was empty";
            } else {
                a.f6673ad = b;
                a.f6712d = i;
                switch (i2) {
                    case 0:
                        m18701c(context, a, str2, i);
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(a.f6711c);
                        C1530e.m17518a(context, linkedList);
                        return;
                    case 1:
                        m18705a(context, a, str2, i);
                        return;
                    case 2:
                        m18702b(context, a, str2, i);
                        return;
                    default:
                        return;
                }
            }
        }
        Logger.m18387ww(str3, str4);
    }

    /* renamed from: b */
    private static void m18702b(Context context, C1356d dVar, String str, int i) {
        Logger.m18390v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageUnShow in foreground");
        dVar.f6712d = i;
        C1526c.m17585a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
        C1374c.m18375a(dVar.f6711c, str, dVar.f6673ad, 1060, context);
    }

    /* renamed from: c */
    private static void m18701c(Context context, C1356d dVar, String str, int i) {
        Logger.m18390v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageClick");
        if (!dVar.f6636T) {
            C1526c.m17585a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, (Intent) null);
            C1374c.m18375a(dVar.f6711c, str, dVar.f6673ad, AidConstants.EVENT_REQUEST_STARTED, context);
            return;
        }
        m18706a(context, dVar);
    }
}
