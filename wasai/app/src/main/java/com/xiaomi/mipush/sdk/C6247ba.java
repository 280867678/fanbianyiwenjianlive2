package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6340bh;

/* renamed from: com.xiaomi.mipush.sdk.ba */
/* loaded from: classes2.dex */
public class C6247ba {

    /* renamed from: a */
    private static int f23887a = -1;

    /* renamed from: a */
    public static EnumC6291y m2900a(Context context) {
        try {
            return (context.getPackageManager().getServiceInfo(new ComponentName("com.huawei.hwid", "com.huawei.hms.core.service.HMSCoreService"), 128) == null || !m2901a()) ? EnumC6291y.OTHER : EnumC6291y.HUAWEI;
        } catch (Exception unused) {
            return EnumC6291y.OTHER;
        }
    }

    /* renamed from: a */
    private static boolean m2901a() {
        try {
            String str = (String) C6340bh.m2547a("android.os.SystemProperties", "get", "ro.build.hw_emui_api_level", "");
            if (!TextUtils.isEmpty(str)) {
                if (Integer.parseInt(str) >= 9) {
                    return true;
                }
            }
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m2899b(Context context) {
        Object a = C6340bh.m2549a(C6340bh.m2547a("com.google.android.gms.common.GoogleApiAvailability", "getInstance", new Object[0]), "isGooglePlayServicesAvailable", context);
        Object a2 = C6340bh.m2548a("com.google.android.gms.common.ConnectionResult", "SUCCESS");
        if (a2 == null || !(a2 instanceof Integer)) {
            AbstractC6188c.m3165c("google service is not avaliable");
            f23887a = 0;
            return false;
        }
        int intValue = ((Integer) Integer.class.cast(a2)).intValue();
        if (a != null) {
            if (a instanceof Integer) {
                f23887a = ((Integer) Integer.class.cast(a)).intValue() == intValue ? 1 : 0;
            } else {
                f23887a = 0;
                AbstractC6188c.m3165c("google service is not avaliable");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("is google service can be used");
        sb.append(f23887a > 0);
        AbstractC6188c.m3165c(sb.toString());
        return f23887a > 0;
    }

    /* renamed from: c */
    public static boolean m2898c(Context context) {
        boolean z = false;
        Object a = C6340bh.m2547a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", context);
        if (a != null && (a instanceof Boolean)) {
            z = ((Boolean) Boolean.class.cast(a)).booleanValue();
        }
        AbstractC6188c.m3165c("color os push  is avaliable ? :" + z);
        return z;
    }

    /* renamed from: d */
    public static boolean m2897d(Context context) {
        boolean z = false;
        Object a = C6340bh.m2547a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", context);
        if (a != null && (a instanceof Boolean)) {
            z = ((Boolean) Boolean.class.cast(a)).booleanValue();
        }
        AbstractC6188c.m3165c("fun touch os push  is avaliable ? :" + z);
        return z;
    }
}
