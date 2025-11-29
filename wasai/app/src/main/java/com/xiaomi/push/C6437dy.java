package com.xiaomi.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6722g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dy */
/* loaded from: classes2.dex */
public class C6437dy implements AbstractC6443ed {
    /* renamed from: a */
    private void m2100a(Activity activity, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String b = C6434dv.m2108b(stringExtra);
            if (!TextUtils.isEmpty(b)) {
                C6435dw.m2106a(activity.getApplicationContext(), b, 1007, "play with activity successfully");
                return;
            }
        }
        C6435dw.m2106a(activity.getApplicationContext(), "activity", 1008, "B get incorrect message");
    }

    /* renamed from: b */
    private void m2099b(Context context, C6438dz dzVar) {
        String a = dzVar.m2097a();
        String b = dzVar.m2094b();
        String d = dzVar.m2090d();
        int a2 = dzVar.m2098a();
        if (context == null || TextUtils.isEmpty(a) || TextUtils.isEmpty(b) || TextUtils.isEmpty(d)) {
            if (TextUtils.isEmpty(d)) {
                C6435dw.m2106a(context, "activity", 1008, "argument error");
            } else {
                C6435dw.m2106a(context, d, 1008, "argument error");
            }
        } else if (!C6722g.m531b(context, a, b)) {
            C6435dw.m2106a(context, d, 1003, "B is not ready");
        } else {
            C6435dw.m2106a(context, d, 1002, "B is ready");
            C6435dw.m2106a(context, d, 1004, "A is ready");
            Intent intent = new Intent(b);
            intent.setPackage(a);
            intent.putExtra("awake_info", C6434dv.m2111a(d));
            intent.addFlags(276824064);
            intent.setAction(b);
            if (a2 == 1) {
                try {
                    if (!C6440ea.m2074a(context)) {
                        C6435dw.m2106a(context, d, 1008, "A not in foreground");
                        return;
                    }
                } catch (Exception e) {
                    AbstractC6188c.m3170a(e);
                    C6435dw.m2106a(context, d, 1008, "A meet a exception when help B's activity");
                    return;
                }
            }
            context.startActivity(intent);
            C6435dw.m2106a(context, d, 1005, "A is successful");
            C6435dw.m2106a(context, d, 1006, "The job is finished");
        }
    }

    @Override // com.xiaomi.push.AbstractC6443ed
    /* renamed from: a */
    public void mo2059a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Activity) || intent == null) {
            C6435dw.m2106a(context, "activity", 1008, "B receive incorrect message");
        } else {
            m2100a((Activity) context, intent);
        }
    }

    @Override // com.xiaomi.push.AbstractC6443ed
    /* renamed from: a */
    public void mo2058a(Context context, C6438dz dzVar) {
        if (dzVar != null) {
            m2099b(context, dzVar);
        } else {
            C6435dw.m2106a(context, "activity", 1008, "A receive incorrect message");
        }
    }
}
