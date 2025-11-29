package com.p037io.liquidlink.p042e;

import android.text.TextUtils;
import com.p054pm.liquidlink.p056b.C3583a;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import com.p054pm.liquidlink.p057c.C3590c;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.c */
/* loaded from: classes6.dex */
public class RunnableC3058c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1290a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3056a f1291b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3058c(HandlerC3056a aVar, String str) {
        this.f1291b = aVar;
        this.f1290a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a;
        if (!this.f1291b.f1314d.m1653a()) {
            String c = this.f1291b.f1318h.m1591c();
            if (C3590c.f1496a) {
                C3590c.m1390b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f1291b.f1315e.m1611b()) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.f1290a)) {
                hashMap.put("url", this.f1290a);
            }
            C3583a a2 = C3583a.m1405a(true);
            a = this.f1291b.m1558a(true, "stats/wakeup");
            C3584b a3 = a2.m1408a(a, this.f1291b.m1534i(), hashMap);
            this.f1291b.m1539d(a3.m1394e());
            if (a3.m1404a() == EnumC3585c.SUCCESS) {
                if (C3590c.f1496a) {
                    C3590c.m1390b("statWakeup success : %s", a3.m1396d());
                }
                if (!TextUtils.isEmpty(a3.m1398c()) && C3590c.f1496a) {
                    C3590c.m1389c("statWakeup warning : %s", a3.m1398c());
                }
            } else if (C3590c.f1496a) {
                C3590c.m1388d("statWakeup fail : %s", a3.m1398c());
            }
        } else if (C3590c.f1496a) {
            C3590c.m1390b("wakeupStatsEnabled is disable", new Object[0]);
        }
    }
}
