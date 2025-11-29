package com.io.liquidlink.e;

import android.text.TextUtils;
import com.pm.liquidlink.b.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.c.c;
import java.util.Collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f530a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar) {
        this.f530a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a2;
        if (!this.f530a.d.a()) {
            String c = this.f530a.h.c();
            if (c.f643a) {
                c.b("初始化时错误：" + c, new Object[0]);
            }
        } else if (this.f530a.e.f()) {
            a a3 = a.a(true);
            a2 = this.f530a.a(true, "stats/register");
            b a4 = a3.a(a2, this.f530a.i(), Collections.emptyMap());
            this.f530a.d(a4.e());
            if (a4.a() == com.pm.liquidlink.b.c.SUCCESS) {
                if (c.f643a) {
                    c.b("statRegister success : %s", a4.d());
                }
                if (!TextUtils.isEmpty(a4.c()) && c.f643a) {
                    c.c("statRegister warning : %s", a4.c());
                }
            } else if (c.f643a) {
                c.d("statRegister fail : %s", a4.c());
            }
        } else if (c.f643a) {
            c.b("registerStatsEnabled is disable", new Object[0]);
        }
    }
}
