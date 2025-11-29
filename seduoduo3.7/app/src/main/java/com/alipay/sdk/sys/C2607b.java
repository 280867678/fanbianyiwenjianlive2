package com.alipay.sdk.sys;

import android.content.Context;
import com.alipay.sdk.data.C2581b;
import com.alipay.sdk.util.C2613c;
import com.p373ta.utdid2.device.UTDevice;
import java.io.File;

/* renamed from: com.alipay.sdk.sys.b */
/* loaded from: classes.dex */
public class C2607b {

    /* renamed from: a */
    public static C2607b f8925a;

    /* renamed from: b */
    public Context f8926b;

    /* renamed from: a */
    public static C2607b m35503a() {
        if (f8925a == null) {
            f8925a = new C2607b();
        }
        return f8925a;
    }

    /* renamed from: d */
    public static boolean m35499d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public Context m35501b() {
        return this.f8926b;
    }

    /* renamed from: c */
    public C2581b m35500c() {
        return C2581b.m35599a();
    }

    /* renamed from: e */
    public String m35498e() {
        try {
            return UTDevice.getUtdid(this.f8926b);
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return "getUtdidEx";
        }
    }

    /* renamed from: a */
    public void m35502a(Context context) {
        C2581b.m35599a();
        this.f8926b = context.getApplicationContext();
    }
}
