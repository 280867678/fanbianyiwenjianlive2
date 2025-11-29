package com.huawei.p290a.p291a.p292a.p297b.p298a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.List;

/* renamed from: com.huawei.a.a.a.b.a.g */
/* loaded from: classes.dex */
public class C3169g {

    /* renamed from: a */
    private static final String f15212a = "g";

    /* renamed from: a */
    public static boolean m9505a(String str) {
        PackageManager packageManager;
        Context a = C3165c.m9518a();
        if (!(a == null || (packageManager = a.getPackageManager()) == null)) {
            try {
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
                if (installedApplications != null) {
                    for (ApplicationInfo applicationInfo : installedApplications) {
                        if (applicationInfo.packageName.equals(str)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
                C3168f.m9506d(f15212a, "exception");
            } catch (Throwable unused2) {
                C3168f.m9506d(f15212a, "throwable");
            }
        }
        return false;
    }

    /* renamed from: b */
    public static String m9504b(String str) {
        Context a = C3165c.m9518a();
        if (a == null) {
            return "";
        }
        try {
            return a.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String str2 = f15212a;
            C3168f.m9506d(str2, "getVersion NameNotFoundException : " + e.getMessage());
            return "";
        } catch (Exception e2) {
            String str3 = f15212a;
            C3168f.m9506d(str3, "getVersion: " + e2.getMessage());
            return "";
        } catch (Throwable unused) {
            C3168f.m9506d(f15212a, "throwable");
            return "";
        }
    }
}
