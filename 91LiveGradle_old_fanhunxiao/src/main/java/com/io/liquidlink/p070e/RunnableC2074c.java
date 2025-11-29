package com.io.liquidlink.p070e;

import android.text.TextUtils;
import com.pm.liquidlink.p088b.C2711a;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import com.pm.liquidlink.p089c.C2718c;
import java.util.HashMap;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.c */
public class RunnableC2074c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1458a;

    /* renamed from: b */
    final /* synthetic */ HandlerC2072a f1459b;

    RunnableC2074c(HandlerC2072a aVar, String str) {
        this.f1459b = aVar;
        this.f1458a = str;
    }

    public void run() {
        if (!this.f1459b.f1478d.mo33344a()) {
            String c = this.f1459b.f1482h.mo33393c();
            if (C2718c.f1804a) {
                C2718c.m2092b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f1459b.f1479e.mo33373b()) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.f1458a)) {
                hashMap.put("url", this.f1458a);
            }
            C2712b a = C2711a.m2072a(true).mo39765a(this.f1459b.m1807a(true, "stats/wakeup"), this.f1459b.mo33442i(), hashMap);
            this.f1459b.mo33438d(a.mo39775e());
            if (a.mo39766a() == EnumC2713c.SUCCESS) {
                if (C2718c.f1804a) {
                    C2718c.m2092b("statWakeup success : %s", a.mo39773d());
                }
                if (!TextUtils.isEmpty(a.mo39771c()) && C2718c.f1804a) {
                    C2718c.m2093c("statWakeup warning : %s", a.mo39771c());
                }
            } else if (C2718c.f1804a) {
                C2718c.m2094d("statWakeup fail : %s", a.mo39771c());
            }
        } else if (C2718c.f1804a) {
            C2718c.m2092b("wakeupStatsEnabled is disable", new Object[0]);
        }
    }
}
