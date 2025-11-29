package com.alipay.sdk.p086g;

import android.content.Context;
import com.alipay.sdk.p080b.C2749c;
import com.alipay.sdk.util.C2788e;
import com.p339ta.utdid2.device.UTDevice;
import java.io.File;

/* renamed from: com.alipay.sdk.g.b */
/* loaded from: classes2.dex */
public class C2775b {

    /* renamed from: a */
    private static C2775b f5688a;

    /* renamed from: b */
    private Context f5689b;

    private C2775b() {
    }

    /* renamed from: a */
    public static C2775b m66662a() {
        if (f5688a == null) {
            f5688a = new C2775b();
        }
        return f5688a;
    }

    /* renamed from: b */
    public Context m66660b() {
        return this.f5689b;
    }

    /* renamed from: a */
    public void m66661a(Context context) {
        C2749c.m66750b();
        this.f5689b = context.getApplicationContext();
    }

    /* renamed from: c */
    public C2749c m66659c() {
        return C2749c.m66750b();
    }

    /* renamed from: d */
    public static boolean m66658d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public String m66657e() {
        try {
            return UTDevice.getUtdid(this.f5689b);
        } catch (Throwable th) {
            C2788e.m66577a(th);
            return "getUtdidEx";
        }
    }
}
