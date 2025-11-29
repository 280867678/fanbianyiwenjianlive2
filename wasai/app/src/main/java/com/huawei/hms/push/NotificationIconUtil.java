package com.huawei.hms.push;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.huawei.hms.p312b.HwBuildEx;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.push.o */
/* loaded from: classes.dex */
public class NotificationIconUtil {
    /* renamed from: b */
    private static int m8109b(Context context, PushSelfShowMessage nVar) {
        int i = 0;
        if (context == null || nVar == null) {
            HMSLog.m7977b("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
            return 0;
        }
        if (!TextUtils.isEmpty(nVar.m8115x())) {
            String[] split = nVar.m8115x().split("/");
            if (split.length == 3) {
                i = C3433u.m8073a(context, split[1], split[2]);
            }
        }
        if (i == 0) {
            i = C3433u.m8074a(context, "com.huawei.messaging.default_notification_icon");
        }
        return i != 0 ? i : m8112a(context);
    }

    /* renamed from: a */
    private static int m8112a(Context context) {
        int i = context.getApplicationInfo().icon;
        if (i != 0) {
            return i;
        }
        int identifier = context.getResources().getIdentifier("btn_star_big_on", "drawable", "android");
        HMSLog.m7979a("PushSelfShowLog", "icon is btn_star_big_on ");
        if (identifier != 0) {
            return identifier;
        }
        HMSLog.m7979a("PushSelfShowLog", "icon is sym_def_app_icon ");
        return 17301651;
    }

    /* renamed from: a */
    public static Bitmap m8110a(Context context, PushSelfShowMessage nVar) {
        if (context == null || nVar == null) {
            return null;
        }
        try {
            if (HwBuildEx.C3230a.f15394a >= 11) {
                HMSLog.m7977b("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                return null;
            } else if ("com.huawei.android.pushagent".equals(nVar.m8133i())) {
                return null;
            } else {
                HMSLog.m7977b("PushSelfShowLog", "get left bitmap from " + nVar.m8133i());
                return ((BitmapDrawable) context.getPackageManager().getApplicationIcon(nVar.m8133i())).getBitmap();
            }
        } catch (PackageManager.NameNotFoundException e) {
            HMSLog.m7978a("PushSelfShowLog", "" + e.toString(), e);
            return null;
        } catch (Exception e2) {
            HMSLog.m7978a("PushSelfShowLog", "" + e2.toString(), e2);
            return null;
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m8111a(Context context, Notification.Builder builder, PushSelfShowMessage nVar) {
        if (context == null || builder == null || nVar == null) {
            HMSLog.m7975d("PushSelfShowLog", "msg is null");
        } else {
            builder.setSmallIcon(m8109b(context, nVar));
        }
    }
}
