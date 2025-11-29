package com.huawei.hms.p331i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.text.TextUtils;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.i.i */
/* loaded from: classes.dex */
public class PackageManagerHelper {

    /* renamed from: a */
    private final PackageManager f16035a;

    /* compiled from: PackageManagerHelper.java */
    /* renamed from: com.huawei.hms.i.i$a */
    /* loaded from: classes.dex */
    public enum EnumC3418a {
        ENABLED,
        DISABLED,
        NOT_INSTALLED
    }

    public PackageManagerHelper(Context context) {
        this.f16035a = context.getPackageManager();
    }

    /* renamed from: a */
    public EnumC3418a m8248a(String str) {
        if (TextUtils.isEmpty(str)) {
            return EnumC3418a.NOT_INSTALLED;
        }
        try {
            if (this.f16035a.getApplicationInfo(str, 0).enabled) {
                return EnumC3418a.ENABLED;
            }
            return EnumC3418a.DISABLED;
        } catch (PackageManager.NameNotFoundException unused) {
            return EnumC3418a.NOT_INSTALLED;
        }
    }

    /* renamed from: b */
    public int m8246b(String str) {
        try {
            PackageInfo packageInfo = this.f16035a.getPackageInfo(str, 16);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* renamed from: c */
    public String m8245c(String str) {
        try {
            PackageInfo packageInfo = this.f16035a.getPackageInfo(str, 16);
            return (packageInfo == null || packageInfo.versionName == null) ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* renamed from: d */
    public String m8244d(String str) {
        byte[] e = m8243e(str);
        if (e == null || e.length == 0) {
            return null;
        }
        return HEX.m8290b(SHA256.m8234a(e), true);
    }

    /* renamed from: e */
    private byte[] m8243e(String str) {
        try {
            PackageInfo packageInfo = this.f16035a.getPackageInfo(str, 64);
            if (!(packageInfo == null || packageInfo.signatures == null || packageInfo.signatures.length <= 0)) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e) {
            HMSLog.m7975d("PackageManagerHelper", "Failed to get application signature certificate fingerprint." + e.getMessage());
        }
        HMSLog.m7975d("PackageManagerHelper", "Failed to get application signature certificate fingerprint.");
        return new byte[0];
    }

    /* renamed from: a */
    public boolean m8247a(String str, String str2) {
        try {
            PackageInfo packageInfo = this.f16035a.getPackageInfo(str, 8);
            if (!(packageInfo == null || packageInfo.providers == null)) {
                for (ProviderInfo providerInfo : packageInfo.providers) {
                    if (str2.equals(providerInfo.authority)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
