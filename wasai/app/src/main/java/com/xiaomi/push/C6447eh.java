package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6722g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.eh */
/* loaded from: classes2.dex */
public class C6447eh implements AbstractC6443ed {
    /* renamed from: a */
    private void m2060a(Service service, Intent intent) {
        if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("waker_pkgname");
            String stringExtra2 = intent.getStringExtra("awake_info");
            if (TextUtils.isEmpty(stringExtra)) {
                C6435dw.m2106a(service.getApplicationContext(), "service", 1007, "old version message");
            } else if (!TextUtils.isEmpty(stringExtra2)) {
                String b = C6434dv.m2108b(stringExtra2);
                if (!TextUtils.isEmpty(b)) {
                    C6435dw.m2106a(service.getApplicationContext(), b, 1007, "old version message ");
                } else {
                    C6435dw.m2106a(service.getApplicationContext(), "service", 1008, "B get a incorrect message");
                }
            } else {
                C6435dw.m2106a(service.getApplicationContext(), stringExtra, 1007, "play with service ");
            }
        }
    }

    /* renamed from: a */
    private void m2057a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                C6435dw.m2106a(context, "service", 1008, "argument error");
            } else {
                C6435dw.m2106a(context, str3, 1008, "argument error");
            }
        } else if (!C6722g.m534a(context, str)) {
            C6435dw.m2106a(context, str3, 1003, "B is not ready");
        } else {
            C6435dw.m2106a(context, str3, 1002, "B is ready");
            C6435dw.m2106a(context, str3, 1004, "A is ready");
            try {
                Intent intent = new Intent();
                intent.setClassName(str, str2);
                intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                intent.putExtra("waker_pkgname", context.getPackageName());
                intent.putExtra("awake_info", C6434dv.m2111a(str3));
                if (context.startService(intent) != null) {
                    C6435dw.m2106a(context, str3, 1005, "A is successful");
                    C6435dw.m2106a(context, str3, 1006, "The job is finished");
                    return;
                }
                C6435dw.m2106a(context, str3, 1008, "A is fail to help B's service");
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
                C6435dw.m2106a(context, str3, 1008, "A meet a exception when help B's service");
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC6443ed
    /* renamed from: a */
    public void mo2059a(Context context, Intent intent, String str) {
        if (context != null && (context instanceof Service)) {
            m2060a((Service) context, intent);
        }
    }

    @Override // com.xiaomi.push.AbstractC6443ed
    /* renamed from: a */
    public void mo2058a(Context context, C6438dz dzVar) {
        if (dzVar != null) {
            m2057a(context, dzVar.m2097a(), dzVar.m2092c(), dzVar.m2090d());
        }
    }
}
