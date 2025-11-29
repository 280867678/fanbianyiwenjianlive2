package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2712c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16793an;

/* renamed from: com.xiaomi.mipush.sdk.bf */
/* loaded from: classes3.dex */
public class C16726bf {

    /* renamed from: a */
    private static int f52558a = -1;

    /* renamed from: a */
    public static EnumC16696af m21698a(Context context) {
        try {
            return (context.getPackageManager().getServiceInfo(new ComponentName("com.huawei.hwid", "com.huawei.hms.core.service.HMSCoreService"), 128) == null || !m21699a()) ? EnumC16696af.OTHER : EnumC16696af.HUAWEI;
        } catch (Exception unused) {
            return EnumC16696af.OTHER;
        }
    }

    /* renamed from: a */
    private static boolean m21699a() {
        try {
            String str = (String) C16793an.m21380a("android.os.SystemProperties", "get", "ro.build.hw_emui_api_level", "");
            if (!TextUtils.isEmpty(str)) {
                if (Integer.parseInt(str) >= 9) {
                    return true;
                }
            }
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m21697b(Context context) {
        Object a = C16793an.m21382a(C16793an.m21380a("com.google.android.gms.common.GoogleApiAvailability", "getInstance", new Object[0]), "isGooglePlayServicesAvailable", context);
        Object a2 = C16793an.m21381a("com.google.android.gms.common.ConnectionResult", C2712c.f5312g);
        if (a2 == null || !(a2 instanceof Integer)) {
            AbstractC16662c.m22015c("google service is not avaliable");
            f52558a = 0;
            return false;
        }
        int intValue = ((Integer) Integer.class.cast(a2)).intValue();
        if (a != null) {
            if (a instanceof Integer) {
                f52558a = ((Integer) Integer.class.cast(a)).intValue() == intValue ? 1 : 0;
            } else {
                f52558a = 0;
                AbstractC16662c.m22015c("google service is not avaliable");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("is google service can be used");
        sb.append(f52558a > 0);
        AbstractC16662c.m22015c(sb.toString());
        return f52558a > 0;
    }

    /* renamed from: c */
    public static boolean m21696c(Context context) {
        boolean z = false;
        Object a = C16793an.m21380a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", context);
        if (a != null && (a instanceof Boolean)) {
            z = ((Boolean) Boolean.class.cast(a)).booleanValue();
        }
        AbstractC16662c.m22015c("color os push  is avaliable ? :" + z);
        return z;
    }

    /* renamed from: d */
    public static boolean m21695d(Context context) {
        boolean z = false;
        Object a = C16793an.m21380a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", context);
        if (a != null && (a instanceof Boolean)) {
            z = ((Boolean) Boolean.class.cast(a)).booleanValue();
        }
        AbstractC16662c.m22015c("fun touch os push  is avaliable ? :" + z);
        return z;
    }
}
