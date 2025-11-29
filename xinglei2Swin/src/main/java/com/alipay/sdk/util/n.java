package com.alipay.sdk.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.statistic.c;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.ByteArrayInputStream;
import java.net.URLDecoder;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.apache.commons.cli.HelpFormatter;

public class n {
    static final String a = "com.eg.android.AlipayGphone";
    static final int b = 125;
    private static final String c = "com.alipay.android.app";
    private static final String d = "com.eg.android.AlipayGphoneRC";
    private static final int e = 99;
    private static final String[] f = new String[]{"10.1.5.1013151", "10.1.5.1013148"};

    public static final class a {
        public final PackageInfo a;
        public final int b;
        public final String c;

        public a(PackageInfo packageInfo, int i, String str) {
            this.a = packageInfo;
            this.b = i;
            this.c = str;
        }

        public boolean a(com.alipay.sdk.sys.a aVar) {
            Signature[] signatureArr = this.a.signatures;
            if (signatureArr == null) {
                return false;
            }
            if (signatureArr.length == 0) {
                return false;
            }
            int length = signatureArr.length;
            int i = 0;
            while (i < length) {
                CharSequence a = n.a(aVar, signatureArr[i].toByteArray());
                if (a == null || TextUtils.equals(a, this.c)) {
                    i++;
                } else {
                    com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.w, String.format("Got %s, expected %s", new Object[]{a, this.c}));
                    return true;
                }
            }
            return false;
        }

