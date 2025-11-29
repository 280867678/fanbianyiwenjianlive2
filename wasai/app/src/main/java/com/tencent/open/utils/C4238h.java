package com.tencent.open.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4195f;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.h */
/* loaded from: classes.dex */
public class C4238h {
    /* renamed from: a */
    public static String m5484a(int i) {
        if (i == 10103) {
            return "shareToQQ";
        }
        if (i == 10104) {
            return "shareToQzone";
        }
        if (i == 10105) {
            return "addToQQFavorites";
        }
        if (i == 10106) {
            return "sendToMyComputer";
        }
        if (i == 10107) {
            return "shareToTroopBar";
        }
        if (i == 11101) {
            return "action_login";
        }
        if (i == 10100) {
            return "action_request";
        }
        return null;
    }

    /* renamed from: a */
    public static String m5481a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m5477a(String str, String str2) {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str != null && str2 == null) {
            return 1;
        }
        if (str == null && str2 != null) {
            return -1;
        }
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int i = 0;
        while (i < split.length && i < split2.length) {
            try {
                int parseInt = Integer.parseInt(split[i]);
                int parseInt2 = Integer.parseInt(split2[i]);
                if (parseInt < parseInt2) {
                    return -1;
                }
                if (parseInt > parseInt2) {
                    return 1;
                }
                i++;
            } catch (NumberFormatException unused) {
                return str.compareTo(str2);
            }
        }
        if (split.length > i) {
            return 1;
        }
        return split2.length > i ? -1 : 0;
    }

    /* renamed from: a */
    public static boolean m5480a(Context context, String str, String str2) {
        C4195f.m5597a("openSDK_LOG.SystemUtils", "OpenUi, validateAppSignatureForPackage");
        try {
            for (Signature signature : context.getPackageManager().getPackageInfo(str, 64).signatures) {
                if (C4244k.m5439f(signature.toCharsString()).equals(str2)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m5475b(Context context, String str) {
        C4195f.m5597a("openSDK_LOG.SystemUtils", "OpenUi, getSignValidString");
        String str2 = "";
        try {
            String packageName = context.getPackageName();
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures;
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(signatureArr[0].toByteArray());
            String a = C4244k.m5455a(instance.digest());
            instance.reset();
            C4195f.m5597a("openSDK_LOG.SystemUtils", "-->sign: " + a);
            instance.update(C4244k.m5435i(packageName + "_" + a + "_" + str + ""));
            str2 = C4244k.m5455a(instance.digest());
            instance.reset();
            StringBuilder sb = new StringBuilder();
            sb.append("-->signEncryped: ");
            sb.append(str2);
            C4195f.m5597a("openSDK_LOG.SystemUtils", sb.toString());
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            C4195f.m5593b("openSDK_LOG.SystemUtils", "OpenUi, getSignValidString error", e);
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m5482a(Context context, Intent intent) {
        return (context == null || intent == null || context.getPackageManager().queryIntentActivities(intent, 0).size() == 0) ? false : true;
    }

    /* renamed from: a */
    public static String m5483a(Context context) {
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    /* renamed from: c */
    public static int m5474c(Context context, String str) {
        return m5477a(m5481a(context, "com.tencent.mobileqq"), str);
    }

    /* renamed from: d */
    public static int m5473d(Context context, String str) {
        return m5477a(m5481a(context, Constants.PACKAGE_TIM), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.SuppressLint({"SdCardPath"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m5476a(java.lang.String r9, java.lang.String r10, int r11) {
        /*
            java.lang.String r0 = "openSDK_LOG.SystemUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "-->extractSecureLib, libName: "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            com.tencent.open.p413a.C4195f.m5591c(r0, r1)
            android.content.Context r0 = com.tencent.open.utils.C4234e.m5503a()
            r1 = 0
            if (r0 != 0) goto L_0x0025
            java.lang.String r9 = "openSDK_LOG.SystemUtils"
            java.lang.String r10 = "-->extractSecureLib, global context is null. "
            com.tencent.open.p413a.C4195f.m5591c(r9, r10)
            return r1
        L_0x0025:
            java.lang.String r2 = "secure_lib"
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r1)
            java.io.File r3 = new java.io.File
            java.io.File r4 = r0.getFilesDir()
            r3.<init>(r4, r10)
            boolean r4 = r3.exists()
            r5 = 1
            if (r4 != 0) goto L_0x0050
            java.io.File r4 = r3.getParentFile()
            if (r4 == 0) goto L_0x0077
            boolean r4 = r4.mkdirs()
            if (r4 == 0) goto L_0x0077
            r3.createNewFile()     // Catch: IOException -> 0x004b
            goto L_0x0077
        L_0x004b:
            r3 = move-exception
            r3.printStackTrace()
            goto L_0x0077
        L_0x0050:
            java.lang.String r3 = "version"
            int r3 = r2.getInt(r3, r1)
            java.lang.String r4 = "openSDK_LOG.SystemUtils"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "-->extractSecureLib, libVersion: "
            r6.append(r7)
            r6.append(r11)
            java.lang.String r7 = " | oldVersion: "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            com.tencent.open.p413a.C4195f.m5591c(r4, r6)
            if (r11 != r3) goto L_0x0077
            return r5
        L_0x0077:
            r3 = 0
            android.content.res.AssetManager r4 = r0.getAssets()     // Catch: all -> 0x00a7, Exception -> 0x00aa
            java.io.InputStream r9 = r4.open(r9)     // Catch: all -> 0x00a7, Exception -> 0x00aa
            java.io.FileOutputStream r3 = r0.openFileOutput(r10, r1)     // Catch: all -> 0x00a0, Exception -> 0x00a2
            m5479a(r9, r3)     // Catch: all -> 0x00a0, Exception -> 0x00a2
            android.content.SharedPreferences$Editor r10 = r2.edit()     // Catch: all -> 0x00a0, Exception -> 0x00a2
            java.lang.String r0 = "version"
            r10.putInt(r0, r11)     // Catch: all -> 0x00a0, Exception -> 0x00a2
            r10.commit()     // Catch: all -> 0x00a0, Exception -> 0x00a2
            if (r9 == 0) goto L_0x009a
            r9.close()     // Catch: IOException -> 0x0099
            goto L_0x009a
        L_0x0099:
        L_0x009a:
            if (r3 == 0) goto L_0x009f
            r3.close()     // Catch: IOException -> 0x009f
        L_0x009f:
            return r5
        L_0x00a0:
            r10 = move-exception
            goto L_0x00c4
        L_0x00a2:
            r10 = move-exception
            r8 = r3
            r3 = r9
            r9 = r8
            goto L_0x00ac
        L_0x00a7:
            r10 = move-exception
            r9 = r3
            goto L_0x00c4
        L_0x00aa:
            r10 = move-exception
            r9 = r3
        L_0x00ac:
            java.lang.String r11 = "openSDK_LOG.SystemUtils"
            java.lang.String r0 = "-->extractSecureLib, when copy lib execption."
            com.tencent.open.p413a.C4195f.m5593b(r11, r0, r10)     // Catch: all -> 0x00c0
            if (r3 == 0) goto L_0x00ba
            r3.close()     // Catch: IOException -> 0x00b9
            goto L_0x00ba
        L_0x00b9:
        L_0x00ba:
            if (r9 == 0) goto L_0x00bf
            r9.close()     // Catch: IOException -> 0x00bf
        L_0x00bf:
            return r1
        L_0x00c0:
            r10 = move-exception
            r8 = r3
            r3 = r9
            r9 = r8
        L_0x00c4:
            if (r9 == 0) goto L_0x00cb
            r9.close()     // Catch: IOException -> 0x00ca
            goto L_0x00cb
        L_0x00ca:
        L_0x00cb:
            if (r3 == 0) goto L_0x00d0
            r3.close()     // Catch: IOException -> 0x00d0
        L_0x00d0:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.utils.C4238h.m5476a(java.lang.String, java.lang.String, int):boolean");
    }

    /* renamed from: a */
    private static long m5479a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr, 0, bArr.length);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
                j += read;
            } else {
                C4195f.m5591c("openSDK_LOG.SystemUtils", "-->copy, copyed size is: " + j);
                return j;
            }
        }
    }

    /* renamed from: a */
    public static int m5478a(String str) {
        if ("shareToQQ".equals(str)) {
            return Constants.REQUEST_QQ_SHARE;
        }
        if ("shareToQzone".equals(str)) {
            return Constants.REQUEST_QZONE_SHARE;
        }
        if ("addToQQFavorites".equals(str)) {
            return Constants.REQUEST_QQ_FAVORITES;
        }
        if ("sendToMyComputer".equals(str)) {
            return Constants.REQUEST_SEND_TO_MY_COMPUTER;
        }
        if ("shareToTroopBar".equals(str)) {
            return Constants.REQUEST_SHARE_TO_TROOP_BAR;
        }
        if ("action_login".equals(str)) {
            return Constants.REQUEST_LOGIN;
        }
        if ("action_request".equals(str)) {
            return Constants.REQUEST_API;
        }
        return -1;
    }
}
