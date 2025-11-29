package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.ba */
/* loaded from: classes6.dex */
public final class C1242ba {
    public static C1242ba OooO0OO;
    public String OooO00o;
    public String OooO0O0;

    public C1242ba() {
        String.format(Locale.getDefault(), "Flurry_Android_%d_%d.%d.%d%s%s", Integer.valueOf((int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE), 13, 1, 0, "", "");
    }

    public static synchronized C1242ba OooO00o() {
        C1242ba baVar;
        synchronized (C1242ba.class) {
            if (OooO0OO == null) {
                OooO0OO = new C1242ba();
            }
            baVar = OooO0OO;
        }
        return baVar;
    }

    public static String OooO0OO() {
        try {
            Context OooO00o = C1742p9.OooO00o();
            PackageInfo packageInfo = OooO00o.getPackageManager().getPackageInfo(OooO00o.getPackageName(), 0);
            if (packageInfo.versionName != null) {
                return packageInfo.versionName;
            }
            return packageInfo.versionCode != 0 ? Integer.toString(packageInfo.versionCode) : "Unknown";
        } catch (Throwable th) {
            C1779qa.OooO0Oo(6, "VersionProvider", "", th);
            return "Unknown";
        }
    }

    public final synchronized String OooO0O0() {
        if (!TextUtils.isEmpty(this.OooO00o)) {
            return this.OooO00o;
        } else if (!TextUtils.isEmpty(this.OooO0O0)) {
            return this.OooO0O0;
        } else {
            String OooO0OO2 = OooO0OO();
            this.OooO0O0 = OooO0OO2;
            return OooO0OO2;
        }
    }
}
