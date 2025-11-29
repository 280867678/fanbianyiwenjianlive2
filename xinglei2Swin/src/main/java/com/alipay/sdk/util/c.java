package com.alipay.sdk.util;

import com.alipay.sdk.interior.Log.ISdkLogCallback;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

public class c {
    private static ISdkLogCallback a = null;
    private static final String b = "alipaysdk";

    public static void a(ISdkLogCallback iSdkLogCallback) {
        a = iSdkLogCallback;
    }

    private static void a(java.lang.String r5) {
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
        r0 = a;	 Catch:{ all -> 0x002a }
        if (r0 == 0) goto L_0x002a;	 Catch:{ all -> 0x002a }
    L_0x0004:
        r1 = new java.text.SimpleDateFormat;	 Catch:{ all -> 0x002a }
        r2 = "hh:mm:ss.SSS";	 Catch:{ all -> 0x002a }
        r3 = java.util.Locale.getDefault();	 Catch:{ all -> 0x002a }
        r1.<init>(r2, r3);	 Catch:{ all -> 0x002a }
        r2 = new java.util.Date;	 Catch:{ all -> 0x002a }
        r2.<init>();	 Catch:{ all -> 0x002a }
        r1 = r1.format(r2);	 Catch:{ all -> 0x002a }
        r2 = "[AlipaySDK] %s %s";	 Catch:{ all -> 0x002a }
        r3 = 2;	 Catch:{ all -> 0x002a }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x002a }
        r4 = 0;	 Catch:{ all -> 0x002a }
        r3[r4] = r1;	 Catch:{ all -> 0x002a }
        r1 = 1;	 Catch:{ all -> 0x002a }
        r3[r1] = r5;	 Catch:{ all -> 0x002a }
        r5 = java.lang.String.format(r2, r3);	 Catch:{ all -> 0x002a }
        r0.onLogLine(r5);	 Catch:{ all -> 0x002a }
    L_0x002a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.c.a(java.lang.String):void");
    }

    public static void a(String str, String str2) {
        a(e(str, str2));
    }

    public static void b(String str, String str2) {
        a(e(str, str2));
    }

    public static void c(String str, String str2) {
        a(e(str, str2));
    }

    public static void d(String str, String str2) {
        a(e(str, str2));
    }

    public static void a(String str, String str2, Throwable th) {
        str = e(str, str2);
        str2 = new StringBuilder();
        str2.append(str);
        str2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        str2.append(b(th));
        a(str2.toString());
    }

    public static void a(java.lang.Throwable r0) {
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
        if (r0 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r0 = b(r0);	 Catch:{ all -> 0x000a }
        a(r0);	 Catch:{ all -> 0x000a }
    L_0x000a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.c.a(java.lang.Throwable):void");
    }

    private static String e(String str, String str2) {
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        if (str2 == null) {
            str2 = str3;
        }
        return String.format("[%s][%s]", new Object[]{str, str2});
    }

    private static String b(Throwable th) {
        Writer stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
