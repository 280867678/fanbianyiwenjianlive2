package p063c.p250n.p251a.p252b.p253c;

import android.content.Context;
import android.text.TextUtils;
import com.snail.antifake.jni.PropertiesGet;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p250n.p251a.p252b.C3154a;
import p063c.p250n.p251a.p252b.C3155b;

/* renamed from: c.n.a.b.c.a */
/* loaded from: classes.dex */
public class C3157a {
    /* renamed from: a */
    private static boolean m14878a() {
        String m14874a = C3154a.m14874a();
        return !TextUtils.isEmpty(m14874a) && m14874a.contains("x86");
    }

    /* renamed from: b */
    private static boolean m14879b() {
        C3155b.C3156a m14876a = C3155b.m14876a("cat /proc/cpuinfo", false);
        String str = m14876a == null ? "" : m14876a.f13198b;
        if (!TextUtils.isEmpty(str)) {
            return str.toLowerCase().contains("intel") || str.toLowerCase().contains("amd");
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m14880c(Context context) {
        if (TextUtils.isEmpty(PropertiesGet.m27163a("ro.product.model")) || !PropertiesGet.m27163a("ro.product.model").toLowerCase().contains("sdk")) {
            if (!TextUtils.isEmpty(PropertiesGet.m27163a("ro.product.manufacturer")) && PropertiesGet.m27163a("ro.product.manufacture").toLowerCase().contains("unknown")) {
                return true;
            }
            return !TextUtils.isEmpty(PropertiesGet.m27163a("ro.product.device")) && PropertiesGet.m27163a("ro.product.device").toLowerCase().contains("generic");
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m14881d(Context context) {
        return m14882e(context) || m14880c(context) || m14878a() || m14879b();
    }

    /* renamed from: e */
    public static boolean m14882e(Context context) {
        return SdkVersion.MINI_VERSION.equals(PropertiesGet.m27163a("ro.kernel.qemu"));
    }
}
