package com.tencent.smtt.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Build.VERSION;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.sdk.TbsShareManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

public class a {
    public static int a(android.content.Context r3, java.io.File r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x001a }
        r2 = 20;	 Catch:{ Exception -> 0x001a }
        if (r1 < r2) goto L_0x0014;	 Catch:{ Exception -> 0x001a }
    L_0x0007:
        r1 = com.tencent.smtt.sdk.TbsExtensionFunctionManager.getInstance();	 Catch:{ Exception -> 0x001a }
        r2 = "disable_get_apk_version_switch.txt";	 Catch:{ Exception -> 0x001a }
        r1 = r1.canUseFunction(r3, r2);	 Catch:{ Exception -> 0x001a }
        r1 = r1 ^ 1;	 Catch:{ Exception -> 0x001a }
        goto L_0x0015;	 Catch:{ Exception -> 0x001a }
    L_0x0014:
        r1 = 0;	 Catch:{ Exception -> 0x001a }
    L_0x0015:
        r0 = a(r3, r4, r1);	 Catch:{ Exception -> 0x001a }
        goto L_0x0021;
    L_0x001a:
        r3 = "ApkUtil";
        r4 = "getApkVersion Failed";
        com.tencent.smtt.utils.TbsLog.i(r3, r4);
    L_0x0021:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.a.a(android.content.Context, java.io.File):int");
    }

    public static int a(Context context, File file, boolean z) {
        int i = 0;
        if (file != null) {
            try {
                if (file.exists()) {
                    boolean contains = file.getName().contains("tbs.org");
                    boolean contains2 = file.getName().contains("x5.tbs.decouple");
                    if (contains || contains2) {
                        int a = a(contains2, file);
                        if (a > 0) {
                            return a;
                        }
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                            if (!file.getAbsolutePath().contains(context.getApplicationInfo().packageName)) {
                                return 0;
                            }
                        }
                    }
                    Object obj = ((VERSION.SDK_INT == 23 || VERSION.SDK_INT == 25) && Build.MANUFACTURER.toLowerCase().contains("mi")) ? 1 : null;
                    TbsPVConfig.releaseInstance();
                    int readApk = TbsPVConfig.getInstance(context).getReadApk();
                    if (readApk == 1) {
                        z = false;
                        obj = null;
                    } else if (readApk == 2) {
                        return 0;
                    }
                    if (z || r2 != null) {
                        int b = b(file);
                        if (b > 0) {
                            return b;
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (file != null && file.exists()) {
            try {
                PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 1);
                if (packageArchiveInfo != null) {
                    i = packageArchiveInfo.versionCode;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return -1;
            }
        }
        return i;
    }

    private static int a(boolean r4, java.io.File r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = r5.getParentFile();	 Catch:{ Exception -> 0x005f }
        if (r5 == 0) goto L_0x005f;	 Catch:{ Exception -> 0x005f }
    L_0x0006:
        r5 = r5.listFiles();	 Catch:{ Exception -> 0x005f }
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x005f }
        r0.<init>();	 Catch:{ Exception -> 0x005f }
        r4 = a(r4);	 Catch:{ Exception -> 0x005f }
        r0.append(r4);	 Catch:{ Exception -> 0x005f }
        r4 = "(.*)";	 Catch:{ Exception -> 0x005f }
        r0.append(r4);	 Catch:{ Exception -> 0x005f }
        r4 = r0.toString();	 Catch:{ Exception -> 0x005f }
        r4 = java.util.regex.Pattern.compile(r4);	 Catch:{ Exception -> 0x005f }
        r0 = r5.length;	 Catch:{ Exception -> 0x005f }
        r1 = 0;	 Catch:{ Exception -> 0x005f }
    L_0x0025:
        if (r1 >= r0) goto L_0x005f;	 Catch:{ Exception -> 0x005f }
    L_0x0027:
        r2 = r5[r1];	 Catch:{ Exception -> 0x005f }
        r3 = r2.getName();	 Catch:{ Exception -> 0x005f }
        r3 = r4.matcher(r3);	 Catch:{ Exception -> 0x005f }
        r3 = r3.find();	 Catch:{ Exception -> 0x005f }
        if (r3 == 0) goto L_0x005c;	 Catch:{ Exception -> 0x005f }
    L_0x0037:
        r3 = r2.isFile();	 Catch:{ Exception -> 0x005f }
        if (r3 == 0) goto L_0x005c;	 Catch:{ Exception -> 0x005f }
    L_0x003d:
        r3 = r2.exists();	 Catch:{ Exception -> 0x005f }
        if (r3 == 0) goto L_0x005c;	 Catch:{ Exception -> 0x005f }
    L_0x0043:
        r4 = r2.getName();	 Catch:{ Exception -> 0x005f }
        r5 = r2.getName();	 Catch:{ Exception -> 0x005f }
        r0 = ".";	 Catch:{ Exception -> 0x005f }
        r5 = r5.lastIndexOf(r0);	 Catch:{ Exception -> 0x005f }
        r5 = r5 + 1;	 Catch:{ Exception -> 0x005f }
        r4 = r4.substring(r5);	 Catch:{ Exception -> 0x005f }
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ Exception -> 0x005f }
        return r4;
    L_0x005c:
        r1 = r1 + 1;
        goto L_0x0025;
    L_0x005f:
        r4 = -1;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.a.a(boolean, java.io.File):int");
    }

    public static String a(File file) {
        FileInputStream fileInputStream;
        Exception e;
        Throwable th;
        char[] cArr = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[32];
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
            try {
                int i;
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    i = 0;
                    if (read == -1) {
                        break;
                    }
                    instance.update(bArr, 0, read);
                }
                bArr = instance.digest();
                int i2 = 0;
                while (i < 16) {
                    byte b = bArr[i];
                    int i3 = i2 + 1;
                    cArr2[i2] = cArr[(b >>> 4) & 15];
                    i2 = i3 + 1;
                    cArr2[i3] = cArr[b & 15];
                    i++;
                }
                String str = new String(cArr2);
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return str;
            } catch (Exception e3) {
                e = e3;
                try {
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e22) {
                            e22.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStream = null;
            e.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
    }

    public static final String a(boolean z) {
        return b.d() ? z ? "x5.64.decouple.backup" : "x5.64.backup" : z ? "x5.decouple.backup" : "x5.backup";
    }

    public static boolean a(android.content.Context r4, java.io.File r5, long r6, int r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r5 == 0) goto L_0x002f;
    L_0x0003:
        r1 = r5.exists();
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        goto L_0x002f;
    L_0x000a:
        r1 = 0;
        r3 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1));
        if (r3 <= 0) goto L_0x0019;
    L_0x0010:
        r1 = r5.length();
        r3 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1));
        if (r3 == 0) goto L_0x0019;
    L_0x0018:
        return r0;
    L_0x0019:
        r6 = a(r4, r5);	 Catch:{ Exception -> 0x002f }
        if (r8 == r6) goto L_0x0020;	 Catch:{ Exception -> 0x002f }
    L_0x001f:
        return r0;	 Catch:{ Exception -> 0x002f }
    L_0x0020:
        r6 = 1;	 Catch:{ Exception -> 0x002f }
        r4 = com.tencent.smtt.utils.b.a(r4, r6, r5);	 Catch:{ Exception -> 0x002f }
        r5 = "3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a";	 Catch:{ Exception -> 0x002f }
        r4 = r5.equals(r4);	 Catch:{ Exception -> 0x002f }
        if (r4 != 0) goto L_0x002e;
    L_0x002d:
        return r0;
    L_0x002e:
        return r6;
    L_0x002f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.a.a(android.content.Context, java.io.File, long, int):boolean");
    }

    public static int b(java.io.File r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.utils.a.class;
        monitor-enter(r0);
        r1 = 0;
        r2 = new java.util.jar.JarFile;	 Catch:{ Exception -> 0x0060, all -> 0x005d }
        r2.<init>(r6);	 Catch:{ Exception -> 0x0060, all -> 0x005d }
        r6 = "assets/webkit/tbs.conf";	 Catch:{ Exception -> 0x005b }
        r6 = r2.getJarEntry(r6);	 Catch:{ Exception -> 0x005b }
        r6 = r2.getInputStream(r6);	 Catch:{ Exception -> 0x005b }
        r3 = new java.io.InputStreamReader;	 Catch:{ Exception -> 0x005b }
        r3.<init>(r6);	 Catch:{ Exception -> 0x005b }
        r6 = new java.io.BufferedReader;	 Catch:{ Exception -> 0x005b }
        r6.<init>(r3);	 Catch:{ Exception -> 0x005b }
    L_0x001d:
        r1 = r6.readLine();	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        if (r1 == 0) goto L_0x004a;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
    L_0x0023:
        r3 = "tbs_core_version";	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r3 = r1.contains(r3);	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        if (r3 == 0) goto L_0x001d;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
    L_0x002b:
        r3 = "=";	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r1 = r1.split(r3);	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        if (r1 == 0) goto L_0x001d;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
    L_0x0033:
        r3 = r1.length;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r4 = 2;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        if (r3 != r4) goto L_0x001d;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
    L_0x0037:
        r3 = 1;	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r1 = r1[r3];	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r1 = r1.trim();	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ Exception -> 0x0056, all -> 0x0051 }
        r6.close();	 Catch:{ Exception -> 0x0048 }
        r2.close();	 Catch:{ Exception -> 0x0048 }
    L_0x0048:
        monitor-exit(r0);	 Catch:{ all -> 0x006b }
        return r1;
    L_0x004a:
        r6.close();	 Catch:{ Exception -> 0x0070 }
    L_0x004d:
        r2.close();	 Catch:{ Exception -> 0x0070 }
        goto L_0x0070;
    L_0x0051:
        r1 = move-exception;
        r5 = r1;
        r1 = r6;
        r6 = r5;
        goto L_0x0074;
    L_0x0056:
        r1 = move-exception;
        r5 = r1;
        r1 = r6;
        r6 = r5;
        goto L_0x0062;
    L_0x005b:
        r6 = move-exception;
        goto L_0x0062;
    L_0x005d:
        r6 = move-exception;
        r2 = r1;
        goto L_0x0074;
    L_0x0060:
        r6 = move-exception;
        r2 = r1;
    L_0x0062:
        r6.printStackTrace();	 Catch:{ all -> 0x0073 }
        if (r1 == 0) goto L_0x006d;
    L_0x0067:
        r1.close();	 Catch:{ Exception -> 0x0070 }
        goto L_0x006d;
    L_0x006b:
        r6 = move-exception;
        goto L_0x007f;
    L_0x006d:
        if (r2 == 0) goto L_0x0070;
    L_0x006f:
        goto L_0x004d;
    L_0x0070:
        r6 = -1;
        monitor-exit(r0);	 Catch:{ all -> 0x006b }
        return r6;
    L_0x0073:
        r6 = move-exception;
    L_0x0074:
        if (r1 == 0) goto L_0x0079;
    L_0x0076:
        r1.close();	 Catch:{ Exception -> 0x007e }
    L_0x0079:
        if (r2 == 0) goto L_0x007e;	 Catch:{ Exception -> 0x007e }
    L_0x007b:
        r2.close();	 Catch:{ Exception -> 0x007e }
    L_0x007e:
        throw r6;	 Catch:{ all -> 0x006b }
    L_0x007f:
        monitor-exit(r0);	 Catch:{ all -> 0x006b }
        goto L_0x0082;
    L_0x0081:
        throw r6;
    L_0x0082:
        goto L_0x0081;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.a.b(java.io.File):int");
    }
}
