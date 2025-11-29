package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˊ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0177 {

    /* renamed from: ˎ  reason: contains not printable characters */
    public static JSONObject f455 = null;

    /* renamed from: ˏ  reason: contains not printable characters */
    public static final String f456 = "1";

    /* renamed from: ˑ  reason: contains not printable characters */
    public static final String f457 = "2";

    /* renamed from: י  reason: contains not printable characters */
    public static final String f458 = "3";

    /* renamed from: ـ  reason: contains not printable characters */
    public static final String f459 = "4";

    /* renamed from: ٴ  reason: contains not printable characters */
    public static final String f460 = "5";

    /* renamed from: ᐧ  reason: contains not printable characters */
    public static final String f461 = "6";

    /* renamed from: ᴵ  reason: contains not printable characters */
    public static final String f462 = "7";

    /* renamed from: ʻ  reason: contains not printable characters */
    public PackageInfo f463;

    /* renamed from: ʼ  reason: contains not printable characters */
    public ApplicationInfo f464;

    /* renamed from: ʽ  reason: contains not printable characters */
    public Context f465;

    /* renamed from: ʾ  reason: contains not printable characters */
    public int f466;

    /* renamed from: ʿ  reason: contains not printable characters */
    public long f467;

    /* renamed from: ˆ  reason: contains not printable characters */
    public long f468;

    /* renamed from: ˈ  reason: contains not printable characters */
    public String f469;

    /* renamed from: ˉ  reason: contains not printable characters */
    public String f470;

    /* renamed from: ˊ  reason: contains not printable characters */
    public String f471;

    /* renamed from: ˋ  reason: contains not printable characters */
    public int f472;

    public C0177(ApplicationInfo applicationInfo, Context context) {
        this.f464 = applicationInfo;
        this.f465 = context;
    }

    public C0177(PackageInfo packageInfo, Context context) {
        this.f463 = packageInfo;
        this.f465 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1867() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("1", m1875());
            jSONObject.put("2", m1880());
            jSONObject.put("3", m1881());
            jSONObject.put("4", m1882());
            jSONObject.put("5", m1878());
            jSONObject.put("6", m1877());
            jSONObject.put("7", m1879());
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1868(int i) {
        this.f466 = i;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1869(long j) {
        this.f467 = j;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1870(String str) {
        this.f471 = str;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1871() {
        try {
            PackageInfo packageInfo = this.f463;
            if (packageInfo == null || packageInfo.applicationInfo == null) {
                ApplicationInfo applicationInfo = this.f464;
                if (applicationInfo != null) {
                    String charSequence = applicationInfo.loadLabel(this.f465.getPackageManager()).toString();
                    if (!TextUtils.isEmpty(charSequence)) {
                        return charSequence;
                    }
                }
            } else {
                String charSequence2 = this.f463.applicationInfo.loadLabel(this.f465.getPackageManager()).toString();
                if (!TextUtils.isEmpty(charSequence2)) {
                    return charSequence2;
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1872(int i) {
        this.f472 = i;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1873(long j) {
        this.f468 = j;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1874(String str) {
        this.f470 = str;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public String m1875() {
        return this.f471;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1876(String str) {
        this.f469 = str;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public long m1877() {
        return this.f467;
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public int m1878() {
        return this.f466;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public long m1879() {
        return this.f468;
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public String m1880() {
        return this.f470;
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    public String m1881() {
        return this.f469;
    }

    /* renamed from: ˊ  reason: contains not printable characters */
    public int m1882() {
        return this.f472;
    }

    /* renamed from: ˋ  reason: contains not printable characters */
    public void m1883() {
        PackageInfo packageInfo = this.f463;
        if (packageInfo == null && this.f464 == null) {
            return;
        }
        if (packageInfo == null) {
            try {
                if (this.f464 != null) {
                    this.f463 = this.f465.getPackageManager().getPackageInfo(this.f464.packageName, 0);
                }
            } catch (Exception unused) {
            }
        }
        PackageInfo packageInfo2 = this.f463;
        m1874(packageInfo2 == null ? this.f464.packageName : packageInfo2.packageName);
        PackageInfo packageInfo3 = this.f463;
        m1868((packageInfo3 == null ? this.f464 : packageInfo3.applicationInfo).flags & 1);
        m1870(m1871());
        PackageInfo packageInfo4 = this.f463;
        if (packageInfo4 == null) {
            return;
        }
        m1869(packageInfo4.firstInstallTime);
        m1873(this.f463.lastUpdateTime);
        m1876(this.f463.versionName);
        m1872(this.f463.versionCode);
    }

    /* renamed from: ˎ  reason: contains not printable characters */
    public void m1884() {
        PackageInfo packageInfo = this.f463;
        if (packageInfo == null && this.f464 == null) {
            return;
        }
        if (packageInfo == null) {
            try {
                if (this.f464 != null) {
                    this.f463 = this.f465.getPackageManager().getPackageInfo(this.f464.packageName, 0);
                }
            } catch (Exception unused) {
            }
        }
        PackageInfo packageInfo2 = this.f463;
        m1874(packageInfo2 == null ? this.f464.packageName : packageInfo2.packageName);
        PackageInfo packageInfo3 = this.f463;
        m1868((packageInfo3 == null ? this.f464 : packageInfo3.applicationInfo).flags & 1);
        PackageInfo packageInfo4 = this.f463;
        if (packageInfo4 == null) {
            return;
        }
        m1869(packageInfo4.firstInstallTime);
        m1873(this.f463.lastUpdateTime);
        m1876(this.f463.versionName);
        m1872(this.f463.versionCode);
    }
}
