package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.services.p092s3.internal.Constants;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.xiaomi.push.cv */
/* loaded from: classes2.dex */
public class C16869cv extends AbstractC16870cw {

    /* renamed from: c */
    private String f52935c;

    public C16869cv(Context context, int i, String str) {
        super(context, i);
        this.f52935c = str;
    }

    /* renamed from: g */
    private String[] m21090g() {
        if (TextUtils.isEmpty(this.f52935c)) {
            return null;
        }
        String b = C16797ap.m21362b(this.f52935c);
        if (!TextUtils.isEmpty(b)) {
            return b.contains(C16737c.f52602r) ? b.split(C16737c.f52602r) : new String[]{b};
        }
        return null;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "24";
    }

    @Override // com.xiaomi.push.AbstractC16870cw
    /* renamed from: b */
    public String mo21082b() {
        String str;
        String[] g = m21090g();
        if (g == null || g.length <= 0) {
            return null;
        }
        PackageManager packageManager = this.f52937b.getPackageManager();
        StringBuilder sb = new StringBuilder();
        for (String str2 : g) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str2, 16384);
                if (packageInfo != null) {
                    if (sb.length() > 0) {
                        sb.append(C2794j.f5764b);
                    }
                    try {
                        str = packageManager.getInstallerPackageName(str2);
                    } catch (IllegalArgumentException unused) {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = Constants.f8361n;
                    }
                    sb.append(packageInfo.applicationInfo.loadLabel(packageManager).toString());
                    sb.append(C16737c.f52602r);
                    sb.append(packageInfo.packageName);
                    sb.append(C16737c.f52602r);
                    sb.append(packageInfo.versionName);
                    sb.append(C16737c.f52602r);
                    sb.append(packageInfo.versionCode);
                    sb.append(C16737c.f52602r);
                    sb.append(packageInfo.firstInstallTime);
                    sb.append(C16737c.f52602r);
                    sb.append(packageInfo.lastUpdateTime);
                    sb.append(C16737c.f52602r);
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

    @Override // com.xiaomi.push.AbstractC16870cw
    /* renamed from: c */
    public EnumC17024hh mo21081c() {
        return EnumC17024hh.AppIsInstalled;
    }
}
