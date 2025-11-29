package com.tencent.smtt.utils;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.slzhibo.library.analytics.AopConstants;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class b {
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = "";

    public static java.lang.String a() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.String;	 Catch:{ Exception -> 0x0010 }
        r1 = android.os.Build.MODEL;	 Catch:{ Exception -> 0x0010 }
        r2 = "UTF-8";	 Catch:{ Exception -> 0x0010 }
        r1 = r1.getBytes(r2);	 Catch:{ Exception -> 0x0010 }
        r2 = "ISO8859-1";	 Catch:{ Exception -> 0x0010 }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x0010 }
        return r0;
    L_0x0010:
        r0 = android.os.Build.MODEL;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.a():java.lang.String");
    }

    public static java.lang.String a(android.content.Context r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r0.getPackageName();	 Catch:{ Exception -> 0x0005 }
        goto L_0x0006;
    L_0x0005:
        r0 = 0;
    L_0x0006:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.a(android.content.Context):java.lang.String");
    }

    private static java.lang.String a(android.content.Context r4, java.io.File r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "AppUtil";
        r1 = 0;
        r4 = r4.getPackageManager();	 Catch:{ Exception -> 0x002f }
        r2 = r5.getAbsolutePath();	 Catch:{ Exception -> 0x002f }
        r3 = 65;	 Catch:{ Exception -> 0x002f }
        r4 = r4.getPackageArchiveInfo(r2, r3);	 Catch:{ Exception -> 0x002f }
        if (r4 == 0) goto L_0x0027;	 Catch:{ Exception -> 0x002f }
    L_0x0013:
        r2 = r4.signatures;	 Catch:{ Exception -> 0x002f }
        if (r2 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x002f }
    L_0x0017:
        r2 = r4.signatures;	 Catch:{ Exception -> 0x002f }
        r2 = r2.length;	 Catch:{ Exception -> 0x002f }
        if (r2 <= 0) goto L_0x0022;	 Catch:{ Exception -> 0x002f }
    L_0x001c:
        r4 = r4.signatures;	 Catch:{ Exception -> 0x002f }
        r2 = 0;	 Catch:{ Exception -> 0x002f }
        r4 = r4[r2];	 Catch:{ Exception -> 0x002f }
        goto L_0x0028;	 Catch:{ Exception -> 0x002f }
    L_0x0022:
        r4 = "[getSignatureFromApk] pkgInfo is not null BUT signatures is null!";	 Catch:{ Exception -> 0x002f }
        com.tencent.smtt.utils.TbsLog.w(r0, r4);	 Catch:{ Exception -> 0x002f }
    L_0x0027:
        r4 = r1;	 Catch:{ Exception -> 0x002f }
    L_0x0028:
        if (r4 == 0) goto L_0x0048;	 Catch:{ Exception -> 0x002f }
    L_0x002a:
        r1 = r4.toCharsString();	 Catch:{ Exception -> 0x002f }
        goto L_0x0048;
    L_0x002f:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r2 = "getSign ";
        r4.append(r2);
        r4.append(r5);
        r5 = "failed";
        r4.append(r5);
        r4 = r4.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r4);
    L_0x0048:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.a(android.content.Context, java.io.File):java.lang.String");
    }

    public static java.lang.String a(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r2.getPackageName();	 Catch:{ Exception -> 0x0025 }
        r2 = r2.getPackageManager();	 Catch:{ Exception -> 0x0025 }
        r1 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ Exception -> 0x0025 }
        r2 = r2.getApplicationInfo(r0, r1);	 Catch:{ Exception -> 0x0025 }
        r2 = r2.metaData;	 Catch:{ Exception -> 0x0025 }
        r2 = r2.get(r3);	 Catch:{ Exception -> 0x0025 }
        r2 = java.lang.String.valueOf(r2);	 Catch:{ Exception -> 0x0025 }
        r3 = java.lang.Integer.parseInt(r2);	 Catch:{ Exception -> 0x0026 }
        r3 = java.lang.Integer.toHexString(r3);	 Catch:{ Exception -> 0x0026 }
        r2 = java.lang.String.valueOf(r3);	 Catch:{ Exception -> 0x0026 }
        goto L_0x0026;
    L_0x0025:
        r2 = 0;
    L_0x0026:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.a(android.content.Context, java.lang.String):java.lang.String");
    }

    public static java.lang.String a(android.content.Context r5, boolean r6, java.io.File r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "AppUtil";
        r1 = "";
        if (r7 == 0) goto L_0x00b4;
    L_0x0006:
        r2 = r7.exists();
        if (r2 != 0) goto L_0x000e;
    L_0x000c:
        goto L_0x00b4;
    L_0x000e:
        if (r6 == 0) goto L_0x0056;
    L_0x0010:
        r6 = 0;
        r2 = 2;
        r2 = new byte[r2];	 Catch:{ Exception -> 0x003d, all -> 0x003a }
        r3 = new java.io.RandomAccessFile;	 Catch:{ Exception -> 0x003d, all -> 0x003a }
        r4 = "r";	 Catch:{ Exception -> 0x003d, all -> 0x003a }
        r3.<init>(r7, r4);	 Catch:{ Exception -> 0x003d, all -> 0x003a }
        r3.read(r2);	 Catch:{ Exception -> 0x0038 }
        r6 = new java.lang.String;	 Catch:{ Exception -> 0x0038 }
        r6.<init>(r2);	 Catch:{ Exception -> 0x0038 }
        r2 = "PK";	 Catch:{ Exception -> 0x0038 }
        r6 = r6.equalsIgnoreCase(r2);	 Catch:{ Exception -> 0x0038 }
        if (r6 != 0) goto L_0x0034;
    L_0x002b:
        r3.close();	 Catch:{ IOException -> 0x002f }
        goto L_0x0033;
    L_0x002f:
        r5 = move-exception;
        r5.printStackTrace();
    L_0x0033:
        return r1;
    L_0x0034:
        r3.close();	 Catch:{ IOException -> 0x0047 }
        goto L_0x0056;
    L_0x0038:
        r6 = move-exception;
        goto L_0x0040;
    L_0x003a:
        r5 = move-exception;
        r3 = r6;
        goto L_0x004d;
    L_0x003d:
        r1 = move-exception;
        r3 = r6;
        r6 = r1;
    L_0x0040:
        r6.printStackTrace();	 Catch:{ all -> 0x004c }
        r3.close();	 Catch:{ IOException -> 0x0047 }
        goto L_0x0056;
    L_0x0047:
        r6 = move-exception;
        r6.printStackTrace();
        goto L_0x0056;
    L_0x004c:
        r5 = move-exception;
    L_0x004d:
        r3.close();	 Catch:{ IOException -> 0x0051 }
        goto L_0x0055;
    L_0x0051:
        r6 = move-exception;
        r6.printStackTrace();
    L_0x0055:
        throw r5;
    L_0x0056:
        r6 = r5.getApplicationContext();	 Catch:{ all -> 0x0077 }
        r6 = r6.getPackageName();	 Catch:{ all -> 0x0077 }
        r1 = "com.jd.jrapp";	 Catch:{ all -> 0x0077 }
        r6 = r6.contains(r1);	 Catch:{ all -> 0x0077 }
        if (r6 == 0) goto L_0x007c;	 Catch:{ all -> 0x0077 }
    L_0x0066:
        r6 = "[AppUtil.getSignatureFromApk]  #1";	 Catch:{ all -> 0x0077 }
        com.tencent.smtt.utils.TbsLog.i(r0, r6);	 Catch:{ all -> 0x0077 }
        r6 = a(r7);	 Catch:{ all -> 0x0077 }
        if (r6 == 0) goto L_0x007c;	 Catch:{ all -> 0x0077 }
    L_0x0071:
        r1 = "[AppUtil.getSignatureFromApk]  #2";	 Catch:{ all -> 0x0077 }
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ all -> 0x0077 }
        return r6;
    L_0x0077:
        r6 = "[AppUtil.getSignatureFromApk]  #3";
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
    L_0x007c:
        r6 = "[AppUtil.getSignatureFromApk]  #4";
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
        r5 = a(r5, r7);
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r1 = "[AppUtil.getSignatureFromApk]  android api signature=";
        r6.append(r1);
        r6.append(r5);
        r6 = r6.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
        if (r5 != 0) goto L_0x00b3;
    L_0x009b:
        r5 = a(r7);
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = "[AppUtil.getSignatureFromApk]  java get signature=";
        r6.append(r7);
        r6.append(r5);
        r6 = r6.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
    L_0x00b3:
        return r5;
    L_0x00b4:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.a(android.content.Context, boolean, java.io.File):java.lang.String");
    }

    private static String a(File file) {
        try {
            JarFile jarFile = new JarFile(file);
            byte[] bArr = new byte[8192];
            String a = a(a(jarFile, jarFile.getJarEntry("AndroidManifest.xml"), bArr)[0].getEncoded());
            Enumeration entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry jarEntry = (JarEntry) entries.nextElement();
                String name = jarEntry.getName();
                if (name != null) {
                    Certificate[] a2 = a(jarFile, jarEntry, bArr);
                    String a3 = a2 != null ? a(a2[0].getEncoded()) : null;
                    if (a3 == null) {
                        if (!name.startsWith("META-INF/")) {
                            return null;
                        }
                    } else if (!a3.equals(a)) {
                        return null;
                    }
                }
            }
            return a;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    private static String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[(length * 2)];
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = (b >> 4) & 15;
            int i3 = i * 2;
            cArr[i3] = (char) (i2 >= 10 ? (i2 + 97) - 10 : i2 + 48);
            int i4 = b & 15;
            cArr[i3 + 1] = (char) (i4 >= 10 ? (i4 + 97) - 10 : i4 + 48);
        }
        return new String(cArr);
    }

    private static Certificate[] a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Exception {
        InputStream inputStream = jarFile.getInputStream(jarEntry);
        while (inputStream.read(bArr, 0, bArr.length) != -1) {
        }
        inputStream.close();
        return jarEntry != null ? jarEntry.getCertificates() : null;
    }

    public static int b(Context context) {
        return VERSION.SDK_INT;
    }

    public static java.lang.String b() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.utils.b.b():java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "os.arch";
        r1 = c;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x000d;
        r0 = c;
        return r0;
        r1 = 0;
        r2 = java.lang.Runtime.getRuntime();
        r3 = "getprop ro.product.cpu.abi";
        r2 = r2.exec(r3);
        r3 = new java.io.InputStreamReader;
        r2 = r2.getInputStream();
        r3.<init>(r2);
        r2 = new java.io.BufferedReader;
        r2.<init>(r3);
        r1 = r2.readLine();
        r4 = "x86";
        r1 = r1.contains(r4);
        if (r1 == 0) goto L_0x0039;
        r1 = "i686";
        r0 = a(r1);
        goto L_0x003e;
        r1 = java.lang.System.getProperty(r0);
        goto L_0x0034;
        r2.close();
    L_0x0041:
        r3.close();
        goto L_0x0063;
    L_0x0045:
        r1 = move-exception;
        r5 = r2;
        r2 = r1;
        r1 = r5;
        goto L_0x004e;
    L_0x004a:
        r2 = move-exception;
        goto L_0x004e;
    L_0x004c:
        r2 = move-exception;
        r3 = r1;
        r0 = java.lang.System.getProperty(r0);
        r0 = a(r0);
        r2.printStackTrace();
        if (r1 == 0) goto L_0x0060;
        r1.close();
        goto L_0x0060;
        if (r3 == 0) goto L_0x0063;
        goto L_0x0041;
    L_0x0063:
        return r0;
    L_0x0064:
        r0 = move-exception;
        if (r1 == 0) goto L_0x006c;
        r1.close();
        goto L_0x006c;
        if (r3 == 0) goto L_0x0071;
        r3.close();
        goto L_0x0073;
        throw r0;
        goto L_0x0072;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.b():java.lang.String");
    }

    public static void b(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "saveGuid guid is ";
        r0.append(r1);
        r0.append(r3);
        r0 = r0.toString();
        r1 = "0816";
        android.util.Log.d(r1, r0);
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);	 Catch:{ Exception -> 0x0024 }
        r0 = r2.mSyncMap;	 Catch:{ Exception -> 0x0024 }
        r1 = "tbs_guid";	 Catch:{ Exception -> 0x0024 }
        r0.put(r1, r3);	 Catch:{ Exception -> 0x0024 }
        r2.commit();	 Catch:{ Exception -> 0x0024 }
    L_0x0024:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.b(android.content.Context, java.lang.String):void");
    }

    public static java.lang.String c() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ Exception -> 0x0062 }
        r0 = java.util.Collections.list(r0);	 Catch:{ Exception -> 0x0062 }
        r0 = r0.iterator();	 Catch:{ Exception -> 0x0062 }
    L_0x000c:
        r1 = r0.hasNext();	 Catch:{ Exception -> 0x0062 }
        if (r1 == 0) goto L_0x0062;	 Catch:{ Exception -> 0x0062 }
    L_0x0012:
        r1 = r0.next();	 Catch:{ Exception -> 0x0062 }
        r1 = (java.net.NetworkInterface) r1;	 Catch:{ Exception -> 0x0062 }
        r2 = r1.getName();	 Catch:{ Exception -> 0x0062 }
        r3 = "wlan0";	 Catch:{ Exception -> 0x0062 }
        r2 = r2.equalsIgnoreCase(r3);	 Catch:{ Exception -> 0x0062 }
        if (r2 != 0) goto L_0x0025;	 Catch:{ Exception -> 0x0062 }
    L_0x0024:
        goto L_0x000c;	 Catch:{ Exception -> 0x0062 }
    L_0x0025:
        r0 = r1.getHardwareAddress();	 Catch:{ Exception -> 0x0062 }
        if (r0 != 0) goto L_0x002e;	 Catch:{ Exception -> 0x0062 }
    L_0x002b:
        r0 = "";	 Catch:{ Exception -> 0x0062 }
        return r0;	 Catch:{ Exception -> 0x0062 }
    L_0x002e:
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0062 }
        r1.<init>();	 Catch:{ Exception -> 0x0062 }
        r2 = r0.length;	 Catch:{ Exception -> 0x0062 }
        r3 = 0;	 Catch:{ Exception -> 0x0062 }
        r4 = 0;	 Catch:{ Exception -> 0x0062 }
    L_0x0036:
        r5 = 1;	 Catch:{ Exception -> 0x0062 }
        if (r4 >= r2) goto L_0x004f;	 Catch:{ Exception -> 0x0062 }
    L_0x0039:
        r6 = r0[r4];	 Catch:{ Exception -> 0x0062 }
        r7 = "%02X:";	 Catch:{ Exception -> 0x0062 }
        r5 = new java.lang.Object[r5];	 Catch:{ Exception -> 0x0062 }
        r6 = java.lang.Byte.valueOf(r6);	 Catch:{ Exception -> 0x0062 }
        r5[r3] = r6;	 Catch:{ Exception -> 0x0062 }
        r5 = java.lang.String.format(r7, r5);	 Catch:{ Exception -> 0x0062 }
        r1.append(r5);	 Catch:{ Exception -> 0x0062 }
        r4 = r4 + 1;	 Catch:{ Exception -> 0x0062 }
        goto L_0x0036;	 Catch:{ Exception -> 0x0062 }
    L_0x004f:
        r0 = r1.length();	 Catch:{ Exception -> 0x0062 }
        if (r0 <= 0) goto L_0x005d;	 Catch:{ Exception -> 0x0062 }
    L_0x0055:
        r0 = r1.length();	 Catch:{ Exception -> 0x0062 }
        r0 = r0 - r5;	 Catch:{ Exception -> 0x0062 }
        r1.deleteCharAt(r0);	 Catch:{ Exception -> 0x0062 }
    L_0x005d:
        r0 = r1.toString();	 Catch:{ Exception -> 0x0062 }
        return r0;
    L_0x0062:
        r0 = "02:00:00:00:00:00";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.c():java.lang.String");
    }

    public static java.lang.String c(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r2.getPackageName();	 Catch:{ Exception -> 0x0010 }
        r2 = r2.getPackageManager();	 Catch:{ Exception -> 0x0010 }
        r1 = 0;	 Catch:{ Exception -> 0x0010 }
        r2 = r2.getPackageInfo(r0, r1);	 Catch:{ Exception -> 0x0010 }
        r2 = r2.versionName;	 Catch:{ Exception -> 0x0010 }
        goto L_0x0011;
    L_0x0010:
        r2 = 0;
    L_0x0011:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.c(android.content.Context):java.lang.String");
    }

    public static int d(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = r2.getPackageName();	 Catch:{ Exception -> 0x000f }
        r2 = r2.getPackageManager();	 Catch:{ Exception -> 0x000f }
        r2 = r2.getPackageInfo(r1, r0);	 Catch:{ Exception -> 0x000f }
        r0 = r2.versionCode;	 Catch:{ Exception -> 0x000f }
    L_0x000f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.d(android.content.Context):int");
    }

    public static boolean d() {
        try {
            if (VERSION.SDK_INT < 21) {
                return false;
            }
            Class cls = Class.forName("dalvik.system.VMRuntime");
            if (cls == null) {
                return false;
            }
            Method declaredMethod = cls.getDeclaredMethod("getRuntime", new Class[0]);
            if (declaredMethod == null) {
                return false;
            }
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            if (invoke == null) {
                return false;
            }
            Method declaredMethod2 = cls.getDeclaredMethod("is64Bit", new Class[0]);
            if (declaredMethod2 == null) {
                return false;
            }
            Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
            if (invoke2 instanceof Boolean) {
                return ((Boolean) invoke2).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static java.lang.String e(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "";
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);	 Catch:{ Exception -> 0x000e }
        r2 = r2.mPreferences;	 Catch:{ Exception -> 0x000e }
        r1 = "tbs_guid";	 Catch:{ Exception -> 0x000e }
        r0 = r2.getString(r1, r0);	 Catch:{ Exception -> 0x000e }
    L_0x000e:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r1 = "getGuid guid is ";
        r2.append(r1);
        r2.append(r0);
        r2 = r2.toString();
        r1 = "0816";
        android.util.Log.d(r1, r2);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.b.e(android.content.Context):java.lang.String");
    }

    public static String f(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Throwable e) {
            TbsLog.i(e);
            return "";
        }
    }

    public static String g(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Throwable e) {
            TbsLog.i(e);
            return "";
        }
    }

    public static String h(Context context) {
        if (TextUtils.isEmpty(d)) {
            if (VERSION.SDK_INT < 23) {
                try {
                    WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI);
                    WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                    d = connectionInfo == null ? "" : connectionInfo.getMacAddress();
                } catch (Throwable e) {
                    TbsLog.i(e);
                }
            } else {
                d = c();
            }
        }
        return d;
    }

    public static String i(Context context) {
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        try {
            e = Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return e;
    }
}
