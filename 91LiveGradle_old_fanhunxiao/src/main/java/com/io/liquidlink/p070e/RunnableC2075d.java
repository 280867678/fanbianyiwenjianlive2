package com.io.liquidlink.p070e;

import android.text.TextUtils;
import com.pm.liquidlink.p088b.C2711a;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import com.pm.liquidlink.p089c.C2718c;
import java.util.Collections;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.d */
public class RunnableC2075d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ HandlerC2072a f1460a;

    RunnableC2075d(HandlerC2072a aVar) {
        this.f1460a = aVar;
    }

    public void run() {
        if (!this.f1460a.f1478d.mo33344a()) {
            String c = this.f1460a.f1482h.mo33393c();
            if (C2718c.f1804a) {
                C2718c.m2092b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f1460a.f1479e.mo33379f()) {
            C2712b a = C2711a.m2072a(true).mo39765a(this.f1460a.m1807a(true, "stats/register"), this.f1460a.mo33442i(), Collections.emptyMap());
            this.f1460a.mo33438d(a.mo39775e());
            if (a.mo39766a() == EnumC2713c.SUCCESS) {
                if (C2718c.f1804a) {
                    C2718c.m2092b("statRegister success : %s", a.mo39773d());
                }
                if (!TextUtils.isEmpty(a.mo39771c()) && C2718c.f1804a) {
                    C2718c.m2093c("statRegister warning : %s", a.mo39771c());
                }
            } else if (C2718c.f1804a) {
                C2718c.m2094d("statRegister fail : %s", a.mo39771c());
            }
        } else if (C2718c.f1804a) {
            C2718c.m2092b("registerStatsEnabled is disable", new Object[0]);
        }
    }
}
