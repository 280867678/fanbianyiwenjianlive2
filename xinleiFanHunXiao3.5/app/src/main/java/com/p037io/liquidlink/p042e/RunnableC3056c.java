package com.p037io.liquidlink.p042e;

import android.text.TextUtils;
import com.p054pm.liquidlink.p056b.C3571a;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import com.p054pm.liquidlink.p057c.C3578c;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.c */
/* loaded from: classes7.dex */
public class RunnableC3056c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1290a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3054a f1291b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3056c(HandlerC3054a aVar, String str) {
        this.f1291b = aVar;
        this.f1290a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a;
        if (!this.f1291b.f1314d.m1526a()) {
            String c = this.f1291b.f1318h.m1464c();
            if (C3578c.f1495a) {
                C3578c.m1263b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f1291b.f1315e.m1484b()) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.f1290a)) {
                hashMap.put("url", this.f1290a);
            }
            C3571a a2 = C3571a.m1278a(true);
            a = this.f1291b.m1431a(true, "stats/wakeup");
            C3572b a3 = a2.m1281a(a, this.f1291b.m1407i(), hashMap);
            this.f1291b.m1412d(a3.m1267e());
            if (a3.m1277a() == EnumC3573c.SUCCESS) {
                if (C3578c.f1495a) {
                    C3578c.m1263b("statWakeup success : %s", a3.m1269d());
                }
                if (!TextUtils.isEmpty(a3.m1271c()) && C3578c.f1495a) {
                    C3578c.m1262c("statWakeup warning : %s", a3.m1271c());
                }
            } else if (C3578c.f1495a) {
                C3578c.m1261d("statWakeup fail : %s", a3.m1271c());
            }
        } else if (C3578c.f1495a) {
            C3578c.m1263b("wakeupStatsEnabled is disable", new Object[0]);
        }
    }
}
