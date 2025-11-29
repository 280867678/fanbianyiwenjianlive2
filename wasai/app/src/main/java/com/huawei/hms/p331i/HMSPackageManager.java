package com.huawei.hms.p331i;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.p332a.X509CertUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.security.cert.X509Certificate;
import java.util.List;

/* renamed from: com.huawei.hms.i.e */
/* loaded from: classes.dex */
public class HMSPackageManager {

    /* renamed from: a */
    private static HMSPackageManager f16026a;

    /* renamed from: b */
    private static final Object f16027b = new Object();

    /* renamed from: c */
    private final Context f16028c;

    /* renamed from: d */
    private final PackageManagerHelper f16029d;

    /* renamed from: e */
    private String f16030e;

    /* renamed from: f */
    private String f16031f;

    /* renamed from: g */
    private int f16032g;

    private HMSPackageManager(Context context) {
        this.f16028c = context;
        this.f16029d = new PackageManagerHelper(context);
    }

    /* renamed from: a */
    public static HMSPackageManager m8279a(Context context) {
        synchronized (f16027b) {
            if (f16026a == null) {
                if (context.getApplicationContext() != null) {
                    f16026a = new HMSPackageManager(context.getApplicationContext());
                } else {
                    f16026a = new HMSPackageManager(context);
                }
                f16026a.m8274d();
            }
        }
        return f16026a;
    }

    /* renamed from: a */
    public PackageManagerHelper.EnumC3418a m8281a() {
        if (TextUtils.isEmpty(this.f16030e) || TextUtils.isEmpty(this.f16031f)) {
            m8274d();
            return this.f16029d.m8248a(this.f16030e);
        }
        PackageManagerHelper.EnumC3418a a = this.f16029d.m8248a(this.f16030e);
        return (a != PackageManagerHelper.EnumC3418a.ENABLED || this.f16031f.equals(this.f16029d.m8244d(this.f16030e))) ? a : PackageManagerHelper.EnumC3418a.NOT_INSTALLED;
    }

    /* renamed from: d */
    private void m8274d() {
        Pair<String, String> e = m8273e();
        if (e == null) {
            HMSLog.m7975d("HMSPackageManager", "Failed to find HMS apk");
            return;
        }
        this.f16030e = (String) e.first;
        this.f16031f = (String) e.second;
        this.f16032g = this.f16029d.m8246b(m8277b());
        HMSLog.m7977b("HMSPackageManager", "Succeed to find HMS apk: " + this.f16030e + " version: " + this.f16032g);
    }

    /* renamed from: b */
    public String m8277b() {
        String str = this.f16030e;
        if (str != null) {
            return str;
        }
        return (PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(this.f16029d.m8248a("com.huawei.hwid")) || !this.f16029d.m8244d("com.huawei.hwid").equalsIgnoreCase("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05")) ? "com.huawei.hms" : "com.huawei.hwid";
    }

    /* renamed from: e */
    private Pair<String, String> m8273e() {
        List<ResolveInfo> queryIntentServices = this.f16028c.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
        if (queryIntentServices.size() == 0) {
            return null;
        }
        for (ResolveInfo resolveInfo : queryIntentServices) {
            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
            Bundle bundle = resolveInfo.serviceInfo.metaData;
            if (bundle == null) {
                HMSLog.m7975d("HMSPackageManager", "skip package " + str + " for metadata is null");
            } else if (!bundle.containsKey("hms_app_signer")) {
                HMSLog.m7975d("HMSPackageManager", "skip package " + str + " for no signer");
            } else if (!bundle.containsKey("hms_app_cert_chain")) {
                HMSLog.m7975d("HMSPackageManager", "skip package " + str + " for no cert chain");
            } else {
                String d = this.f16029d.m8244d(str);
                if (m8278a(str + ContainerUtils.FIELD_DELIMITER + d, bundle.getString("hms_app_signer"), bundle.getString("hms_app_cert_chain"))) {
                    return new Pair<>(str, d);
                }
                HMSLog.m7975d("HMSPackageManager", "checkSinger failed");
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m8278a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            HMSLog.m7975d("HMSPackageManager", "args is invalid");
            return false;
        }
        List<X509Certificate> b = X509CertUtil.m8305b(str3);
        if (b.size() == 0) {
            HMSLog.m7975d("HMSPackageManager", "certChain is empty");
            return false;
        } else if (!X509CertUtil.m8309a(X509CertUtil.m8316a(this.f16028c), b)) {
            HMSLog.m7975d("HMSPackageManager", "failed to verify cert chain");
            return false;
        } else {
            X509Certificate x509Certificate = b.get(b.size() - 1);
            if (!X509CertUtil.m8311a(x509Certificate, "Huawei CBG HMS")) {
                HMSLog.m7975d("HMSPackageManager", "CN is invalid");
                return false;
            } else if (!X509CertUtil.m8304b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                HMSLog.m7975d("HMSPackageManager", "OU is invalid");
                return false;
            } else if (X509CertUtil.m8303b(x509Certificate, str, str2)) {
                return true;
            } else {
                HMSLog.m7975d("HMSPackageManager", "signature is invalid: " + str);
                return false;
            }
        }
    }

    /* renamed from: a */
    public boolean m8280a(int i) {
        if (this.f16032g >= i) {
            return true;
        }
        this.f16032g = this.f16029d.m8246b(m8277b());
        return this.f16032g >= i;
    }

    /* renamed from: f */
    private boolean m8272f() {
        PackageManager packageManager = this.f16028c.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(m8277b(), 128).applicationInfo;
            if (applicationInfo != null && applicationInfo.metaData != null && applicationInfo.metaData.containsKey("com.huawei.hms.kit.api_level:hmscore") && (m8275c() >= 50000000 || m8275c() <= 19999999)) {
                HMSLog.m7977b("HMSPackageManager", "MinApkVersion is disabled.");
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7975d("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        }
        return true;
    }

    /* renamed from: b */
    public boolean m8276b(int i) {
        int c = m8275c();
        HMSLog.m7977b("HMSPackageManager", "current versionCode:" + c + ", minimum version requirements: " + i);
        return m8272f() && c < i;
    }

    /* renamed from: c */
    public int m8275c() {
        return this.f16029d.m8246b(m8277b());
    }
}
