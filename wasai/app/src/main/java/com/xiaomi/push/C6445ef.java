package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6722g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.ef */
/* loaded from: classes2.dex */
public class C6445ef implements AbstractC6443ed {
    /* renamed from: a */
    private void m2064a(Context context, String str) {
        String str2;
        String str3;
        try {
            if (TextUtils.isEmpty(str) || context == null) {
                str2 = "provider";
                str3 = "B get a incorrect message";
            } else {
                String[] split = str.split("/");
                if (split.length <= 0 || TextUtils.isEmpty(split[split.length - 1])) {
                    str2 = "provider";
                    str3 = "B get a incorrect message";
                } else {
                    String str4 = split[split.length - 1];
                    if (TextUtils.isEmpty(str4)) {
                        C6435dw.m2106a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String decode = Uri.decode(str4);
                    if (TextUtils.isEmpty(decode)) {
                        C6435dw.m2106a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String b = C6434dv.m2108b(decode);
                    if (!TextUtils.isEmpty(b)) {
                        C6435dw.m2106a(context, b, 1007, "play with provider successfully");
                        return;
                    } else {
                        str2 = "provider";
                        str3 = "B get a incorrect message";
                    }
                }
            }
            C6435dw.m2106a(context, str2, 1008, str3);
        } catch (Exception e) {
            C6435dw.m2106a(context, "provider", 1008, "B meet a exception" + e.getMessage());
        }
    }

    /* renamed from: b */
    private void m2063b(Context context, C6438dz dzVar) {
        String b = dzVar.m2094b();
        String d = dzVar.m2090d();
        int a = dzVar.m2098a();
        if (context == null || TextUtils.isEmpty(b) || TextUtils.isEmpty(d)) {
            if (TextUtils.isEmpty(d)) {
                C6435dw.m2106a(context, "provider", 1008, "argument error");
            } else {
                C6435dw.m2106a(context, d, 1008, "argument error");
            }
        } else if (!C6722g.m532b(context, b)) {
            C6435dw.m2106a(context, d, 1003, "B is not ready");
        } else {
            C6435dw.m2106a(context, d, 1002, "B is ready");
            C6435dw.m2106a(context, d, 1004, "A is ready");
            String a2 = C6434dv.m2111a(d);
            try {
                if (TextUtils.isEmpty(a2)) {
                    C6435dw.m2106a(context, d, 1008, "info is empty");
                } else if (a != 1 || C6440ea.m2074a(context)) {
                    String type = context.getContentResolver().getType(C6434dv.m2110a(b, a2));
                    if (TextUtils.isEmpty(type) || !"success".equals(type)) {
                        C6435dw.m2106a(context, d, 1008, "A is fail to help B's provider");
                        return;
                    }
                    C6435dw.m2106a(context, d, 1005, "A is successful");
                    C6435dw.m2106a(context, d, 1006, "The job is finished");
                } else {
                    C6435dw.m2106a(context, d, 1008, "A not in foreground");
                }
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
                C6435dw.m2106a(context, d, 1008, "A meet a exception when help B's provider");
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC6443ed
    /* renamed from: a */
    public void mo2059a(Context context, Intent intent, String str) {
        m2064a(context, str);
    }

    @Override // com.xiaomi.push.AbstractC6443ed
    /* renamed from: a */
    public void mo2058a(Context context, C6438dz dzVar) {
        if (dzVar != null) {
            m2063b(context, dzVar);
        } else {
            C6435dw.m2106a(context, "provider", 1008, "A receive incorrect message");
        }
    }
}
