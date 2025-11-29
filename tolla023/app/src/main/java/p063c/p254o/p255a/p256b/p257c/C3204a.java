package p063c.p254o.p255a.p256b.p257c;

import android.content.Context;
import android.text.TextUtils;
import com.snail.antifake.jni.PropertiesGet;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p254o.p255a.p256b.C3201a;
import p063c.p254o.p255a.p256b.C3202b;

/* renamed from: c.o.a.b.c.a */
/* loaded from: classes.dex */
public class C3204a {
    /* renamed from: a */
    private static boolean m15887a() {
        String m15891a = C3201a.m15891a();
        return !TextUtils.isEmpty(m15891a) && m15891a.contains("x86");
    }

    /* renamed from: b */
    private static boolean m15886b() {
        C3202b.C3203a m15889a = C3202b.m15889a("cat /proc/cpuinfo", false);
        String str = m15889a == null ? "" : m15889a.f13259b;
        if (!TextUtils.isEmpty(str)) {
            return str.toLowerCase().contains("intel") || str.toLowerCase().contains("amd");
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m15885c(Context context) {
        if (TextUtils.isEmpty(PropertiesGet.m5007a("ro.product.model")) || !PropertiesGet.m5007a("ro.product.model").toLowerCase().contains("sdk")) {
            if (!TextUtils.isEmpty(PropertiesGet.m5007a("ro.product.manufacturer")) && PropertiesGet.m5007a("ro.product.manufacture").toLowerCase().contains("unknown")) {
                return true;
            }
            return !TextUtils.isEmpty(PropertiesGet.m5007a("ro.product.device")) && PropertiesGet.m5007a("ro.product.device").toLowerCase().contains("generic");
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m15884d(Context context) {
        return m15883e(context) || m15885c(context) || m15887a() || m15886b();
    }

    /* renamed from: e */
    public static boolean m15883e(Context context) {
        return SdkVersion.MINI_VERSION.equals(PropertiesGet.m5007a("ro.kernel.qemu"));
    }
}
