package com.huawei.updatesdk.service.p375e.p376a;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;

/* renamed from: com.huawei.updatesdk.service.e.a.a */
/* loaded from: classes.dex */
public final class C3549a {

    /* renamed from: a */
    private static final String f16593a = "a";

    /* renamed from: b */
    private static String f16594b;

    private C3549a() {
    }

    /* renamed from: a */
    public static String m7482a() {
        PackageInfo packageInfo;
        String str = f16594b;
        if (str != null) {
            return str;
        }
        try {
            String packageName = C3504a.m7692a().m7690b().getPackageName();
            if (C3504a.m7692a().m7690b().getPackageManager().getPackageInfo(C3504a.m7692a().m7690b().getPackageName(), 0) != null) {
                packageName = packageName + packageInfo.versionName;
            }
            String str2 = Build.BRAND;
            str2 = "other";
            if (!TextUtils.isEmpty(str2)) {
            }
            m7481a(packageName + "_" + str2);
            return f16594b;
        } catch (Exception e) {
            C3484a.m7777d(f16593a, "getUserAgent() " + e.toString());
            return null;
        }
    }

    /* renamed from: a */
    private static void m7481a(String str) {
        f16594b = str;
    }
}
