package com.amap.api.p213a.p214a;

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

/* renamed from: com.amap.api.a.a.fz */
/* loaded from: classes.dex */
public class AppInfo {

    /* renamed from: a */
    static String f9797a = null;

    /* renamed from: b */
    static boolean f9798b = false;

    /* renamed from: c */
    private static String f9799c = "";

    /* renamed from: d */
    private static String f9800d = "";

    /* renamed from: e */
    private static String f9801e = "";

    /* renamed from: f */
    private static String f9802f = "";

    /* renamed from: a */
    private static boolean m15059a(String str) {
        char[] charArray;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c : str.toCharArray()) {
            if (('A' > c || c > 'z') && (('0' > c || c > ':') && c != '.')) {
                try {
                    SDKLogHandler.m14810b(C2109gm.m14891a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15062a() {
        try {
            if (f9798b) {
                return true;
            }
            if (m15059a(f9797a)) {
                f9798b = true;
                return true;
            } else if (!TextUtils.isEmpty(f9797a)) {
                f9798b = false;
                f9797a = null;
                return false;
            } else if (m15059a(f9800d)) {
                f9798b = true;
                return true;
            } else if (TextUtils.isEmpty(f9800d)) {
                return true;
            } else {
                f9798b = false;
                f9800d = null;
                return false;
            }
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    public static String m15061a(Context context) {
        try {
            return m15051h(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f9802f;
        }
    }

    /* renamed from: b */
    public static String m15058b(Context context) {
        try {
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "AI", "gAN");
        }
        if (!"".equals(f9799c)) {
            return f9799c;
        }
        PackageManager packageManager = context.getPackageManager();
        f9799c = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f9799c;
    }

    /* renamed from: c */
    public static String m15056c(Context context) {
        try {
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "AI", "gpck");
        }
        if (f9800d != null && !"".equals(f9800d)) {
            return f9800d;
        }
        f9800d = context.getPackageName();
        if (!m15059a(f9800d)) {
            f9800d = context.getPackageName();
        }
        return f9800d;
    }

    /* renamed from: d */
    public static String m15055d(Context context) {
        try {
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "AI", "gAV");
        }
        if (!"".equals(f9801e)) {
            return f9801e;
        }
        f9801e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f9801e;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public static String m15054e(Context context) {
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
            if (m15059a(str)) {
                str = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f9800d)) {
                str = m15056c(context);
            }
            stringBuffer.append(str);
            f9797a = stringBuffer.toString();
            return f9797a;
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "AI", "gsp");
            return f9797a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m15060a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            f9802f = str;
            if (context != null) {
                m15057b(context, str);
            }
        }
    }

    /* renamed from: f */
    public static String m15053f(Context context) {
        try {
            return m15051h(context);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "AI", "gKy");
            return f9802f;
        }
    }

    /* renamed from: b */
    private static void m15057b(final Context context, final String str) {
        SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.fz.1
            @Override // java.lang.Runnable
            public void run() {
                Throwable th;
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        File file = new File(Log.m14822c(context, "k.store"));
                        if (!file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            fileOutputStream2.write(C2109gm.m14882a(str));
                            fileOutputStream2.close();
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            try {
                                BasicLogHandler.m14831a(th, "AI", "stf");
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Throwable th3) {
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable th4) {
                                        th4.printStackTrace();
                                    }
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        });
    }

    /* renamed from: g */
    private static String m15052g(Context context) {
        Throwable th;
        File file = new File(Log.m14822c(context, "k.store"));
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
            String a = C2109gm.m14878a(bArr);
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
                BasicLogHandler.m14831a(th, "AI", "gKe");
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
    private static String m15051h(Context context) throws PackageManager.NameNotFoundException {
        String str = f9802f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null) {
                return f9802f;
            }
            f9802f = applicationInfo.metaData.getString("com.amap.api.v2.apikey");
            if (f9802f == null) {
                f9802f = m15052g(context);
            }
        }
        return f9802f;
    }
}
