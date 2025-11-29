package com.alipay.sdk.sys;

import android.content.Context;
import com.alipay.sdk.data.C1007c;
import com.alipay.sdk.util.C1040c;
import com.p122ta.utdid2.device.UTDevice;
import java.io.File;

/* renamed from: com.alipay.sdk.sys.b */
/* loaded from: classes.dex */
public class C1033b {

    /* renamed from: a */
    private static C1033b f589a;

    /* renamed from: b */
    private Context f590b;

    private C1033b() {
    }

    /* renamed from: a */
    public static C1033b m2087a() {
        if (f589a == null) {
            f589a = new C1033b();
        }
        return f589a;
    }

    /* renamed from: b */
    public Context m2085b() {
        return this.f590b;
    }

    /* renamed from: a */
    public void m2086a(Context context) {
        C1007c.m2180b();
        this.f590b = context.getApplicationContext();
    }

    /* renamed from: c */
    public C1007c m2084c() {
        return C1007c.m2180b();
    }

    /* renamed from: d */
    public static boolean m2083d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public String m2082e() {
        try {
            return UTDevice.getUtdid(this.f590b);
        } catch (Throwable th) {
            C1040c.m2031a(th);
            return "getUtdidEx";
        }
    }
}
