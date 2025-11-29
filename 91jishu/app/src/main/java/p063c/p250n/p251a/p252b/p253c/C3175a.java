package p063c.p250n.p251a.p252b.p253c;

import android.content.Context;
import android.text.TextUtils;
import com.snail.antifake.jni.PropertiesGet;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p250n.p251a.p252b.C3172a;
import p063c.p250n.p251a.p252b.C3173b;

/* renamed from: c.n.a.b.c.a */
/* loaded from: classes.dex */
public class C3175a {
    /* renamed from: a */
    private static boolean m14900a() {
        String m14904a = C3172a.m14904a();
        return !TextUtils.isEmpty(m14904a) && m14904a.contains("x86");
    }

    /* renamed from: b */
    private static boolean m14899b() {
        C3173b.C3174a m14902a = C3173b.m14902a("cat /proc/cpuinfo", false);
        String str = m14902a == null ? "" : m14902a.f13204b;
        if (!TextUtils.isEmpty(str)) {
            return str.toLowerCase().contains("intel") || str.toLowerCase().contains("amd");
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m14898c(Context context) {
        if (TextUtils.isEmpty(PropertiesGet.m4880a("ro.product.model")) || !PropertiesGet.m4880a("ro.product.model").toLowerCase().contains("sdk")) {
            if (!TextUtils.isEmpty(PropertiesGet.m4880a("ro.product.manufacturer")) && PropertiesGet.m4880a("ro.product.manufacture").toLowerCase().contains("unknown")) {
                return true;
            }
            return !TextUtils.isEmpty(PropertiesGet.m4880a("ro.product.device")) && PropertiesGet.m4880a("ro.product.device").toLowerCase().contains("generic");
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m14897d(Context context) {
        return m14896e(context) || m14898c(context) || m14900a() || m14899b();
    }

    /* renamed from: e */
    public static boolean m14896e(Context context) {
        return SdkVersion.MINI_VERSION.equals(PropertiesGet.m4880a("ro.kernel.qemu"));
    }
}
