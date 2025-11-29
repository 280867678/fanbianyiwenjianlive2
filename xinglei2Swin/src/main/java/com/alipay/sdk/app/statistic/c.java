package com.alipay.sdk.app.statistic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.alipay.sdk.cons.a;
import com.alipay.sdk.tid.b;
import com.eclipsesource.v8.Platform;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.cli.HelpFormatter;

public class c {
    public static final String A = "ClientBindException";
    public static final String B = "SaveTradeTokenError";
    public static final String C = "ClientBindServiceFailed";
    public static final String D = "TryStartServiceEx";
    public static final String E = "BindWaitTimeoutEx";
    public static final String F = "CheckClientExistEx";
    public static final String G = "CheckClientSignEx";
    public static final String H = "GetInstalledAppEx";
    public static final String I = "ParserTidClientKeyEx";
    public static final String J = "PgApiInvoke";
    public static final String K = "PgBindStarting";
    public static final String L = "PgBinded";
    public static final String M = "PgBindEnd";
    public static final String N = "PgBindPay";
    public static final String O = "PgReturn";
    public static final String P = "PgWltVer";
    public static final String Q = "PgOpenStarting";
    public static final String R = "ErrIntentEx";
    public static final String S = "ErrActNull";
    public static final String T = "ErrActNull";
    public static final String U = "GetInstalledAppEx";
    public static final String V = "StartLaunchAppTransEx";
    public static final String W = "CheckLaunchAppExistEx";
    public static final String X = "LogCurrentAppLaunchSwitch";
    public static final String Y = "LogCurrentQueryTime";
    public static final String Z = "LogCalledPackage";
    public static final String a = "net";
    public static final String aa = "LogBindCalledH5";
    public static final String ab = "LogCalledH5";
    public static final String ac = "LogHkLoginByIntent";
    public static final String ad = "SchemePayWrongHashEx";
    public static final String ae = "LogAppLaunchSwitchEnabled";
    public static final String af = "H5CbUrlEmpty";
    public static final String ag = "H5CbEx";
    public static final String ah = "BuildSchemePayUriError";
    public static final String ai = "StartActivityEx";
    public static final String aj = "JSONEx";
    public static final String ak = "ParseBundleSerializableError";
    public static final String al = "ParseSchemeQueryError";
    public static final String am = "tid_context_null";
    public static final String an = "partner";
    public static final String ao = "out_trade_no";
    public static final String ap = "trade_no";
    public static final String aq = "biz_content";
    public static final String ar = "app_id";
    public static final String b = "biz";
    public static final String c = "cp";
    public static final String d = "auth";
    public static final String e = "third";
    public static final String f = "tid";
    public static final String g = "FormatResultEx";
    public static final String h = "GetApdidEx";
    public static final String i = "GetApdidNull";
    public static final String j = "GetApdidTimeout";
    public static final String k = "GetUtdidEx";
    public static final String l = "GetPackageInfoEx";
    public static final String m = "NotIncludeSignatures";
    public static final String n = "GetInstalledPackagesEx";
    public static final String o = "GetPublicKeyFromSignEx";
    public static final String p = "H5PayNetworkError";
    public static final String q = "H5AuthNetworkError";
    public static final String r = "SSLError";
    public static final String s = "SSLProceed";
    public static final String t = "SSLDenied";
    public static final String u = "H5PayDataAnalysisError";
    public static final String v = "H5AuthDataAnalysisError";
    public static final String w = "PublicKeyUnmatch";
    public static final String x = "ClientBindFailed";
    public static final String y = "TriDesEncryptError";
    public static final String z = "TriDesDecryptError";
    private String aA;
    private String aB;
    private String as;
    private String at;
    private String au;
    private String av;
    private String aw;
    private String ax;
    private String ay;
    private String az;

    public c(Context context, boolean z) {
        long j;
        String str = "";
        this.az = str;
        this.aA = str;
        if (context != null) {
            context = context.getApplicationContext();
        }
        this.as = c();
        this.au = a(context);
        if (z) {
            j = 0;
        } else {
            j = c.a(context);
        }
        this.av = a(j);
        this.aw = d();
        this.ax = b(context);
        context = HelpFormatter.DEFAULT_OPT_PREFIX;
        this.ay = context;
        this.aB = context;
    }

    private boolean a() {
        return TextUtils.isEmpty(this.aA);
    }

    void a(String str, String str2, Throwable th) {
        c(str, str2, a(th));
    }

    void a(String str, String str2, Throwable th, String str3) {
        th = a(th);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(": ");
        stringBuilder.append(th);
        c(str, str2, stringBuilder.toString());
    }

