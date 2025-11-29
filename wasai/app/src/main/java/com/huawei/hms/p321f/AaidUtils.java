package com.huawei.hms.p321f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.aaid.p308b.TokenReq;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.HEX;
import com.huawei.hms.support.p344d.HMSLog;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.UUID;

/* renamed from: com.huawei.hms.f.m */
/* loaded from: classes.dex */
public class AaidUtils {
    /* renamed from: a */
    public static String m8983a(String str) {
        return m8979b(str + m8985a(32));
    }

    /* renamed from: b */
    private static String m8979b(String str) {
        String a = SHACoder.m8965a(str, "SHA-256");
        if (TextUtils.isEmpty(a) || a.length() != 64) {
            return UUID.randomUUID().toString();
        }
        return m8977c(a).toString();
    }

    /* renamed from: a */
    private static String m8985a(int i) {
        byte[] bArr = new byte[i];
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SecureRandom.getInstanceStrong().nextBytes(bArr);
            } catch (NoSuchAlgorithmException unused) {
                new SecureRandom().nextBytes(bArr);
            }
        } else {
            new SecureRandom().nextBytes(bArr);
        }
        return HEX.m8290b(bArr, false);
    }

    /* renamed from: c */
    private static UUID m8977c(String str) {
        return new UUID(m8976d(str.substring(0, 32)), m8976d(str.substring(32, 64)));
    }

    /* renamed from: d */
    private static long m8976d(String str) {
        return ((((Long.decode("0x" + str.substring(8, 16)).longValue() | (Long.decode("0x" + str.substring(0, 8)).longValue() << 16)) << 16) | Long.decode("0x" + str.substring(16, 24)).longValue()) << 16) | Long.decode("0x" + str.substring(24, 32)).longValue();
    }

    /* renamed from: a */
    public static String m8984a(Context context) {
        if (context == null) {
            HMSLog.m7975d("AaidUtils", "getSign failed because context is null.");
            return null;
        }
        for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(64)) {
            if (packageInfo.packageName.equals(context.getPackageName())) {
                return packageInfo.signatures[0].toCharsString();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static TokenReq m8981a(String str, String str2, Context context) {
        TokenReq bVar = new TokenReq();
        bVar.m9321a(context.getPackageName());
        if (TextUtils.isEmpty(str)) {
            bVar.m9319b(C3419n.m8225a(context));
        }
        if (TextUtils.isEmpty(str2)) {
            bVar.m9317d("HCM");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("push_client_self_info", 0);
        if (!m8982a("hasRequestAgreement", sharedPreferences)) {
            bVar.m9320a(true);
            sharedPreferences.edit().putBoolean("hasRequestAgreement", true).commit();
        } else {
            bVar.m9320a(false);
        }
        return bVar;
    }

    /* renamed from: b */
    public static synchronized String m8980b(Context context) {
        String str;
        synchronized (AaidUtils.class) {
            PushPreferences pVar = new PushPreferences(context, "aaid");
            if (pVar.m8966c("aaid")) {
                str = pVar.m8967b("aaid");
            } else {
                String packageName = context.getPackageName();
                String a = m8984a(context);
                str = m8983a(packageName + a);
                pVar.m8968a("aaid", str);
                pVar.m8969a("creationTime", Long.valueOf(System.currentTimeMillis()));
            }
        }
        return str;
    }

    /* renamed from: c */
    public static String m8978c(Context context) {
        PushPreferences pVar = new PushPreferences(context, "aaid");
        if (pVar.m8966c("aaid")) {
            return pVar.m8967b("aaid");
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m8982a(String str, SharedPreferences sharedPreferences) {
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }
}
