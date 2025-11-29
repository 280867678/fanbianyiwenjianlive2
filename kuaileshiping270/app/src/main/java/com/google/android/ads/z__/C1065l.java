package com.google.android.ads.z__;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* renamed from: com.google.android.ads.z__.l */
/* loaded from: classes8.dex */
public class C1065l {
    /* renamed from: a */
    public static String m998a(Context context, boolean z, String str) {
        C1046a aVar = new C1046a();
        if (!C1061h.m1007a(str)) {
            aVar.f1140a = str;
        } else if (z) {
            m999a(context, aVar);
        }
        m995b(context, aVar);
        m993c(context, aVar);
        return aVar.toString();
    }

    /* renamed from: a */
    private static void m999a(Context context, C1046a aVar) {
        try {
            byte[] a = m1000a(context);
            if (a != null) {
                aVar.f1140a = C1061h.m1006a(a);
            }
        } catch (Exception e) {
        }
    }

    /* renamed from: a */
    private static boolean m997a(File file) {
        try {
            if (file.exists()) {
                return file.canRead();
            }
            return false;
        } catch (SecurityException e) {
            return false;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:2|24|3|(2:5|(3:7|23|8))(2:9|(2:11|(2:13|(3:15|23|8))))|26|18|23|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b4, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b8, code lost:
        r0 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m1000a(android.content.Context r5) {
        /*
            r1 = 0
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.UnsupportedOperationException -> La9
            r2 = 8
            if (r0 < r2) goto L18
            java.lang.String r2 = r5.getPackageResourcePath()     // Catch: java.lang.UnsupportedOperationException -> La9
            java.io.File r0 = new java.io.File     // Catch: java.lang.UnsupportedOperationException -> La9
            r0.<init>(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            boolean r2 = m997a(r0)     // Catch: java.lang.UnsupportedOperationException -> La9
            if (r2 != 0) goto Lad
            r0 = r1
        L17:
            return r0
        L18:
            java.lang.String r2 = r5.getPackageName()     // Catch: java.lang.UnsupportedOperationException -> La9
            java.io.File r0 = new java.io.File     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            int r3 = r3.length()     // Catch: java.lang.UnsupportedOperationException -> La9
            int r3 = r3 + 14
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.UnsupportedOperationException -> La9
            r4.<init>(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = "/data/app/"
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r4 = ".apk"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = r3.toString()     // Catch: java.lang.UnsupportedOperationException -> La9
            r0.<init>(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            boolean r3 = m997a(r0)     // Catch: java.lang.UnsupportedOperationException -> La9
            if (r3 != 0) goto Lad
            java.io.File r0 = new java.io.File     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            int r3 = r3.length()     // Catch: java.lang.UnsupportedOperationException -> La9
            int r3 = r3 + 22
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.UnsupportedOperationException -> La9
            r4.<init>(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = "/data/app_private/"
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r4 = ".apk"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = r3.toString()     // Catch: java.lang.UnsupportedOperationException -> La9
            r0.<init>(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            boolean r3 = m997a(r0)     // Catch: java.lang.UnsupportedOperationException -> La9
            if (r3 != 0) goto Lad
            java.io.File r0 = new java.io.File     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = java.lang.String.valueOf(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            int r3 = r3.length()     // Catch: java.lang.UnsupportedOperationException -> La9
            int r3 = r3 + 16
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.UnsupportedOperationException -> La9
            r4.<init>(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = "/system/app/"
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.StringBuilder r2 = r3.append(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r3 = ".apk"
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.UnsupportedOperationException -> La9
            java.lang.String r2 = r2.toString()     // Catch: java.lang.UnsupportedOperationException -> La9
            r0.<init>(r2)     // Catch: java.lang.UnsupportedOperationException -> La9
            boolean r2 = m997a(r0)     // Catch: java.lang.UnsupportedOperationException -> La9
            if (r2 != 0) goto Lad
            r0 = r1
            goto L17
        La9:
            r0 = move-exception
            r0 = r1
            goto L17
        Lad:
            byte[] r0 = m994b(r0)     // Catch: java.security.NoSuchAlgorithmException -> Lb3 java.io.IOException -> Lb7
            goto L17
        Lb3:
            r0 = move-exception
            r0 = r1
            goto L17
        Lb7:
            r0 = move-exception
            r0 = r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.ads.z__.C1065l.m1000a(android.content.Context):byte[]");
    }

    /* renamed from: b */
    private static PackageInfo m996b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    /* renamed from: b */
    private static void m995b(Context context, C1046a aVar) {
        try {
            PackageInfo b = m996b(context);
            if (b != null) {
                aVar.f1141b = b.versionCode;
                if (b.versionName != null) {
                    aVar.f1142c = b.versionName;
                } else {
                    aVar.f1142c = "";
                }
            }
        } catch (Exception e) {
        }
    }

    /* renamed from: b */
    private static byte[] m994b(File file) {
        Throwable th;
        FileInputStream fileInputStream = null;
        byte[] bArr = new byte[16384];
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            fileInputStream = new FileInputStream(file);
            try {
                for (int read = fileInputStream.read(bArr); read != -1; read = fileInputStream.read(bArr)) {
                    messageDigest.update(bArr, 0, read);
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return messageDigest.digest();
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    private static void m993c(Context context, C1046a aVar) {
        try {
            String packageName = context.getPackageName();
            String installerPackageName = context.getPackageManager().getInstallerPackageName(packageName);
            if (installerPackageName == null) {
                installerPackageName = "unknown";
            }
            aVar.f1143d = packageName;
            aVar.f1144e = installerPackageName;
        } catch (Exception e) {
        }
    }
}
