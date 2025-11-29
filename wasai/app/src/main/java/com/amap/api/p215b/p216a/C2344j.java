package com.amap.api.p215b.p216a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: AppInfo.java */
/* renamed from: com.amap.api.b.a.j */
/* loaded from: classes.dex */
public class C2344j {

    /* renamed from: a */
    static String f11302a = null;

    /* renamed from: b */
    static boolean f11303b = false;

    /* renamed from: c */
    private static String f11304c = "";

    /* renamed from: d */
    private static String f11305d = "";

    /* renamed from: e */
    private static String f11306e = "";

    /* renamed from: f */
    private static String f11307f = "";

    /* renamed from: a */
    private static boolean m13234a(String str) {
        char[] charArray;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c : str.toCharArray()) {
            if (('A' > c || c > 'z') && (('0' > c || c > ':') && c != '.')) {
                try {
                    C2226ae.m13667b(C2369s.m13094a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13236a() {
        try {
            if (f11303b) {
                return true;
            }
            if (m13234a(f11302a)) {
                f11303b = true;
                return true;
            } else if (!TextUtils.isEmpty(f11302a)) {
                f11303b = false;
                f11302a = null;
                return false;
            } else if (m13234a(f11305d)) {
                f11303b = true;
                return true;
            } else if (TextUtils.isEmpty(f11305d)) {
                return true;
            } else {
                f11303b = false;
                f11305d = null;
                return false;
            }
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    public static String m13235a(Context context) {
        try {
            return m13227h(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f11307f;
        }
    }

    /* renamed from: b */
    public static String m13233b(Context context) {
        try {
        } catch (Throwable th) {
            C2222ab.m13687a(th, "AI", "gAN");
        }
        if (!"".equals(f11304c)) {
            return f11304c;
        }
        PackageManager packageManager = context.getPackageManager();
        f11304c = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f11304c;
    }

    /* renamed from: c */
    public static String m13232c(Context context) {
        try {
        } catch (Throwable th) {
            C2222ab.m13687a(th, "AI", "gpck");
        }
        if (f11305d != null && !"".equals(f11305d)) {
            return f11305d;
        }
        f11305d = context.getPackageName();
        if (!m13234a(f11305d)) {
            f11305d = context.getPackageName();
        }
        return f11305d;
    }

    /* renamed from: d */
    public static String m13231d(Context context) {
        try {
        } catch (Throwable th) {
            C2222ab.m13687a(th, "AI", "gAV");
        }
        if (!"".equals(f11306e)) {
            return f11306e;
        }
        f11306e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f11306e;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public static String m13230e(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] digest = MessageDigest.getInstance("SHA1").digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                String upperCase = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            String str = packageInfo.packageName;
            if (m13234a(str)) {
                str = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f11305d)) {
                str = m13232c(context);
            }
            stringBuffer.append(str);
            f11302a = stringBuffer.toString();
            return f11302a;
        } catch (Throwable th) {
            C2222ab.m13687a(th, "AI", "gsp");
            return f11302a;
        }
    }

    /* renamed from: f */
    public static String m13229f(Context context) {
        try {
            return m13227h(context);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "AI", "gKy");
            return f11307f;
        }
    }

    /* renamed from: g */
    private static String m13228g(Context context) {
        Throwable th;
        File file = new File(C2223ac.m13678c(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String a = C2369s.m13081a(bArr);
            if (a.length() != 32) {
                a = "";
            }
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            return a;
        } catch (Throwable th4) {
            th = th4;
            try {
                C2222ab.m13687a(th, "AI", "gKe");
                if (file.exists()) {
                    file.delete();
                }
                if (fileInputStream == null) {
                    return "";
                }
                try {
                    fileInputStream.close();
                    return "";
                } catch (Throwable th5) {
                    th5.printStackTrace();
                    return "";
                }
            } catch (Throwable th6) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th7) {
                        th7.printStackTrace();
                    }
                }
                throw th6;
            }
        }
    }

    /* renamed from: h */
    private static String m13227h(Context context) throws PackageManager.NameNotFoundException {
        String str = f11307f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null) {
                return f11307f;
            }
            f11307f = applicationInfo.metaData.getString("com.amap.api.v2.apikey");
            if (f11307f == null) {
                f11307f = m13228g(context);
            }
        }
        return f11307f;
    }
}
