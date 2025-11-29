package com.alipay.sdk.p114g;

import android.content.Context;
import com.alipay.sdk.p108b.C1449b;
import com.alipay.sdk.util.C1487e;
import com.p302ta.utdid2.device.UTDevice;
import java.io.File;

/* renamed from: com.alipay.sdk.g.b */
/* loaded from: classes.dex */
public class C1475b {

    /* renamed from: a */
    private static C1475b f9935a;

    /* renamed from: b */
    private Context f9936b;

    private C1475b() {
    }

    /* renamed from: a */
    public static C1475b m28768a() {
        if (f9935a == null) {
            f9935a = new C1475b();
        }
        return f9935a;
    }

    /* renamed from: b */
    public Context m28766b() {
        return this.f9936b;
    }

    /* renamed from: a */
    public void m28767a(Context context) {
        C1449b.m28855b();
        this.f9936b = context.getApplicationContext();
    }

    /* renamed from: c */
    public C1449b m28765c() {
        return C1449b.m28855b();
    }

    /* renamed from: d */
    public static boolean m28764d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public String m28763e() {
        try {
            return UTDevice.getUtdid(this.f9936b);
        } catch (Throwable th) {
            C1487e.m28689a(th);
            return "getUtdidEx";
        }
    }
}
