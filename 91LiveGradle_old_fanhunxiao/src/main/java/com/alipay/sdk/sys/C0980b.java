package com.alipay.sdk.sys;

import android.content.Context;
import com.alipay.sdk.data.C0955c;
import com.alipay.sdk.util.C0986c;
import com.p100ta.utdid2.device.UTDevice;
import java.io.File;

/* renamed from: com.alipay.sdk.sys.b */
public class C0980b {

    /* renamed from: a */
    private static C0980b f1035a;

    /* renamed from: b */
    private Context f1036b;

    private C0980b() {
    }

    /* renamed from: a */
    public static C0980b m1275a() {
        if (f1035a == null) {
            f1035a = new C0980b();
        }
        return f1035a;
    }

    /* renamed from: b */
    public Context mo12715b() {
        return this.f1036b;
    }

    /* renamed from: a */
    public void mo12714a(Context context) {
        C0955c.m1169b();
        this.f1036b = context.getApplicationContext();
    }

    /* renamed from: c */
    public C0955c mo12716c() {
        return C0955c.m1169b();
    }

    /* renamed from: d */
    public static boolean m1276d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public String mo12717e() {
        try {
            return UTDevice.getUtdid(this.f1036b);
        } catch (Throwable th) {
            C0986c.m1317a(th);
            return "getUtdidEx";
        }
    }
}
