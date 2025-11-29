package com.io.liquidlink.e;

import android.text.TextUtils;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f499a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f500b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, String str) {
        this.f500b = aVar;
        this.f499a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a2;
        if (!this.f500b.d.a()) {
            String c = this.f500b.h.c();
            if (com.pm.liquidlink.c.c.f599a) {
                com.pm.liquidlink.c.c.b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f500b.e.b()) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.f499a)) {
                hashMap.put("url", this.f499a);
            }
            a a3 = a.a(true);
            a2 = this.f500b.a(true, "stats/wakeup");
            b a4 = a3.a(a2, this.f500b.i(), hashMap);
            this.f500b.d(a4.e());
            if (a4.a() == com.pm.liquidlink.b.c.SUCCESS) {
                if (com.pm.liquidlink.c.c.f599a) {
                    com.pm.liquidlink.c.c.b("statWakeup success : %s", a4.d());
                }
                if (!TextUtils.isEmpty(a4.c()) && com.pm.liquidlink.c.c.f599a) {
                    com.pm.liquidlink.c.c.c("statWakeup warning : %s", a4.c());
                }
            } else if (com.pm.liquidlink.c.c.f599a) {
                com.pm.liquidlink.c.c.d("statWakeup fail : %s", a4.c());
            }
        } else if (com.pm.liquidlink.c.c.f599a) {
            com.pm.liquidlink.c.c.b("wakeupStatsEnabled is disable", new Object[0]);
        }
    }
}
