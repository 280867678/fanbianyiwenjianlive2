package com.p037io.liquidlink.p042e;

import android.text.TextUtils;
import com.p054pm.liquidlink.p056b.C3583a;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import com.p054pm.liquidlink.p057c.C3590c;
import java.util.Collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.d */
/* loaded from: classes6.dex */
public class RunnableC3059d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ HandlerC3056a f1292a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3059d(HandlerC3056a aVar) {
        this.f1292a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a;
        if (!this.f1292a.f1314d.m1653a()) {
            String c = this.f1292a.f1318h.m1591c();
            if (C3590c.f1496a) {
                C3590c.m1390b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f1292a.f1315e.m1603f()) {
            C3583a a2 = C3583a.m1405a(true);
            a = this.f1292a.m1558a(true, "stats/register");
            C3584b a3 = a2.m1408a(a, this.f1292a.m1534i(), Collections.emptyMap());
            this.f1292a.m1539d(a3.m1394e());
            if (a3.m1404a() == EnumC3585c.SUCCESS) {
                if (C3590c.f1496a) {
                    C3590c.m1390b("statRegister success : %s", a3.m1396d());
                }
                if (!TextUtils.isEmpty(a3.m1398c()) && C3590c.f1496a) {
                    C3590c.m1389c("statRegister warning : %s", a3.m1398c());
                }
            } else if (C3590c.f1496a) {
                C3590c.m1388d("statRegister fail : %s", a3.m1398c());
            }
        } else if (C3590c.f1496a) {
            C3590c.m1390b("registerStatsEnabled is disable", new Object[0]);
        }
    }
}
