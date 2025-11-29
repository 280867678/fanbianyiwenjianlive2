package com.huawei.hms.push;

import android.app.Notification;
import android.text.TextUtils;

/* renamed from: com.huawei.hms.push.p */
/* loaded from: classes.dex */
public class NotificationUtils {
    /* renamed from: a */
    public static NotifyStyle m8107a(PushSelfShowMessage nVar) {
        NotifyStyle qVar = NotifyStyle.STYLE_DEFAULT;
        return (nVar.m8124o() < 0 || nVar.m8124o() >= NotifyStyle.values().length) ? qVar : NotifyStyle.values()[nVar.m8124o()];
    }

    /* renamed from: a */
    public static void m8108a(Notification.Builder builder, String str, PushSelfShowMessage nVar) {
        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
        if (!TextUtils.isEmpty(nVar.m8122q())) {
            bigTextStyle.setBigContentTitle(nVar.m8122q());
        }
        str = null;
        if (TextUtils.isEmpty(str)) {
        }
        if (!TextUtils.isEmpty(str)) {
            bigTextStyle.bigText(str);
        }
        builder.setStyle(bigTextStyle);
    }
}
