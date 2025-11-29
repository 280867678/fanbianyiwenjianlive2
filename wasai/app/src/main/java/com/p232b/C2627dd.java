package com.p232b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Locale;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: AppInfo.java */
/* renamed from: com.b.dd */
/* loaded from: classes.dex */
public final class C2627dd {

    /* renamed from: a */
    static String f13108a = null;

    /* renamed from: b */
    static boolean f13109b = false;

    /* renamed from: c */
    private static String f13110c = "";

    /* renamed from: d */
    private static String f13111d = "";

    /* renamed from: e */
    private static String f13112e = "";

    /* renamed from: f */
    private static String f13113f = "";

    /* renamed from: a */
    public static String m11860a(Context context) {
        try {
            return m11850h(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f13113f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m11859a(final Context context, final String str) {
        if (!TextUtils.isEmpty(str)) {
            f13113f = str;
            if (context != null) {
                C2664k.m11670d().submit(new Runnable() { // from class: com.b.dd.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Throwable th;
                        FileOutputStream fileOutputStream = null;
                        try {
                            File file = new File(C2661i.m11684c(context, "k.store"));
                            if (!file.getParentFile().exists()) {
                                file.getParentFile().mkdirs();
                            }
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                            try {
                                fileOutputStream2.write(C2653do.m11724a(str));
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = fileOutputStream2;
                                try {
                                    C2660h.m11693a(th, "AI", "stf");
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th4) {
                                            th4.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th5) {
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th6) {
                                            th6.printStackTrace();
                                        }
                                    }
                                    throw th5;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static void m11858a(String str) {
        f13111d = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m11861a() {
        if (f13109b) {
            return true;
        }
        if (m11856b(f13108a)) {
            f13109b = true;
            return true;
        } else if (!TextUtils.isEmpty(f13108a)) {
            f13109b = false;
            f13108a = null;
            return false;
        } else if (m11856b(f13111d)) {
            f13109b = true;
            return true;
        } else {
            if (!TextUtils.isEmpty(f13111d)) {
                f13109b = false;
                f13111d = null;
                return false;
            }
            return true;
        }
    }

    /* renamed from: b */
    public static String m11857b(Context context) {
        try {
        } catch (Throwable th) {
            C2660h.m11693a(th, "AI", "gAN");
        }
        if (!"".equals(f13110c)) {
            return f13110c;
        }
        PackageManager packageManager = context.getPackageManager();
        f13110c = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f13110c;
    }

    /* renamed from: b */
    private static boolean m11856b(String str) {
        char[] charArray;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c : str.toCharArray()) {
            if (('A' > c || c > 'z') && (('0' > c || c > ':') && c != '.')) {
                try {
                    C2664k.m11673b(C2653do.m11719b(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static String m11855c(Context context) {
        try {
        } catch (Throwable th) {
            C2660h.m11693a(th, "AI", "gpck");
        }
        if (f13111d != null && !"".equals(f13111d)) {
            return f13111d;
        }
        String packageName = context.getPackageName();
        f13111d = packageName;
        if (!m11856b(packageName)) {
            f13111d = context.getPackageName();
        }
        return f13111d;
    }

    /* renamed from: d */
    public static String m11854d(Context context) {
        try {
        } catch (Throwable th) {
            C2660h.m11693a(th, "AI", "gAV");
        }
        if (!"".equals(f13112e)) {
            return f13112e;
        }
        f13112e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f13112e;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public static String m11853e(Context context) {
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
            if (m11856b(str)) {
                str = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f13111d)) {
                str = m11855c(context);
            }
            stringBuffer.append(str);
            String stringBuffer2 = stringBuffer.toString();
            f13108a = stringBuffer2;
            return stringBuffer2;
        } catch (Throwable th) {
            C2660h.m11693a(th, "AI", "gsp");
            return f13108a;
        }
    }

    /* renamed from: f */
    public static String m11852f(Context context) {
        try {
            return m11850h(context);
        } catch (Throwable th) {
            C2660h.m11693a(th, "AI", "gKy");
            return f13113f;
        }
    }

    /* renamed from: g */
    private static String m11851g(Context context) {
        Throwable th;
        File file = new File(C2661i.m11684c(context, "k.store"));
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
            String a = C2653do.m11720a(bArr);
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
                C2660h.m11693a(th, "AI", "gKe");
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
    private static String m11850h(Context context) throws PackageManager.NameNotFoundException {
        String str = f13113f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null) {
                return f13113f;
            }
            String string = applicationInfo.metaData.getString("com.amap.api.v2.apikey");
            f13113f = string;
            if (string == null) {
                f13113f = m11851g(context);
            }
        }
        return f13113f;
    }
}
