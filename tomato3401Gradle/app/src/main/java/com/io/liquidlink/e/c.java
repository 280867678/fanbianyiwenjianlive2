package com.io.liquidlink.e;

import android.text.TextUtils;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f528a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f529b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, String str) {
        this.f529b = aVar;
        this.f528a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a2;
        if (!this.f529b.d.a()) {
            String c = this.f529b.h.c();
            if (com.pm.liquidlink.c.c.f643a) {
                com.pm.liquidlink.c.c.b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f529b.e.b()) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.f528a)) {
                hashMap.put("url", this.f528a);
            }
            a a3 = a.a(true);
            a2 = this.f529b.a(true, "stats/wakeup");
            b a4 = a3.a(a2, this.f529b.i(), hashMap);
            this.f529b.d(a4.e());
            if (a4.a() == com.pm.liquidlink.b.c.SUCCESS) {
                if (com.pm.liquidlink.c.c.f643a) {
                    com.pm.liquidlink.c.c.b("statWakeup success : %s", a4.d());
                }
                if (!TextUtils.isEmpty(a4.c()) && com.pm.liquidlink.c.c.f643a) {
                    com.pm.liquidlink.c.c.c("statWakeup warning : %s", a4.c());
                }
            } else if (com.pm.liquidlink.c.c.f643a) {
                com.pm.liquidlink.c.c.d("statWakeup fail : %s", a4.c());
            }
        } else if (com.pm.liquidlink.c.c.f643a) {
            com.pm.liquidlink.c.c.b("wakeupStatsEnabled is disable", new Object[0]);
        }
    }
}
