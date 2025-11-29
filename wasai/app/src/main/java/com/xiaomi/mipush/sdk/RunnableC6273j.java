package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.C6324ax;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6669at;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.j */
/* loaded from: classes2.dex */
public final class RunnableC6273j implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Context context;
        Context context2;
        Context context3;
        String f;
        Context context4;
        Context context5;
        Context context6;
        Context context7;
        Context context8;
        if (!C6613l.m925d()) {
            context = AbstractC6266g.f23910a;
            if (C6565i.m1341f(context) == null) {
                context8 = AbstractC6266g.f23910a;
                if (!C6324ax.m2631a(context8).mo26295a()) {
                    return;
                }
            }
            C6570ie ieVar = new C6570ie();
            context2 = AbstractC6266g.f23910a;
            ieVar.m1258b(C6232ao.m2965a(context2).m2956c());
            ieVar.m1254c(EnumC6554hp.ClientInfoUpdate.f25135a);
            ieVar.m1267a(C6669at.m663a());
            ieVar.m1264a(new HashMap());
            String str = "";
            context3 = AbstractC6266g.f23910a;
            if (!TextUtils.isEmpty(C6565i.m1341f(context3))) {
                str = str + C6347bm.m2521a(f);
            }
            context4 = AbstractC6266g.f23910a;
            String h = C6565i.m1339h(context4);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(h)) {
                str = str + "," + h;
            }
            if (!TextUtils.isEmpty(str)) {
                ieVar.m1273a().put("imei_md5", str);
            }
            context5 = AbstractC6266g.f23910a;
            C6324ax.m2631a(context5).m2629a(ieVar.m1273a());
            context6 = AbstractC6266g.f23910a;
            C6565i.m1361a(context6, ieVar.f25408a);
            int a = C6565i.m1369a();
            if (a >= 0) {
                ieVar.m1273a().put("space_id", Integer.toString(a));
            }
            context7 = AbstractC6266g.f23910a;
            C6222af.m3023a(context7).m3011a((C6222af) ieVar, EnumC6544hf.Notification, false, (C6557hs) null);
        }
    }
}
