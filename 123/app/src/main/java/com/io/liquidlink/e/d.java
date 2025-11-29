package com.io.liquidlink.e;

import android.text.TextUtils;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.c.c;
import java.util.Collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class d implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a;
        if (!this.a.d.a()) {
            String c = this.a.h.c();
            if (c.a) {
                c.b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.a.e.f()) {
            a a2 = a.a(true);
            a = this.a.a(true, "stats/register");
            b a3 = a2.a(a, this.a.i(), Collections.emptyMap());
            this.a.d(a3.e());
            if (a3.a() == com.pm.liquidlink.b.c.SUCCESS) {
                if (c.a) {
                    c.b("statRegister success : %s", a3.d());
                }
                if (!TextUtils.isEmpty(a3.c()) && c.a) {
                    c.c("statRegister warning : %s", a3.c());
                }
            } else if (c.a) {
                c.d("statRegister fail : %s", a3.c());
            }
        } else if (c.a) {
            c.b("registerStatsEnabled is disable", new Object[0]);
        }
    }
}
