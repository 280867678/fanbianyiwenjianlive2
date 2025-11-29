package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17169bk;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dn */
/* loaded from: classes2.dex */
public class C16900dn implements AbstractC16896dj {
    /* renamed from: a */
    private void m20821a(Service service, Intent intent) {
        if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("waker_pkgname");
            String stringExtra2 = intent.getStringExtra("awake_info");
            if (TextUtils.isEmpty(stringExtra)) {
                C16889dc.m20867a(service.getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, 1007, "old version message");
            } else if (!TextUtils.isEmpty(stringExtra2)) {
                String b = C16888db.m20869b(stringExtra2);
                if (!TextUtils.isEmpty(b)) {
                    C16889dc.m20867a(service.getApplicationContext(), b, 1007, "old version message ");
                } else {
                    C16889dc.m20867a(service.getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, 1008, "B get a incorrect message");
                }
            } else {
                C16889dc.m20867a(service.getApplicationContext(), stringExtra, 1007, "play with service ");
            }
        }
    }

    /* renamed from: a */
    private void m20818a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                C16889dc.m20867a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "argument error");
            } else {
                C16889dc.m20867a(context, str3, 1008, "argument error");
            }
        } else if (!C17169bk.m19350a(context, str)) {
            C16889dc.m20867a(context, str3, 1003, "B is not ready");
        } else {
            C16889dc.m20867a(context, str3, 1002, "B is ready");
            C16889dc.m20867a(context, str3, 1004, "A is ready");
            try {
                Intent intent = new Intent();
                intent.setClassName(str, str2);
                intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                intent.putExtra("waker_pkgname", context.getPackageName());
                intent.putExtra("awake_info", C16888db.m20872a(str3));
                if (context.startService(intent) != null) {
                    C16889dc.m20867a(context, str3, 1005, "A is successful");
                    C16889dc.m20867a(context, str3, 1006, "The job is finished");
                    return;
                }
                C16889dc.m20867a(context, str3, 1008, "A is fail to help B's service");
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
                C16889dc.m20867a(context, str3, 1008, "A meet a exception when help B's service");
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20820a(Context context, Intent intent, String str) {
        if (context != null && (context instanceof Service)) {
            m20821a((Service) context, intent);
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20819a(Context context, C16892df dfVar) {
        if (dfVar != null) {
            m20818a(context, dfVar.m20859a(), dfVar.m20854c(), dfVar.m20852d());
        }
    }
}
