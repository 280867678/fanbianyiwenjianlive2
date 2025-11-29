package com.io.liquidlink.e;

import android.text.TextUtils;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class c implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, String str) {
        this.b = aVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a;
        if (!this.b.d.a()) {
            String c = this.b.h.c();
            if (com.pm.liquidlink.c.c.a) {
                com.pm.liquidlink.c.c.b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.b.e.b()) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.a)) {
                hashMap.put("url", this.a);
            }
            a a2 = a.a(true);
            a = this.b.a(true, "stats/wakeup");
            b a3 = a2.a(a, this.b.i(), hashMap);
            this.b.d(a3.e());
            if (a3.a() == com.pm.liquidlink.b.c.SUCCESS) {
                if (com.pm.liquidlink.c.c.a) {
                    com.pm.liquidlink.c.c.b("statWakeup success : %s", a3.d());
                }
                if (!TextUtils.isEmpty(a3.c()) && com.pm.liquidlink.c.c.a) {
                    com.pm.liquidlink.c.c.c("statWakeup warning : %s", a3.c());
                }
            } else if (com.pm.liquidlink.c.c.a) {
                com.pm.liquidlink.c.c.d("statWakeup fail : %s", a3.c());
            }
        } else if (com.pm.liquidlink.c.c.a) {
            com.pm.liquidlink.c.c.b("wakeupStatsEnabled is disable", new Object[0]);
        }
    }
}
