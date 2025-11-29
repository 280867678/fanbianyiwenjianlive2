package com.alipay.sdk.sys;

import android.content.Context;
import com.alipay.sdk.data.c;
import com.ta.utdid2.device.UTDevice;
import java.io.File;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static b f381a;

    /* renamed from: b  reason: collision with root package name */
    private Context f382b;

    private b() {
    }

    public static b a() {
        if (f381a == null) {
            f381a = new b();
        }
        return f381a;
    }

    public Context b() {
        return this.f382b;
    }

    public void a(Context context) {
        c.b();
        this.f382b = context.getApplicationContext();
    }

    public c c() {
        return c.b();
    }

    public static boolean d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    public String e() {
        try {
            return UTDevice.getUtdid(this.f382b);
        } catch (Throwable th) {
            com.alipay.sdk.util.c.a(th);
            return "getUtdidEx";
        }
    }
}
