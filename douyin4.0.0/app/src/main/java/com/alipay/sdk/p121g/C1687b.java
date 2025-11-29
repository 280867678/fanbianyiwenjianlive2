package com.alipay.sdk.p121g;

import android.content.Context;
import com.alipay.sdk.p115b.C1661b;
import com.alipay.sdk.util.C1699e;
import com.p331ta.utdid2.device.UTDevice;
import java.io.File;

/* renamed from: com.alipay.sdk.g.b */
/* loaded from: classes.dex */
public class C1687b {

    /* renamed from: a */
    private static C1687b f11465a;

    /* renamed from: b */
    private Context f11466b;

    private C1687b() {
    }

    /* renamed from: a */
    public static C1687b m32612a() {
        if (f11465a == null) {
            f11465a = new C1687b();
        }
        return f11465a;
    }

    /* renamed from: b */
    public Context m32610b() {
        return this.f11466b;
    }

    /* renamed from: a */
    public void m32611a(Context context) {
        C1661b.m32699b();
        this.f11466b = context.getApplicationContext();
    }

    /* renamed from: c */
    public C1661b m32609c() {
        return C1661b.m32699b();
    }

    /* renamed from: d */
    public static boolean m32608d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public String m32607e() {
        try {
            return UTDevice.getUtdid(this.f11466b);
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return "getUtdidEx";
        }
    }
}
