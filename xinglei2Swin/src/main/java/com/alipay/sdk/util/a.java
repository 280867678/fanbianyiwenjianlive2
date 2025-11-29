package com.alipay.sdk.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.slzhibo.library.analytics.AopConstants;

public class a {
    private static final String a = "00:00:00:00:00:00";
    private static a c;
    private String b;

    public String a() {
        return "000000000000000";
    }

    public String b() {
        return "000000000000000";
    }

    public static a a(Context context) {
        if (c == null) {
            c = new a(context);
        }
        return c;
    }

    private a(Context context) {
        String str = a;
        try {
            this.b = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
            if (TextUtils.isEmpty(this.b) == null) {
            }
        } catch (Throwable e) {
            c.a(e);
        } finally {
            if (TextUtils.isEmpty(this.b)) {
                this.b = str;
            }
        }
    }

    public String c() {
        String b = b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(b);
        stringBuilder.append("|");
        b = stringBuilder.toString();
        Object a = a();
        if (TextUtils.isEmpty(a)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(b);
            stringBuilder.append("000000000000000");
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(b);
        stringBuilder2.append(a);
        return stringBuilder2.toString();
    }

    public String d() {
        return this.b;
    }

    public static com.alipay.sdk.util.d b(android.content.Context r1) {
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
        r1 = r1.getApplicationContext();
        r0 = "connectivity";
        r1 = r1.getSystemService(r0);
        r1 = (android.net.ConnectivityManager) r1;
        r1 = r1.getActiveNetworkInfo();	 Catch:{ Exception -> 0x0030 }
        if (r1 == 0) goto L_0x0021;	 Catch:{ Exception -> 0x0030 }
    L_0x0012:
        r0 = r1.getType();	 Catch:{ Exception -> 0x0030 }
        if (r0 != 0) goto L_0x0021;	 Catch:{ Exception -> 0x0030 }
    L_0x0018:
        r1 = r1.getSubtype();	 Catch:{ Exception -> 0x0030 }
        r1 = com.alipay.sdk.util.d.a(r1);	 Catch:{ Exception -> 0x0030 }
        return r1;	 Catch:{ Exception -> 0x0030 }
    L_0x0021:
        if (r1 == 0) goto L_0x002d;	 Catch:{ Exception -> 0x0030 }
    L_0x0023:
        r1 = r1.getType();	 Catch:{ Exception -> 0x0030 }
        r0 = 1;	 Catch:{ Exception -> 0x0030 }
        if (r1 != r0) goto L_0x002d;	 Catch:{ Exception -> 0x0030 }
    L_0x002a:
        r1 = com.alipay.sdk.util.d.a;	 Catch:{ Exception -> 0x0030 }
        return r1;	 Catch:{ Exception -> 0x0030 }
    L_0x002d:
        r1 = com.alipay.sdk.util.d.NONE;	 Catch:{ Exception -> 0x0030 }
        return r1;
    L_0x0030:
        r1 = com.alipay.sdk.util.d.NONE;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.a.b(android.content.Context):com.alipay.sdk.util.d");
    }

    public static String c(Context context) {
        return a(context).c().substring(0, 8);
    }

    public static java.lang.String d(android.content.Context r1) {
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
        if (r1 != 0) goto L_0x0005;
    L_0x0004:
        return r0;
    L_0x0005:
        r1 = r1.getResources();	 Catch:{ all -> 0x0014 }
        r1 = r1.getConfiguration();	 Catch:{ all -> 0x0014 }
        r1 = r1.locale;	 Catch:{ all -> 0x0014 }
        r1 = r1.toString();	 Catch:{ all -> 0x0014 }
        return r1;
    L_0x0014:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.a.d(android.content.Context):java.lang.String");
    }
}
