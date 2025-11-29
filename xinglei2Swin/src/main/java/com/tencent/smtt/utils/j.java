package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alipay.sdk.sys.a;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.sdk.WebView;

public class j {
    private static String a = null;
    private static String b = "GA";
    private static String c = "GE";
    private static String d = "9422";
    private static String e = "0";
    private static String f = "";
    private static boolean g;
    private static boolean h;
    private static boolean i;

    private static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder.append(str);
        stringBuilder.append(Build.MODEL.replaceAll("[ |\\/|\\_|\\&|\\|]", ""));
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        Context context2 = context;
        a = a(context2, String.valueOf(WebView.getTbsSDKVersion(context)), "0", b, c, d, e, f, g);
        return a;
    }

    private static java.lang.String a(android.content.Context r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.utils.j.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String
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
        r1 = "ISO8859-1";
        r2 = "UTF-8";
        r3 = "";
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r5 = b(r11);
        r0.append(r5);
        r5 = "*";
        r0.append(r5);
        r5 = c(r11);
        r0.append(r5);
        r5 = r0.toString();
        r0 = r11.getApplicationContext();
        r0 = r0.getApplicationInfo();
        r6 = r11.getPackageManager();
        r7 = r0.packageName;
        r8 = 0;
        r6 = r6.getPackageInfo(r7, r8);
        r7 = r0.packageName;
        r0 = android.text.TextUtils.isEmpty(r18);
        if (r0 != 0) goto L_0x0045;
        r0 = r18;
        goto L_0x0050;
        r0 = r6.versionName;
        goto L_0x0050;
    L_0x0048:
        r0 = move-exception;
        goto L_0x004c;
    L_0x004a:
        r0 = move-exception;
        r7 = r3;
        r0.printStackTrace();
        r0 = r3;
        r6 = a(r7);
        r8 = "QB";
        r8 = r8.equals(r6);
        r9 = "PAD";
        if (r8 == 0) goto L_0x0061;
        if (r19 == 0) goto L_0x0068;
        goto L_0x006a;
        r8 = d(r11);
        if (r8 == 0) goto L_0x0068;
        goto L_0x006a;
        r9 = "PHONE";
        r8 = "QV";
        r4.append(r8);
        r8 = "=";
        r4.append(r8);
        r8 = "3";
        r4.append(r8);
        r8 = "PL";
        r10 = "ADR";
        a(r4, r8, r10);
        r8 = "PR";
        a(r4, r8, r6);
        r6 = "PP";
        a(r4, r6, r7);
        r6 = "PPVN";
        a(r4, r6, r0);
        r0 = android.text.TextUtils.isEmpty(r12);
        if (r0 != 0) goto L_0x009b;
        r0 = "TBSVC";
        r6 = r12;
        a(r4, r0, r12);
        r0 = "CO";
        r6 = "SYS";
        a(r4, r0, r6);
        r0 = android.text.TextUtils.isEmpty(r13);
        if (r0 != 0) goto L_0x00ae;
        r0 = "COVC";
        r6 = r13;
        a(r4, r0, r13);
        r0 = "PB";
        r6 = r15;
        a(r4, r0, r15);
        r0 = "VE";
        r6 = r14;
        a(r4, r0, r14);
        r0 = "DE";
        a(r4, r0, r9);
        r0 = android.text.TextUtils.isEmpty(r17);
        if (r0 == 0) goto L_0x00c8;
        r0 = "0";
        goto L_0x00ca;
        r0 = r17;
        r6 = "CHID";
        a(r4, r6, r0);
        r0 = "LCID";
        r6 = r16;
        a(r4, r0, r6);
        r0 = a();
        r6 = new java.lang.String;
        r7 = r0.getBytes(r2);
        r6.<init>(r7, r1);
        r0 = r6;
        goto L_0x00e6;
        r6 = android.text.TextUtils.isEmpty(r0);
        if (r6 != 0) goto L_0x00f1;
        r6 = "MO";
        a(r4, r6, r0);
        r0 = "RL";
        a(r4, r0, r5);
        r0 = android.os.Build.VERSION.RELEASE;
        r5 = new java.lang.String;
        r2 = r0.getBytes(r2);
        r5.<init>(r2, r1);
        r0 = r5;
        goto L_0x0104;
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 != 0) goto L_0x010f;
        r1 = "OS";
        a(r4, r1, r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = android.os.Build.VERSION.SDK_INT;
        r0.append(r1);
        r0.append(r3);
        r0 = r0.toString();
        r1 = "API";
        a(r4, r1, r0);
        r0 = r4.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.j.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    private static String a(String str) {
        return TbsConfig.APP_WX.equals(str) ? "WX" : TbsConfig.APP_QQ.equals(str) ? "QQ" : TbsConfig.APP_QZONE.equals(str) ? "QZ" : TbsConfig.APP_QB.equals(str) ? "QB" : "TRD";
    }

    private static void a(StringBuilder stringBuilder, String str, String str2) {
        stringBuilder.append(a.b);
        stringBuilder.append(str);
        stringBuilder.append("=");
        stringBuilder.append(str2);
    }

    private static int b(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        return defaultDisplay != null ? defaultDisplay.getWidth() : -1;
    }

    private static int c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        return defaultDisplay != null ? defaultDisplay.getHeight() : -1;
    }

    private static boolean d(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = h;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r3 = i;
        return r3;
    L_0x0007:
        r0 = 0;
        r1 = b(r3);	 Catch:{ all -> 0x002a }
        r2 = c(r3);	 Catch:{ all -> 0x002a }
        r1 = java.lang.Math.min(r1, r2);	 Catch:{ all -> 0x002a }
        r1 = r1 * 160;	 Catch:{ all -> 0x002a }
        r3 = e(r3);	 Catch:{ all -> 0x002a }
        r1 = r1 / r3;	 Catch:{ all -> 0x002a }
        r3 = 700; // 0x2bc float:9.81E-43 double:3.46E-321;	 Catch:{ all -> 0x002a }
        r2 = 1;	 Catch:{ all -> 0x002a }
        if (r1 < r3) goto L_0x0022;	 Catch:{ all -> 0x002a }
    L_0x0020:
        r3 = 1;	 Catch:{ all -> 0x002a }
        goto L_0x0023;	 Catch:{ all -> 0x002a }
    L_0x0022:
        r3 = 0;	 Catch:{ all -> 0x002a }
    L_0x0023:
        i = r3;	 Catch:{ all -> 0x002a }
        h = r2;	 Catch:{ all -> 0x002a }
        r3 = i;
        return r3;
    L_0x002a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.j.d(android.content.Context):boolean");
    }

    private static int e(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            return ErrorCode.STARTDOWNLOAD_1;
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }
}
