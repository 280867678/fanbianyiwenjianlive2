package cn.jpush.android.p166y;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1356d;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.y.b */
/* loaded from: classes.dex */
public class C1525b {
    /* renamed from: a */
    public static PendingIntent m17611a(Context context, int i, String str, String str2, C1356d dVar) {
        Intent intent;
        try {
            String r = C1320a.m18627r(context);
            if (!TextUtils.isEmpty(r)) {
                Logger.m18392i("NotificationFeedBackHelper", "found commonServiceClass（JCommonService), " + r + ", action: " + str);
                intent = new Intent();
                intent.setClass(context, Class.forName(r));
                intent.setAction("a3");
                Bundle bundle = new Bundle();
                bundle.putString("sdk_type", JPushConstants.SDK_TYPE);
                bundle.putString("internal_action", "ssp_neg_fb");
                bundle.putString("ssp_fb_action_type", str);
                bundle.putInt("notification_id", i);
                bundle.putString("message_data", dVar.f6716h);
                bundle.putString("feedback_name", str2);
                intent.putExtras(bundle);
                intent.setData(Uri.parse(str));
            } else {
                Logger.m18388w("NotificationFeedBackHelper", "not found commonServiceClass");
                intent = null;
            }
            if (intent != null) {
                return PendingIntent.getService(context, i, intent, 134217728);
            }
        } catch (Throwable th) {
            Logger.m18388w("NotificationFeedBackHelper", "[NotificationFeedBackHelper] getServiceIntent error:" + th);
        }
        return null;
    }

    /* renamed from: a */
    private static void m17613a(Context context, int i, String str) {
        if (context != null) {
            try {
                C1356d b = C1356d.m18421b(str, context.getPackageName(), JCoreHelper.getAppKey(context), 0L);
                b.m18431a(context);
                C1526c.m17558d(context, b);
            } catch (Throwable th) {
                Logger.m18388w("NotificationFeedBackHelper", "[handleNotLikeCancelAction] failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static void m17612a(Context context, int i, String str, int i2, String str2) {
        if (context != null) {
            try {
                C1356d b = C1356d.m18421b(str, context.getPackageName(), JCoreHelper.getAppKey(context), 0L);
                b.m18431a(context);
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("fbName", str2);
                }
                C1374c.m18376a(b.f6711c, i2, jSONObject.toString(), context);
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(i);
                }
            } catch (Throwable th) {
                Logger.m18388w("NotificationFeedBackHelper", "[handleNotLikeReportAction] failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m17610a(Context context, Bundle bundle) {
        if (bundle != null && context != null) {
            try {
                String string = bundle.getString("ssp_fb_action_type");
                int i = bundle.getInt("notification_id", 0);
                String string2 = bundle.getString("feedback_name");
                String string3 = bundle.getString("message_data");
                Logger.m18398d("NotificationFeedBackHelper", "handleNotifyFbAction action: " + string + ", notification_id: " + i + ", fbName: " + string2 + ", subStr: " + string3);
                if ("cn.jpush.android.action.fb_no_like".equals(string)) {
                    m17609b(context, i, string3);
                } else if ("cn.jpush.android.action.fb_no_like_cancle".equals(string)) {
                    m17613a(context, i, string3);
                } else if ("cn.jpush.android.action.fb_no_like_01".equals(string)) {
                    m17612a(context, i, string3, 1090, string2);
                } else if ("cn.jpush.android.action.fb_no_like_02".equals(string)) {
                    m17612a(context, i, string3, 1091, string2);
                } else if ("cn.jpush.android.action.fb_no_like_03".equals(string)) {
                    m17612a(context, i, string3, 1092, string2);
                } else if ("cn.jpush.android.action.fb_no_like_04".equals(string)) {
                    m17612a(context, i, string3, 1093, string2);
                }
            } catch (Throwable th) {
                Logger.m18388w("NotificationFeedBackHelper", "handle notify fb action failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    private static void m17609b(Context context, int i, String str) {
        Logger.m18398d("NotificationFeedBackHelper", "user click not like this notification,originmsg : " + str);
        if (context != null) {
            try {
                C1356d b = C1356d.m18421b(str, context.getPackageName(), JCoreHelper.getAppKey(context), 0L);
                b.m18431a(context);
                C1526c.m17565c(context, b);
                C1374c.m18377a(b.f6711c, 1094, context);
            } catch (Throwable th) {
                Logger.m18388w("NotificationFeedBackHelper", "[handleNotLikeAction] failed, " + th.getMessage());
            }
        }
    }
}
