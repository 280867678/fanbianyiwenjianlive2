package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* renamed from: com.xiaomi.push.dp */
/* loaded from: classes2.dex */
public class C6416dp extends AbstractC6417dq {

    /* renamed from: a */
    private String f24274a;

    public C6416dp(Context context, int i, String str) {
        super(context, i);
        this.f24274a = str;
    }

    /* renamed from: a */
    private String[] m2259a() {
        if (TextUtils.isEmpty(this.f24274a)) {
            return null;
        }
        String b = C6344bj.m2528b(this.f24274a);
        if (!TextUtils.isEmpty(b)) {
            return b.contains(",") ? b.split(",") : new String[]{b};
        }
        return null;
    }

    @Override // com.xiaomi.push.AbstractC6417dq, com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public EnumC6546hh mo26299a() {
        return EnumC6546hh.AppIsInstalled;
    }

    @Override // com.xiaomi.push.AbstractC6417dq, com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a  reason: collision with other method in class */
    public String mo26299a() {
        return "24";
    }

    @Override // com.xiaomi.push.AbstractC6417dq
    /* renamed from: b */
    public String mo2252b() {
        String str;
        String[] a = m2259a();
        if (a == null || a.length <= 0) {
            return null;
        }
        PackageManager packageManager = this.f24276a.getPackageManager();
        StringBuilder sb = new StringBuilder();
        for (String str2 : a) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str2, 16384);
                if (packageInfo != null) {
                    if (sb.length() > 0) {
                        sb.append(";");
                    }
                    try {
                        str = packageManager.getInstallerPackageName(str2);
                    } catch (IllegalArgumentException unused) {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = "null";
                    }
                    sb.append(packageInfo.applicationInfo.loadLabel(packageManager).toString());
                    sb.append(",");
                    sb.append(packageInfo.packageName);
                    sb.append(",");
                    sb.append(packageInfo.versionName);
                    sb.append(",");
                    sb.append(packageInfo.versionCode);
                    sb.append(",");
                    sb.append(packageInfo.firstInstallTime);
                    sb.append(",");
                    sb.append(packageInfo.lastUpdateTime);
                    sb.append(",");
                    sb.append(str);
                }
            } catch (Exception unused2) {
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }
}
