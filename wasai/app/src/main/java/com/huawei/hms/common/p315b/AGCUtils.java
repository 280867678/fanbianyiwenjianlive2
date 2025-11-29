package com.huawei.hms.common.p315b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.huawei.agconnect.p300a.AbstractC3177a;
import com.huawei.hms.p331i.C3416f;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.support.p344d.HMSLog;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.huawei.hms.common.b.a */
/* loaded from: classes.dex */
public class AGCUtils {
    /* renamed from: a */
    public static String m9179a(Context context) {
        if (m9176c(context)) {
            return m9178a(context, "client/app_id");
        }
        String str = null;
        try {
            str = AbstractC3177a.m9483a(context).mo9478a("client/app_id");
        } catch (NullPointerException unused) {
            HMSLog.m7975d("AGCUtils", "Get appId with AGConnectServicesConfig failed");
        }
        return !TextUtils.isEmpty(str) ? str : m9175d(context);
    }

    /* renamed from: b */
    public static String m9177b(Context context) {
        if (m9176c(context)) {
            return m9178a(context, "client/cp_id");
        }
        String str = null;
        try {
            str = AbstractC3177a.m9483a(context).mo9478a("client/cp_id");
        } catch (NullPointerException unused) {
            HMSLog.m7975d("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
        }
        return !TextUtils.isEmpty(str) ? str : m9174e(context);
    }

    /* renamed from: c */
    private static boolean m9176c(Context context) {
        return context.getPackageName().equals(HMSPackageManager.m8279a(context).m8277b());
    }

    /* renamed from: a */
    private static String m9178a(Context context, String str) {
        AbstractC3177a a = AbstractC3177a.m9483a(context);
        String str2 = "";
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = context.getResources().getAssets().open("agconnect-services.json");
                    a.mo9479a(inputStream);
                    str2 = a.mo9478a(str);
                } catch (NullPointerException e) {
                    HMSLog.m7975d("AGCUtils", "Get " + str + " with AGConnectServicesConfig failed: " + e);
                }
            } catch (IOException e2) {
                HMSLog.m7975d("AGCUtils", "Get " + str + " failed: " + e2);
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            HMSLog.m7975d("AGCUtils", "The " + str + " is null.");
            return "";
        } finally {
            C3416f.m8270a(inputStream);
        }
    }

    /* renamed from: d */
    private static String m9175d(Context context) {
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("com.huawei.hms.client.appid")) == null) {
                HMSLog.m7975d("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
                return "";
            }
            String valueOf = String.valueOf(obj);
            return valueOf.startsWith("appid=") ? valueOf.substring(6) : valueOf;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7975d("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        }
    }

    /* renamed from: e */
    private static String m9174e(Context context) {
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("com.huawei.hms.client.cpid")) == null) {
                HMSLog.m7977b("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
                return "";
            }
            String valueOf = String.valueOf(obj);
            return valueOf.startsWith("cpid=") ? valueOf.substring(5) : valueOf;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7975d("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            return "";
        }
    }
}
