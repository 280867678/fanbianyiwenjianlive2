package c.a.b.i;

import android.content.Context;
import com.alipay.sdk.util.e;
import com.ta.utdid2.device.UTDevice;
import java.io.File;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static b f2639b;

    /* renamed from: a  reason: collision with root package name */
    private Context f2640a;

    private b() {
    }

    public static b d() {
        if (f2639b == null) {
            f2639b = new b();
        }
        return f2639b;
    }

    public static boolean e() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    public Context a() {
        return this.f2640a;
    }

    public c.a.b.d.b b() {
        return c.a.b.d.b.b();
    }

    public String c() {
        try {
            return UTDevice.getUtdid(this.f2640a);
        } catch (Throwable th) {
            e.a(th);
            return "getUtdidEx";
        }
    }

    public void a(Context context) {
        c.a.b.d.b.b();
        this.f2640a = context.getApplicationContext();
    }
}
