package com.xiaomi.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17169bk;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.de */
/* loaded from: classes2.dex */
public class C16891de implements AbstractC16896dj {
    /* renamed from: a */
    private void m20861a(Activity activity, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String b = C16888db.m20869b(stringExtra);
            if (!TextUtils.isEmpty(b)) {
                C16889dc.m20867a(activity.getApplicationContext(), b, 1007, "play with activity successfully");
                return;
            }
        }
        C16889dc.m20867a(activity.getApplicationContext(), EnvConsts.ACTIVITY_MANAGER_SRVNAME, 1008, "B get incorrect message");
    }

    /* renamed from: b */
    private void m20860b(Context context, C16892df dfVar) {
        String a = dfVar.m20859a();
        String b = dfVar.m20856b();
        String d = dfVar.m20852d();
        int e = dfVar.m20850e();
        if (context == null || TextUtils.isEmpty(a) || TextUtils.isEmpty(b) || TextUtils.isEmpty(d)) {
            if (TextUtils.isEmpty(d)) {
                C16889dc.m20867a(context, EnvConsts.ACTIVITY_MANAGER_SRVNAME, 1008, "argument error");
            } else {
                C16889dc.m20867a(context, d, 1008, "argument error");
            }
        } else if (!C17169bk.m19347b(context, a, b)) {
            C16889dc.m20867a(context, d, 1003, "B is not ready");
        } else {
            C16889dc.m20867a(context, d, 1002, "B is ready");
            C16889dc.m20867a(context, d, 1004, "A is ready");
            Intent intent = new Intent(b);
            intent.setPackage(a);
            intent.putExtra("awake_info", C16888db.m20872a(d));
            intent.addFlags(276824064);
            intent.setAction(b);
            if (e == 1) {
                try {
                    if (!C16894dh.m20829b(context)) {
                        C16889dc.m20867a(context, d, 1008, "A not in foreground");
                        return;
                    }
                } catch (Exception e2) {
                    AbstractC16662c.m22020a(e2);
                    C16889dc.m20867a(context, d, 1008, "A meet a exception when help B's activity");
                    return;
                }
            }
            context.startActivity(intent);
            C16889dc.m20867a(context, d, 1005, "A is successful");
            C16889dc.m20867a(context, d, 1006, "The job is finished");
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20820a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Activity) || intent == null) {
            C16889dc.m20867a(context, EnvConsts.ACTIVITY_MANAGER_SRVNAME, 1008, "B receive incorrect message");
        } else {
            m20861a((Activity) context, intent);
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20819a(Context context, C16892df dfVar) {
        if (dfVar != null) {
            m20860b(context, dfVar);
        } else {
            C16889dc.m20867a(context, EnvConsts.ACTIVITY_MANAGER_SRVNAME, 1008, "A receive incorrect message");
        }
    }
}
