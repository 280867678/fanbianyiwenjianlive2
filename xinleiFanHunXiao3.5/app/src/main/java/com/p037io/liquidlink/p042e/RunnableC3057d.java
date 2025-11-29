package com.p037io.liquidlink.p042e;

import android.text.TextUtils;
import com.p054pm.liquidlink.p056b.C3571a;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import com.p054pm.liquidlink.p057c.C3578c;
import java.util.Collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.d */
/* loaded from: classes7.dex */
public class RunnableC3057d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ HandlerC3054a f1292a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3057d(HandlerC3054a aVar) {
        this.f1292a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a;
        if (!this.f1292a.f1314d.m1526a()) {
            String c = this.f1292a.f1318h.m1464c();
            if (C3578c.f1495a) {
                C3578c.m1263b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f1292a.f1315e.m1476f()) {
            C3571a a2 = C3571a.m1278a(true);
            a = this.f1292a.m1431a(true, "stats/register");
            C3572b a3 = a2.m1281a(a, this.f1292a.m1407i(), Collections.emptyMap());
            this.f1292a.m1412d(a3.m1267e());
            if (a3.m1277a() == EnumC3573c.SUCCESS) {
                if (C3578c.f1495a) {
                    C3578c.m1263b("statRegister success : %s", a3.m1269d());
                }
                if (!TextUtils.isEmpty(a3.m1271c()) && C3578c.f1495a) {
                    C3578c.m1262c("statRegister warning : %s", a3.m1271c());
                }
            } else if (C3578c.f1495a) {
                C3578c.m1261d("statRegister fail : %s", a3.m1271c());
            }
        } else if (C3578c.f1495a) {
            C3578c.m1263b("registerStatsEnabled is disable", new Object[0]);
        }
    }
}
