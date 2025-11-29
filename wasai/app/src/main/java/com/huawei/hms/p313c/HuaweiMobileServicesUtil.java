package com.huawei.hms.p313c;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.c.h */
/* loaded from: classes.dex */
public abstract class HuaweiMobileServicesUtil {
    /* renamed from: a */
    public static int m9210a(Context context, int i) {
        Checker.m8318a(context, "context must not be null.");
        if (Build.VERSION.SDK_INT < 16) {
            return 21;
        }
        PackageManagerHelper iVar = new PackageManagerHelper(context);
        String b = HMSPackageManager.m8279a(context).m8277b();
        HMSLog.m7977b("HuaweiMobileServicesUtil", "hmsPackageName is " + b);
        PackageManagerHelper.EnumC3418a a = iVar.m8248a(b);
        if (PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(a)) {
            HMSLog.m7977b("HuaweiMobileServicesUtil", "HMS is not installed");
            return 1;
        } else if (PackageManagerHelper.EnumC3418a.DISABLED.equals(a)) {
            HMSLog.m7977b("HuaweiMobileServicesUtil", "HMS is disabled");
            return 3;
        } else {
            if (PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(HMSPackageManager.m8279a(context).m8281a())) {
                String d = iVar.m8244d(b);
                if (!"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(d) && !"3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C".equalsIgnoreCase(d) && !"3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C".equalsIgnoreCase(d)) {
                    return 9;
                }
            }
            int c = HMSPackageManager.m8279a(context).m8275c();
            HMSLog.m7977b("HuaweiMobileServicesUtil", "connect versionCode:" + c);
            if (!HMSPackageManager.m8279a(context).m8276b(i)) {
                return 0;
            }
            HMSLog.m7977b("HuaweiMobileServicesUtil", "The current version does not meet the minimum version requirements");
            return 2;
        }
    }
}