    private synchronized void c(String str, String str2, String str3) {
        StringBuilder stringBuilder;
        com.alipay.sdk.util.c.d(a.x, String.format("err %s %s %s", new Object[]{str, str2, str3}));
        String str4 = "";
        if (!TextUtils.isEmpty(this.aA)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str4);
            stringBuilder.append("^");
            str4 = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str4);
        str4 = "%s,%s,%s,%s";
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = TextUtils.isEmpty(str3) != null ? HelpFormatter.DEFAULT_OPT_PREFIX : b(str3);
        objArr[3] = b(b());
        stringBuilder.append(String.format(str4, objArr));
        str = stringBuilder.toString();
        str2 = new StringBuilder();
        str2.append(this.aA);
        str2.append(str);
        this.aA = str2.toString();
    }

    void a(String str, String str2, String str3) {
        c(str, str2, str3);
    }

    void b(String str, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("|");
        stringBuilder.append(str3);
        d("", str, stringBuilder.toString());
    }

    void a(String str, String str2) {
        d("", str, str2);
    }

    private synchronized void d(String str, String str2, String str3) {
        StringBuilder stringBuilder;
        com.alipay.sdk.util.c.b(a.x, String.format("event %s %s %s", new Object[]{str, str2, str3}));
        String str4 = "";
        if (!TextUtils.isEmpty(this.az)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str4);
            stringBuilder.append("^");
            str4 = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str4);
        str4 = "%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s";
        Object[] objArr = new Object[4];
        objArr[0] = TextUtils.isEmpty(str) ? HelpFormatter.DEFAULT_OPT_PREFIX : b(str);
        objArr[1] = b(str2);
        objArr[2] = b(str3);
        objArr[3] = b(b());
        stringBuilder.append(String.format(str4, objArr));
        str = stringBuilder.toString();
        str2 = new StringBuilder();
        str2.append(this.az);
        str2.append(str);
        this.az = str2.toString();
    }

    private static String b() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("^", "~").replace("#", "＃");
    }

    private static String c(String str) {
        return TextUtils.isEmpty(str) ? HelpFormatter.DEFAULT_OPT_PREFIX : str;
    }

    private static java.lang.String a(java.lang.Throwable r6) {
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
        r0 = " 》 ";
        if (r6 != 0) goto L_0x0007;
    L_0x0004:
        r6 = "";
        return r6;
    L_0x0007:
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r2 = r6.getClass();	 Catch:{ all -> 0x0046 }
        r2 = r2.getName();	 Catch:{ all -> 0x0046 }
        r1.append(r2);	 Catch:{ all -> 0x0046 }
        r2 = ":";	 Catch:{ all -> 0x0046 }
        r1.append(r2);	 Catch:{ all -> 0x0046 }
        r2 = r6.getMessage();	 Catch:{ all -> 0x0046 }
        r1.append(r2);	 Catch:{ all -> 0x0046 }
        r1.append(r0);	 Catch:{ all -> 0x0046 }
        r6 = r6.getStackTrace();	 Catch:{ all -> 0x0046 }
        if (r6 == 0) goto L_0x0046;	 Catch:{ all -> 0x0046 }
    L_0x002c:
        r2 = r6.length;	 Catch:{ all -> 0x0046 }
        r3 = 0;	 Catch:{ all -> 0x0046 }
        r4 = 0;	 Catch:{ all -> 0x0046 }
    L_0x002f:
        if (r3 >= r2) goto L_0x0046;	 Catch:{ all -> 0x0046 }
    L_0x0031:
        r5 = r6[r3];	 Catch:{ all -> 0x0046 }
        r5 = r5.toString();	 Catch:{ all -> 0x0046 }
        r1.append(r5);	 Catch:{ all -> 0x0046 }
        r1.append(r0);	 Catch:{ all -> 0x0046 }
        r4 = r4 + 1;
        r5 = 5;
        if (r4 <= r5) goto L_0x0043;
    L_0x0042:
        goto L_0x0046;
    L_0x0043:
        r3 = r3 + 1;
        goto L_0x002f;
    L_0x0046:
        r6 = r1.toString();
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.c.a(java.lang.Throwable):java.lang.String");
    }

    public String a(String str) {
        this.at = d(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", new Object[]{this.as, this.at, this.au, this.av, this.aw, this.ax, this.ay, c(this.az), c(this.aA), this.aB});
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String c() {
        String format = new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date());
        return String.format("123456789,%s", new Object[]{format});
    }

    private static java.lang.String d(java.lang.String r14) {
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
        if (r14 != 0) goto L_0x0005;
    L_0x0004:
        r14 = r0;
    L_0x0005:
        r1 = "&";
        r14 = r14.split(r1);
        r1 = 2;
        r2 = 0;
        r3 = 1;
        r4 = 0;
        if (r14 == 0) goto L_0x0095;
    L_0x0011:
        r5 = r14.length;
        r6 = r2;
        r7 = r6;
        r8 = r7;
        r2 = 0;
    L_0x0016:
        if (r2 >= r5) goto L_0x0093;
    L_0x0018:
        r9 = r14[r2];
        r10 = "=";
        r9 = r9.split(r10);
        if (r9 == 0) goto L_0x0090;
    L_0x0022:
        r10 = r9.length;
        if (r10 != r1) goto L_0x0090;
    L_0x0025:
        r10 = r9[r4];
        r11 = "partner";
        r10 = r10.equalsIgnoreCase(r11);
        r11 = "\"";
        if (r10 == 0) goto L_0x0038;
    L_0x0031:
        r6 = r9[r3];
        r6 = r6.replace(r11, r0);
        goto L_0x0090;
    L_0x0038:
        r10 = r9[r4];
        r12 = "out_trade_no";
        r10 = r10.equalsIgnoreCase(r12);
        if (r10 == 0) goto L_0x0049;
    L_0x0042:
        r7 = r9[r3];
        r7 = r7.replace(r11, r0);
        goto L_0x0090;
    L_0x0049:
        r10 = r9[r4];
        r13 = "trade_no";
        r10 = r10.equalsIgnoreCase(r13);
        if (r10 == 0) goto L_0x005a;
    L_0x0053:
        r8 = r9[r3];
        r8 = r8.replace(r11, r0);
        goto L_0x0090;
    L_0x005a:
        r10 = r9[r4];
        r11 = "biz_content";
        r10 = r10.equalsIgnoreCase(r11);
        if (r10 == 0) goto L_0x007e;
    L_0x0064:
        r10 = com.alipay.sdk.sys.a.a();	 Catch:{ all -> 0x0090 }
        r9 = r9[r3];	 Catch:{ all -> 0x0090 }
        r9 = com.alipay.sdk.util.n.b(r10, r9);	 Catch:{ all -> 0x0090 }
        r10 = new org.json.JSONObject;	 Catch:{ all -> 0x0090 }
        r10.<init>(r9);	 Catch:{ all -> 0x0090 }
        r9 = android.text.TextUtils.isEmpty(r7);	 Catch:{ all -> 0x0090 }
        if (r9 == 0) goto L_0x0090;	 Catch:{ all -> 0x0090 }
    L_0x0079:
        r7 = r10.getString(r12);	 Catch:{ all -> 0x0090 }
        goto L_0x0090;
    L_0x007e:
        r10 = r9[r4];
        r11 = "app_id";
        r10 = r10.equalsIgnoreCase(r11);
        if (r10 == 0) goto L_0x0090;
    L_0x0088:
        r10 = android.text.TextUtils.isEmpty(r6);	 Catch:{ all -> 0x0090 }
        if (r10 == 0) goto L_0x0090;	 Catch:{ all -> 0x0090 }
    L_0x008e:
        r6 = r9[r3];	 Catch:{ all -> 0x0090 }
    L_0x0090:
        r2 = r2 + 1;
        goto L_0x0016;
    L_0x0093:
        r2 = r8;
        goto L_0x0097;
    L_0x0095:
        r6 = r2;
        r7 = r6;
    L_0x0097:
        r14 = b(r2);
        r0 = b(r7);
        r2 = b(r6);
        r5 = 3;
        r5 = new java.lang.Object[r5];
        r5[r4] = r14;
        r5[r3] = r0;
        r5[r1] = r2;
        r14 = "%s,%s,-,%s,-,-,-";
        r14 = java.lang.String.format(r14, r5);
        return r14;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.c.d(java.lang.String):java.lang.String");
    }

    private static java.lang.String a(android.content.Context r4) {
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
        r0 = "-";
        if (r4 == 0) goto L_0x0032;
    L_0x0004:
        r4 = r4.getApplicationContext();	 Catch:{ all -> 0x0032 }
        r1 = r4.getPackageName();	 Catch:{ all -> 0x0032 }
        r4 = r4.getPackageManager();	 Catch:{ all -> 0x0033 }
        r2 = 64;	 Catch:{ all -> 0x0033 }
        r4 = r4.getPackageInfo(r1, r2);	 Catch:{ all -> 0x0033 }
        r2 = r4.versionName;	 Catch:{ all -> 0x0033 }
        r4 = a(r4);	 Catch:{ all -> 0x0033 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0033 }
        r3.<init>();	 Catch:{ all -> 0x0033 }
        r3.append(r2);	 Catch:{ all -> 0x0033 }
        r2 = "|";	 Catch:{ all -> 0x0033 }
        r3.append(r2);	 Catch:{ all -> 0x0033 }
        r3.append(r4);	 Catch:{ all -> 0x0033 }
        r0 = r3.toString();	 Catch:{ all -> 0x0033 }
        goto L_0x0033;
    L_0x0032:
        r1 = r0;
    L_0x0033:
        r4 = 2;
        r4 = new java.lang.Object[r4];
        r2 = 0;
        r1 = b(r1);
        r4[r2] = r1;
        r1 = 1;
        r0 = b(r0);
        r4[r1] = r0;
        r0 = "%s,%s,-,-,-";
        r4 = java.lang.String.format(r0, r4);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.c.a(android.content.Context):java.lang.String");
    }

    private static java.lang.String a(android.content.pm.PackageInfo r7) {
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
        r0 = "?";
        if (r7 == 0) goto L_0x004d;
    L_0x0004:
        r1 = r7.signatures;
        if (r1 == 0) goto L_0x004d;
    L_0x0008:
        r1 = r1.length;
        if (r1 != 0) goto L_0x000c;
    L_0x000b:
        goto L_0x004d;
    L_0x000c:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x004c }
        r1.<init>();	 Catch:{ all -> 0x004c }
        r2 = r7.signatures;	 Catch:{ all -> 0x004c }
        r2 = r2.length;	 Catch:{ all -> 0x004c }
        r1.append(r2);	 Catch:{ all -> 0x004c }
        r7 = r7.signatures;	 Catch:{ all -> 0x004c }
        r2 = r7.length;	 Catch:{ all -> 0x004c }
        r3 = 0;	 Catch:{ all -> 0x004c }
        r4 = 0;	 Catch:{ all -> 0x004c }
    L_0x001c:
        if (r4 >= r2) goto L_0x0047;	 Catch:{ all -> 0x004c }
    L_0x001e:
        r5 = r7[r4];	 Catch:{ all -> 0x004c }
        r6 = 0;
        r5 = r5.toByteArray();	 Catch:{ all -> 0x003b }
        r5 = com.alipay.sdk.util.n.a(r6, r5);	 Catch:{ all -> 0x003b }
        r6 = android.text.TextUtils.isEmpty(r5);	 Catch:{ all -> 0x003b }
        if (r6 == 0) goto L_0x0030;	 Catch:{ all -> 0x003b }
    L_0x002f:
        goto L_0x003b;	 Catch:{ all -> 0x003b }
    L_0x0030:
        r5 = com.alipay.sdk.util.n.f(r5);	 Catch:{ all -> 0x003b }
        r6 = 8;	 Catch:{ all -> 0x003b }
        r5 = r5.substring(r3, r6);	 Catch:{ all -> 0x003b }
        goto L_0x003c;
    L_0x003b:
        r5 = r0;
    L_0x003c:
        r6 = "-";	 Catch:{ all -> 0x004c }
        r1.append(r6);	 Catch:{ all -> 0x004c }
        r1.append(r5);	 Catch:{ all -> 0x004c }
        r4 = r4 + 1;	 Catch:{ all -> 0x004c }
        goto L_0x001c;	 Catch:{ all -> 0x004c }
    L_0x0047:
        r7 = r1.toString();	 Catch:{ all -> 0x004c }
        return r7;
    L_0x004c:
        return r0;
    L_0x004d:
        r7 = "0";
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.c.a(android.content.pm.PackageInfo):java.lang.String");
    }

    private static String a(long j) {
        String b = b("15.7.4");
        String b2 = b("h.a.3.7.4");
        Object[] objArr = new Object[3];
        objArr[0] = b;
        objArr[1] = b2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("~");
        stringBuilder.append(j);
        objArr[2] = stringBuilder.toString();
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", objArr);
    }

    private static String d() {
        String b = b(b.a(com.alipay.sdk.sys.b.a().b()).a());
        String b2 = b(com.alipay.sdk.sys.b.a().e());
        return String.format("%s,%s,-,-,-", new Object[]{b, b2});
    }

    private static String b(Context context) {
        String b = b(com.alipay.sdk.util.a.d(context));
        String b2 = b(VERSION.RELEASE);
        String b3 = b(Build.MODEL);
        String b4 = b(com.alipay.sdk.util.a.a(context).a());
        String b5 = b(com.alipay.sdk.util.a.b(context).b());
        context = b(com.alipay.sdk.util.a.a(context).b());
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", new Object[]{b, Platform.ANDROID, b2, b3, HelpFormatter.DEFAULT_OPT_PREFIX, b4, b5, "gw", context});
    }
}