        public boolean a() {
            return this.a.versionCode < this.b;
        }
    }

    static java.lang.String a(android.content.Context r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.util.n.a(android.content.Context, java.lang.String):java.lang.String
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
        r0 = ":";
        r1 = "";
        r6 = r6.getApplicationContext();
        r2 = "activity";
        r6 = r6.getSystemService(r2);
        r6 = (android.app.ActivityManager) r6;
        r6 = r6.getRunningAppProcesses();
        r6 = r6.iterator();
        r2 = r1;
        r3 = r6.hasNext();
        if (r3 == 0) goto L_0x0080;
        r3 = r6.next();
        r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3;
        r4 = r3.processName;
        r4 = r4.equals(r7);
        if (r4 == 0) goto L_0x003f;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r2);
        r2 = "#M";
        r3.append(r2);
        r2 = r3.toString();
        goto L_0x0019;
        r4 = r3.processName;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r7);
        r5.append(r0);
        r5 = r5.toString();
        r4 = r4.startsWith(r5);
        if (r4 == 0) goto L_0x0019;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r2);
        r2 = "#";
        r4.append(r2);
        r2 = r3.processName;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r7);
        r3.append(r0);
        r3 = r3.toString();
        r2 = r2.replace(r3, r1);
        r4.append(r2);
        r2 = r4.toString();
        goto L_0x0019;
        r1 = r2;
        goto L_0x0083;
        r6 = r1.length();
        if (r6 <= 0) goto L_0x008e;
        r6 = 1;
        r1 = r1.substring(r6);
        r6 = r1.length();
        if (r6 != 0) goto L_0x0096;
        r1 = "N";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.a(android.content.Context, java.lang.String):java.lang.String");
    }

    public static String g(Context context) {
        return "-1;-1";
    }

    static java.lang.String a() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.alipay.sdk.app.EnvUtils.isSandBox();
        if (r0 == 0) goto L_0x0009;
    L_0x0006:
        r0 = "com.eg.android.AlipayGphoneRC";
        return r0;
    L_0x0009:
        r0 = com.alipay.sdk.app.i.a;	 Catch:{ all -> 0x0015 }
        r1 = 0;	 Catch:{ all -> 0x0015 }
        r0 = r0.get(r1);	 Catch:{ all -> 0x0015 }
        r0 = (com.alipay.sdk.data.a.a) r0;	 Catch:{ all -> 0x0015 }
        r0 = r0.a;	 Catch:{ all -> 0x0015 }
        return r0;
    L_0x0015:
        r0 = "com.eg.android.AlipayGphone";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.a():java.lang.String");
    }

    static String a(String str) {
        return (!EnvUtils.isSandBox() || TextUtils.equals(str, d) == null) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    public static Map<String, String> b(String str) {
        Map<String, String> hashMap = new HashMap();
        for (String str2 : str.split(com.alipay.sdk.sys.a.b)) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    public static Map<String, String> a(com.alipay.sdk.sys.a aVar, String str) {
        Map<String, String> hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split(com.alipay.sdk.sys.a.b)) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1) {
                    if (indexOf2 < str2.length() - 1) {
                        hashMap.put(str2.substring(0, indexOf2), b(aVar, str2.substring(indexOf2 + 1)));
                    }
                }
            }
        }
        return hashMap;
    }

    public static org.json.JSONObject c(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = new org.json.JSONObject;	 Catch:{ all -> 0x0006 }
        r0.<init>(r1);	 Catch:{ all -> 0x0006 }
        goto L_0x000b;
    L_0x0006:
        r0 = new org.json.JSONObject;
        r0.<init>();
    L_0x000b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.c(java.lang.String):org.json.JSONObject");
    }

    public static String b(com.alipay.sdk.sys.a aVar, String str) {
        try {
            aVar = URLDecoder.decode(str, EncryptUtil.CHARSET);
            return aVar;
        } catch (Throwable e) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.u, e);
            return "";
        }
    }

    public static java.lang.String a(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "";
        r1 = r5.indexOf(r3);	 Catch:{ all -> 0x002a }
        r2 = r3.length();	 Catch:{ all -> 0x002a }
        r1 = r1 + r2;	 Catch:{ all -> 0x002a }
        r3 = r3.length();	 Catch:{ all -> 0x002a }
        if (r1 > r3) goto L_0x0012;	 Catch:{ all -> 0x002a }
    L_0x0011:
        return r0;	 Catch:{ all -> 0x002a }
    L_0x0012:
        r3 = 0;	 Catch:{ all -> 0x002a }
        r2 = android.text.TextUtils.isEmpty(r4);	 Catch:{ all -> 0x002a }
        if (r2 != 0) goto L_0x001d;	 Catch:{ all -> 0x002a }
    L_0x0019:
        r3 = r5.indexOf(r4, r1);	 Catch:{ all -> 0x002a }
    L_0x001d:
        r4 = 1;	 Catch:{ all -> 0x002a }
        if (r3 >= r4) goto L_0x0025;	 Catch:{ all -> 0x002a }
    L_0x0020:
        r3 = r5.substring(r1);	 Catch:{ all -> 0x002a }
        return r3;	 Catch:{ all -> 0x002a }
    L_0x0025:
        r3 = r5.substring(r1, r3);	 Catch:{ all -> 0x002a }
        return r3;
    L_0x002a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.a(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String a(com.alipay.sdk.sys.a aVar, byte[] bArr) {
        try {
            bArr = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (bArr instanceof RSAPublicKey) {
                bArr = ((RSAPublicKey) bArr).getModulus();
                if (bArr != null) {
                    return bArr.toString(16);
                }
            }
        } catch (Throwable e) {
            com.alipay.sdk.app.statistic.a.a(aVar, "auth", c.o, e);
        }
        return null;
    }

    public static a a(com.alipay.sdk.sys.a aVar, Context context, List<com.alipay.sdk.data.a.a> list) {
        if (list == null) {
            return null;
        }
        for (com.alipay.sdk.data.a.a aVar2 : list) {
            if (aVar2 != null) {
                a a = a(aVar, context, aVar2.a, aVar2.b, aVar2.c);
                if (!(a == null || a.a(aVar) || a.a())) {
                    return a;
                }
            }
        }
        return null;
    }

    private static a a(com.alipay.sdk.sys.a aVar, Context context, String str, int i, String str2) {
        PackageInfo b;
        if (EnvUtils.isSandBox() && a.equals(str)) {
            str = d;
        }
        try {
            b = b(context, str);
        } catch (Context context2) {
            com.alipay.sdk.app.statistic.a.a(aVar, "auth", c.l, context2.getMessage());
            b = null;
        }
        if (a(aVar, b) == null) {
            return null;
        }
        return a(b, i, str2);
    }

    private static boolean a(com.alipay.sdk.sys.a aVar, PackageInfo packageInfo) {
        String str = "";
        boolean z = false;
        if (packageInfo == null) {
            packageInfo = new StringBuilder();
            packageInfo.append(str);
            packageInfo.append("info == null");
            str = packageInfo.toString();
        } else {
            packageInfo = packageInfo.signatures;
            if (packageInfo == null) {
                packageInfo = new StringBuilder();
                packageInfo.append(str);
                packageInfo.append("info.signatures == null");
                str = packageInfo.toString();
            } else if (packageInfo.length <= null) {
                packageInfo = new StringBuilder();
                packageInfo.append(str);
                packageInfo.append("info.signatures.length <= 0");
                str = packageInfo.toString();
            } else {
                z = true;
            }
        }
        if (!z) {
            com.alipay.sdk.app.statistic.a.a(aVar, "auth", c.m, str);
        }
        return z;
    }

    private static PackageInfo b(Context context, String str) throws NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    private static a a(PackageInfo packageInfo, int i, String str) {
        return packageInfo == null ? null : new a(packageInfo, i, str);
    }

    public static boolean a(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        r3 = r3.getPackageManager();	 Catch:{ NameNotFoundException -> 0x0012 }
        r1 = "com.alipay.android.app";	 Catch:{ NameNotFoundException -> 0x0012 }
        r2 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ NameNotFoundException -> 0x0012 }
        r3 = r3.getPackageInfo(r1, r2);	 Catch:{ NameNotFoundException -> 0x0012 }
        if (r3 != 0) goto L_0x0010;
    L_0x000f:
        return r0;
    L_0x0010:
        r3 = 1;
        return r3;
    L_0x0012:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.a(android.content.Context):boolean");
    }

    public static boolean b(com.alipay.sdk.sys.a r4, android.content.Context r5, java.util.List<com.alipay.sdk.data.a.a> r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        r6 = r6.iterator();	 Catch:{ all -> 0x0035 }
    L_0x0005:
        r1 = r6.hasNext();	 Catch:{ all -> 0x0035 }
        if (r1 == 0) goto L_0x0034;	 Catch:{ all -> 0x0035 }
    L_0x000b:
        r1 = r6.next();	 Catch:{ all -> 0x0035 }
        r1 = (com.alipay.sdk.data.a.a) r1;	 Catch:{ all -> 0x0035 }
        if (r1 != 0) goto L_0x0014;	 Catch:{ all -> 0x0035 }
    L_0x0013:
        goto L_0x0005;	 Catch:{ all -> 0x0035 }
    L_0x0014:
        r1 = r1.a;	 Catch:{ all -> 0x0035 }
        r2 = com.alipay.sdk.app.EnvUtils.isSandBox();	 Catch:{ all -> 0x0035 }
        if (r2 == 0) goto L_0x0026;	 Catch:{ all -> 0x0035 }
    L_0x001c:
        r2 = "com.eg.android.AlipayGphone";	 Catch:{ all -> 0x0035 }
        r2 = r2.equals(r1);	 Catch:{ all -> 0x0035 }
        if (r2 == 0) goto L_0x0026;	 Catch:{ all -> 0x0035 }
    L_0x0024:
        r1 = "com.eg.android.AlipayGphoneRC";	 Catch:{ all -> 0x0035 }
    L_0x0026:
        r2 = r5.getPackageManager();	 Catch:{ all -> 0x0035 }
        r3 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r1 = r2.getPackageInfo(r1, r3);	 Catch:{ NameNotFoundException -> 0x0005 }
        if (r1 == 0) goto L_0x0005;
    L_0x0032:
        r4 = 1;
        return r4;
    L_0x0034:
        return r0;
    L_0x0035:
        r5 = move-exception;
        r6 = "biz";
        r1 = "CheckLaunchAppExistEx";
        com.alipay.sdk.app.statistic.a.a(r4, r6, r1, r5);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.b(com.alipay.sdk.sys.a, android.content.Context, java.util.List):boolean");
    }

    static boolean a(android.content.pm.PackageInfo r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r3 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r3 = r3.versionName;	 Catch:{ all -> 0x001e }
        r1 = f;	 Catch:{ all -> 0x001e }
        r1 = r1[r0];	 Catch:{ all -> 0x001e }
        r1 = android.text.TextUtils.equals(r3, r1);	 Catch:{ all -> 0x001e }
        r2 = 1;	 Catch:{ all -> 0x001e }
        if (r1 != 0) goto L_0x001d;	 Catch:{ all -> 0x001e }
    L_0x0011:
        r1 = f;	 Catch:{ all -> 0x001e }
        r1 = r1[r2];	 Catch:{ all -> 0x001e }
        r3 = android.text.TextUtils.equals(r3, r1);	 Catch:{ all -> 0x001e }
        if (r3 == 0) goto L_0x001c;
    L_0x001b:
        goto L_0x001d;
    L_0x001c:
        return r0;
    L_0x001d:
        return r2;
    L_0x001e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.a(android.content.pm.PackageInfo):boolean");
    }

    public static boolean b(Context context) {
        try {
            context = context.getPackageManager().getPackageInfo(a(), 128);
            if (context != null && context.versionCode < 99) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            c.a(th);
            return false;
        }
    }

    public static String c(Context context) {
        String b = b();
        String c = c();
        String d = d(context);
        context = e(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" (");
        stringBuilder.append(b);
        b = i.b;
        stringBuilder.append(b);
        stringBuilder.append(c);
        stringBuilder.append(b);
        stringBuilder.append(d);
        stringBuilder.append(b);
        stringBuilder.append(b);
        stringBuilder.append(context);
        stringBuilder.append(")");
        stringBuilder.append("(sdk android)");
        return stringBuilder.toString();
    }

    public static String b() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Android ");
        stringBuilder.append(VERSION.RELEASE);
        return stringBuilder.toString();
    }

    public static String c() {
        String d = d();
        int indexOf = d.indexOf(HelpFormatter.DEFAULT_OPT_PREFIX);
        if (indexOf != -1) {
            d = d.substring(0, indexOf);
        }
        indexOf = d.indexOf(IOUtils.LINE_SEPARATOR_UNIX);
        if (indexOf != -1) {
            d = d.substring(0, indexOf);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Linux ");
        stringBuilder.append(d);
        return stringBuilder.toString();
    }

    private static java.lang.String d() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "\n";
        r1 = "Unavailable";
        r2 = new java.io.BufferedReader;	 Catch:{ IOException -> 0x0068 }
        r3 = new java.io.FileReader;	 Catch:{ IOException -> 0x0068 }
        r4 = "/proc/version";	 Catch:{ IOException -> 0x0068 }
        r3.<init>(r4);	 Catch:{ IOException -> 0x0068 }
        r4 = 256; // 0x100 float:3.59E-43 double:1.265E-321;	 Catch:{ IOException -> 0x0068 }
        r2.<init>(r3, r4);	 Catch:{ IOException -> 0x0068 }
        r3 = r2.readLine();	 Catch:{ all -> 0x0063 }
        r2.close();	 Catch:{ IOException -> 0x0068 }
        r2 = "\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)";	 Catch:{ IOException -> 0x0068 }
        r2 = java.util.regex.Pattern.compile(r2);	 Catch:{ IOException -> 0x0068 }
        r2 = r2.matcher(r3);	 Catch:{ IOException -> 0x0068 }
        r3 = r2.matches();	 Catch:{ IOException -> 0x0068 }
        if (r3 != 0) goto L_0x002a;	 Catch:{ IOException -> 0x0068 }
    L_0x0029:
        return r1;	 Catch:{ IOException -> 0x0068 }
    L_0x002a:
        r3 = r2.groupCount();	 Catch:{ IOException -> 0x0068 }
        r4 = 4;	 Catch:{ IOException -> 0x0068 }
        if (r3 >= r4) goto L_0x0032;	 Catch:{ IOException -> 0x0068 }
    L_0x0031:
        return r1;	 Catch:{ IOException -> 0x0068 }
    L_0x0032:
        r3 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0068 }
        r5 = 1;	 Catch:{ IOException -> 0x0068 }
        r5 = r2.group(r5);	 Catch:{ IOException -> 0x0068 }
        r3.<init>(r5);	 Catch:{ IOException -> 0x0068 }
        r3.append(r0);	 Catch:{ IOException -> 0x0068 }
        r5 = 2;	 Catch:{ IOException -> 0x0068 }
        r5 = r2.group(r5);	 Catch:{ IOException -> 0x0068 }
        r3.append(r5);	 Catch:{ IOException -> 0x0068 }
        r5 = " ";	 Catch:{ IOException -> 0x0068 }
        r3.append(r5);	 Catch:{ IOException -> 0x0068 }
        r5 = 3;	 Catch:{ IOException -> 0x0068 }
        r5 = r2.group(r5);	 Catch:{ IOException -> 0x0068 }
        r3.append(r5);	 Catch:{ IOException -> 0x0068 }
        r3.append(r0);	 Catch:{ IOException -> 0x0068 }
        r0 = r2.group(r4);	 Catch:{ IOException -> 0x0068 }
        r3.append(r0);	 Catch:{ IOException -> 0x0068 }
        r0 = r3.toString();	 Catch:{ IOException -> 0x0068 }
        return r0;	 Catch:{ IOException -> 0x0068 }
    L_0x0063:
        r0 = move-exception;	 Catch:{ IOException -> 0x0068 }
        r2.close();	 Catch:{ IOException -> 0x0068 }
        throw r0;	 Catch:{ IOException -> 0x0068 }
    L_0x0068:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.d():java.lang.String");
    }

    public static String d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    public static String e(Context context) {
        context = h(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.widthPixels);
        stringBuilder.append("*");
        stringBuilder.append(context.heightPixels);
        return stringBuilder.toString();
    }

    private static DisplayMetrics h(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static String f(Context context) {
        context = m.a(context);
        return context.substring(0, context.indexOf("://"));
    }

    public static String a(int i) {
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt = random.nextInt(3);
            if (nextInt == 0) {
                stringBuilder.append(String.valueOf((char) ((int) Math.round((Math.random() * 25.0d) + 65.0d))));
            } else if (nextInt == 1) {
                stringBuilder.append(String.valueOf((char) ((int) Math.round((Math.random() * 25.0d) + 97.0d))));
            } else if (nextInt == 2) {
                stringBuilder.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return stringBuilder.toString();
    }

    public static boolean d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    public static boolean a(com.alipay.sdk.sys.a r7, android.webkit.WebView r8, java.lang.String r9, android.app.Activity r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r8 = "&";
        r0 = "&return_url=";
        r1 = "&end_code=";
        r2 = android.text.TextUtils.isEmpty(r9);
        r3 = 1;
        if (r2 == 0) goto L_0x000e;
    L_0x000d:
        return r3;
    L_0x000e:
        r2 = 0;
        if (r10 != 0) goto L_0x0012;
    L_0x0011:
        return r2;
    L_0x0012:
        r4 = r9.toLowerCase();
        r5 = "alipays://platformapi/startApp?";
        r6 = r5.toLowerCase();
        r4 = r4.startsWith(r6);
        if (r4 != 0) goto L_0x0122;
    L_0x0022:
        r4 = r9.toLowerCase();
        r6 = "intent://platformapi/startapp?";
        r6 = r6.toLowerCase();
        r4 = r4.startsWith(r6);
        if (r4 == 0) goto L_0x0034;
    L_0x0032:
        goto L_0x0122;
    L_0x0034:
        r7 = "sdklite://h5quit";
        r7 = android.text.TextUtils.equals(r9, r7);
        if (r7 != 0) goto L_0x0117;
    L_0x003c:
        r7 = "http://m.alipay.com/?action=h5quit";
        r7 = android.text.TextUtils.equals(r9, r7);
        if (r7 == 0) goto L_0x0046;
    L_0x0044:
        goto L_0x0117;
    L_0x0046:
        r7 = "sdklite://h5quit?result=";
        r4 = r9.startsWith(r7);
        if (r4 == 0) goto L_0x0116;
    L_0x004e:
        r4 = r9.indexOf(r7);	 Catch:{ Exception -> 0x0106 }
        r4 = r4 + 24;	 Catch:{ Exception -> 0x0106 }
        r4 = r9.substring(r4);	 Catch:{ Exception -> 0x0106 }
        r5 = r4.lastIndexOf(r1);	 Catch:{ Exception -> 0x0106 }
        r5 = r5 + 10;	 Catch:{ Exception -> 0x0106 }
        r4 = r4.substring(r5);	 Catch:{ Exception -> 0x0106 }
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ Exception -> 0x0106 }
        r5 = com.alipay.sdk.app.k.SUCCEEDED;	 Catch:{ Exception -> 0x0106 }
        r5 = r5.a();	 Catch:{ Exception -> 0x0106 }
        if (r4 == r5) goto L_0x0094;	 Catch:{ Exception -> 0x0106 }
    L_0x006e:
        r5 = com.alipay.sdk.app.k.PAY_WAITTING;	 Catch:{ Exception -> 0x0106 }
        r5 = r5.a();	 Catch:{ Exception -> 0x0106 }
        if (r4 != r5) goto L_0x0077;	 Catch:{ Exception -> 0x0106 }
    L_0x0076:
        goto L_0x0094;	 Catch:{ Exception -> 0x0106 }
    L_0x0077:
        r7 = com.alipay.sdk.app.k.b;	 Catch:{ Exception -> 0x0106 }
        r7 = r7.a();	 Catch:{ Exception -> 0x0106 }
        r7 = com.alipay.sdk.app.k.b(r7);	 Catch:{ Exception -> 0x0106 }
        r8 = r7.a();	 Catch:{ Exception -> 0x0106 }
        r7 = r7.b();	 Catch:{ Exception -> 0x0106 }
        r9 = "";	 Catch:{ Exception -> 0x0106 }
        r7 = com.alipay.sdk.app.j.a(r8, r7, r9);	 Catch:{ Exception -> 0x0106 }
        com.alipay.sdk.app.j.a(r7);	 Catch:{ Exception -> 0x0106 }
        goto L_0x010d;	 Catch:{ Exception -> 0x0106 }
    L_0x0094:
        r5 = com.alipay.sdk.cons.a.u;	 Catch:{ Exception -> 0x0106 }
        if (r5 == 0) goto L_0x00e0;	 Catch:{ Exception -> 0x0106 }
    L_0x0098:
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0106 }
        r5.<init>();	 Catch:{ Exception -> 0x0106 }
        r9 = java.net.URLDecoder.decode(r9);	 Catch:{ Exception -> 0x0106 }
        r6 = java.net.URLDecoder.decode(r9);	 Catch:{ Exception -> 0x0106 }
        r7 = r6.indexOf(r7);	 Catch:{ Exception -> 0x0106 }
        r7 = r7 + 24;	 Catch:{ Exception -> 0x0106 }
        r1 = r6.lastIndexOf(r1);	 Catch:{ Exception -> 0x0106 }
        r7 = r6.substring(r7, r1);	 Catch:{ Exception -> 0x0106 }
        r7 = r7.split(r0);	 Catch:{ Exception -> 0x0106 }
        r7 = r7[r2];	 Catch:{ Exception -> 0x0106 }
        r1 = r9.indexOf(r0);	 Catch:{ Exception -> 0x0106 }
        r1 = r1 + 12;	 Catch:{ Exception -> 0x0106 }
        r5.append(r7);	 Catch:{ Exception -> 0x0106 }
        r5.append(r0);	 Catch:{ Exception -> 0x0106 }
        r7 = r9.indexOf(r8, r1);	 Catch:{ Exception -> 0x0106 }
        r7 = r9.substring(r1, r7);	 Catch:{ Exception -> 0x0106 }
        r5.append(r7);	 Catch:{ Exception -> 0x0106 }
        r7 = r9.indexOf(r8, r1);	 Catch:{ Exception -> 0x0106 }
        r7 = r9.substring(r7);	 Catch:{ Exception -> 0x0106 }
        r5.append(r7);	 Catch:{ Exception -> 0x0106 }
        r7 = r5.toString();	 Catch:{ Exception -> 0x0106 }
        goto L_0x00f2;	 Catch:{ Exception -> 0x0106 }
    L_0x00e0:
        r8 = java.net.URLDecoder.decode(r9);	 Catch:{ Exception -> 0x0106 }
        r7 = r8.indexOf(r7);	 Catch:{ Exception -> 0x0106 }
        r7 = r7 + 24;	 Catch:{ Exception -> 0x0106 }
        r9 = r8.lastIndexOf(r1);	 Catch:{ Exception -> 0x0106 }
        r7 = r8.substring(r7, r9);	 Catch:{ Exception -> 0x0106 }
    L_0x00f2:
        r8 = com.alipay.sdk.app.k.b(r4);	 Catch:{ Exception -> 0x0106 }
        r9 = r8.a();	 Catch:{ Exception -> 0x0106 }
        r8 = r8.b();	 Catch:{ Exception -> 0x0106 }
        r7 = com.alipay.sdk.app.j.a(r9, r8, r7);	 Catch:{ Exception -> 0x0106 }
        com.alipay.sdk.app.j.a(r7);	 Catch:{ Exception -> 0x0106 }
        goto L_0x010d;
    L_0x0106:
        r7 = com.alipay.sdk.app.j.e();
        com.alipay.sdk.app.j.a(r7);
    L_0x010d:
        r7 = new com.alipay.sdk.util.o;
        r7.<init>(r10);
        r10.runOnUiThread(r7);
        return r3;
    L_0x0116:
        return r2;
    L_0x0117:
        r7 = com.alipay.sdk.app.j.c();
        com.alipay.sdk.app.j.a(r7);
        r10.finish();
        return r3;
    L_0x0122:
        r8 = com.alipay.sdk.app.i.a;	 Catch:{ all -> 0x0154 }
        r8 = a(r7, r10, r8);	 Catch:{ all -> 0x0154 }
        if (r8 == 0) goto L_0x0154;	 Catch:{ all -> 0x0154 }
    L_0x012a:
        r0 = r8.a();	 Catch:{ all -> 0x0154 }
        if (r0 != 0) goto L_0x0154;	 Catch:{ all -> 0x0154 }
    L_0x0130:
        r7 = r8.a(r7);	 Catch:{ all -> 0x0154 }
        if (r7 == 0) goto L_0x0137;	 Catch:{ all -> 0x0154 }
    L_0x0136:
        goto L_0x0154;	 Catch:{ all -> 0x0154 }
    L_0x0137:
        r7 = "intent://platformapi/startapp";	 Catch:{ all -> 0x0154 }
        r7 = r9.startsWith(r7);	 Catch:{ all -> 0x0154 }
        if (r7 == 0) goto L_0x0145;	 Catch:{ all -> 0x0154 }
    L_0x013f:
        r7 = "intent://platformapi/startapp\\?";	 Catch:{ all -> 0x0154 }
        r9 = r9.replaceFirst(r7, r5);	 Catch:{ all -> 0x0154 }
    L_0x0145:
        r7 = new android.content.Intent;	 Catch:{ all -> 0x0154 }
        r8 = "android.intent.action.VIEW";	 Catch:{ all -> 0x0154 }
        r9 = android.net.Uri.parse(r9);	 Catch:{ all -> 0x0154 }
        r7.<init>(r8, r9);	 Catch:{ all -> 0x0154 }
        r10.startActivity(r7);	 Catch:{ all -> 0x0154 }
    L_0x0154:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.a(com.alipay.sdk.sys.a, android.webkit.WebView, java.lang.String, android.app.Activity):boolean");
    }

    public static String a(com.alipay.sdk.sys.a aVar, Context context) {
        return a(aVar, context, context.getPackageName());
    }

    private static String a(com.alipay.sdk.sys.a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.l, th);
            return "";
        }
    }

    public static String e(String str) {
        try {
            str = Uri.parse(str);
            String authority = str.getAuthority();
            str = str.getPath();
            return String.format("%s%s", new Object[]{authority, str});
        } catch (Throwable th) {
            c.a(th);
            return HelpFormatter.DEFAULT_OPT_PREFIX;
        }
    }

    public static java.lang.String f(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "MD5";	 Catch:{ NoSuchAlgorithmException -> 0x0016 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0016 }
        r1 = r1.getBytes();	 Catch:{ NoSuchAlgorithmException -> 0x0016 }
        r0.update(r1);	 Catch:{ NoSuchAlgorithmException -> 0x0016 }
        r1 = r0.digest();	 Catch:{ NoSuchAlgorithmException -> 0x0016 }
        r1 = a(r1);	 Catch:{ NoSuchAlgorithmException -> 0x0016 }
        return r1;
    L_0x0016:
        r1 = "";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.n.f(java.lang.String):java.lang.String");
    }

    private static String a(byte[] bArr) {
        StringBuilder stringBuilder = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            stringBuilder.append(Character.forDigit((b & 240) >> 4, 16));
            stringBuilder.append(Character.forDigit(b & 15, 16));
        }
        return stringBuilder.toString();
    }
}
