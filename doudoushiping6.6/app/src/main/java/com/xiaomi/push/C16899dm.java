package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17169bk;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dm */
/* loaded from: classes2.dex */
public class C16899dm implements AbstractC16896dj {
    /* renamed from: a */
    private void m20823a(Service service, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String b = C16888db.m20869b(stringExtra);
            if (!TextUtils.isEmpty(b)) {
                C16889dc.m20867a(service.getApplicationContext(), b, 1007, "play with service successfully");
                return;
            }
        }
        C16889dc.m20867a(service.getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, 1008, "B get a incorrect message");
    }

    /* renamed from: b */
    private void m20822b(Context context, C16892df dfVar) {
        String a = dfVar.m20859a();
        String b = dfVar.m20856b();
        String d = dfVar.m20852d();
        int e = dfVar.m20850e();
        if (context == null || TextUtils.isEmpty(a) || TextUtils.isEmpty(b) || TextUtils.isEmpty(d)) {
            if (TextUtils.isEmpty(d)) {
                C16889dc.m20867a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "argument error");
            } else {
                C16889dc.m20867a(context, d, 1008, "argument error");
            }
        } else if (!C17169bk.m19349a(context, a, b)) {
            C16889dc.m20867a(context, d, 1003, "B is not ready");
        } else {
            C16889dc.m20867a(context, d, 1002, "B is ready");
            C16889dc.m20867a(context, d, 1004, "A is ready");
            try {
                Intent intent = new Intent();
                intent.setAction(b);
                intent.setPackage(a);
                intent.putExtra("awake_info", C16888db.m20872a(d));
                if (e == 1 && !C16894dh.m20829b(context)) {
                    C16889dc.m20867a(context, d, 1008, "A not in foreground");
                } else if (context.startService(intent) != null) {
                    C16889dc.m20867a(context, d, 1005, "A is successful");
                    C16889dc.m20867a(context, d, 1006, "The job is finished");
                } else {
                    C16889dc.m20867a(context, d, 1008, "A is fail to help B's service");
                }
            } catch (Exception e2) {
                AbstractC16662c.m22020a(e2);
                C16889dc.m20867a(context, d, 1008, "A meet a exception when help B's service");
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20820a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Service)) {
            C16889dc.m20867a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "A receive incorrect message");
        } else {
            m20823a((Service) context, intent);
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20819a(Context context, C16892df dfVar) {
        if (dfVar != null) {
            m20822b(context, dfVar);
        } else {
            C16889dc.m20867a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "A receive incorrect message");
        }
    }
}
