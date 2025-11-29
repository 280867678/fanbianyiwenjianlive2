package com.alipay.sdk.app;

import android.app.Activity;
import android.os.Handler;
import java.util.HashMap;

public final class PayResultActivity extends Activity {
    public static final String a = "{\"isLogin\":\"false\"}";
    public static final HashMap<String, Object> b = new HashMap();
    public static final String c = "hk.alipay.wallet";
    public static final String d = "phonecashier.pay.hash";
    public static final String e = "orderSuffix";
    public static final String f = "externalPkgName";
    public static final String g = "phonecashier.pay.result";
    public static final String h = "phonecashier.pay.resultOrderHash";
    private com.alipay.sdk.sys.a i = null;

    public static final class a {
        public static volatile String a;
        public static volatile String b;
    }

    protected void onCreate(android.os.Bundle r7) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r0 = "orderSuffix";
        super.onCreate(r7);
        r7 = r6.getIntent();	 Catch:{ all -> 0x00a8 }
        r1 = r7.getStringExtra(r0);	 Catch:{ all -> 0x00a8 }
        r1 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x00a8 }
        r1 = r1 ^ 1;	 Catch:{ all -> 0x00a8 }
        r2 = 300; // 0x12c float:4.2E-43 double:1.48E-321;	 Catch:{ all -> 0x00a8 }
        if (r1 == 0) goto L_0x003f;	 Catch:{ all -> 0x00a8 }
    L_0x0017:
        r1 = "phonecashier.pay.hash";	 Catch:{ all -> 0x00a8 }
        r1 = r7.getStringExtra(r1);	 Catch:{ all -> 0x00a8 }
        com.alipay.sdk.app.PayResultActivity.a.a = r1;	 Catch:{ all -> 0x00a8 }
        r0 = r7.getStringExtra(r0);	 Catch:{ all -> 0x00a8 }
        r1 = "externalPkgName";	 Catch:{ all -> 0x00a8 }
        r1 = r7.getStringExtra(r1);	 Catch:{ all -> 0x00a8 }
        r7 = com.alipay.sdk.sys.a.a.a(r7);	 Catch:{ all -> 0x00a8 }
        r6.i = r7;	 Catch:{ all -> 0x00a8 }
        r7 = r6.i;	 Catch:{ all -> 0x00a8 }
        if (r7 != 0) goto L_0x0036;	 Catch:{ all -> 0x00a8 }
    L_0x0033:
        r6.finish();	 Catch:{ all -> 0x00a8 }
    L_0x0036:
        r7 = com.alipay.sdk.app.PayResultActivity.a.a;	 Catch:{ all -> 0x00a8 }
        a(r6, r7, r0, r1);	 Catch:{ all -> 0x00a8 }
        a(r6, r2);	 Catch:{ all -> 0x00a8 }
        return;	 Catch:{ all -> 0x00a8 }
    L_0x003f:
        r0 = r6.i;	 Catch:{ all -> 0x00a8 }
        if (r0 != 0) goto L_0x0046;	 Catch:{ all -> 0x00a8 }
    L_0x0043:
        r6.finish();	 Catch:{ all -> 0x00a8 }
    L_0x0046:
        r0 = "phonecashier.pay.result";	 Catch:{ all -> 0x00a8 }
        r0 = r7.getStringExtra(r0);	 Catch:{ all -> 0x00a8 }
        r1 = "phonecashier.pay.resultOrderHash";	 Catch:{ all -> 0x00a8 }
        r3 = 0;	 Catch:{ all -> 0x00a8 }
        r7 = r7.getIntExtra(r1, r3);	 Catch:{ all -> 0x00a8 }
        if (r7 == 0) goto L_0x007b;	 Catch:{ all -> 0x00a8 }
    L_0x0055:
        r1 = com.alipay.sdk.app.PayResultActivity.a.a;	 Catch:{ all -> 0x00a8 }
        r3 = java.lang.String.valueOf(r7);	 Catch:{ all -> 0x00a8 }
        r1 = android.text.TextUtils.equals(r1, r3);	 Catch:{ all -> 0x00a8 }
        if (r1 != 0) goto L_0x0062;	 Catch:{ all -> 0x00a8 }
    L_0x0061:
        goto L_0x007b;	 Catch:{ all -> 0x00a8 }
    L_0x0062:
        r7 = android.text.TextUtils.isEmpty(r0);	 Catch:{ all -> 0x00a8 }
        if (r7 != 0) goto L_0x006e;	 Catch:{ all -> 0x00a8 }
    L_0x0068:
        r7 = com.alipay.sdk.app.PayResultActivity.a.a;	 Catch:{ all -> 0x00a8 }
        a(r0, r7);	 Catch:{ all -> 0x00a8 }
        goto L_0x0073;	 Catch:{ all -> 0x00a8 }
    L_0x006e:
        r7 = com.alipay.sdk.app.PayResultActivity.a.a;	 Catch:{ all -> 0x00a8 }
        a(r7);	 Catch:{ all -> 0x00a8 }
    L_0x0073:
        r7 = "";	 Catch:{ all -> 0x00a8 }
        com.alipay.sdk.app.PayResultActivity.a.a = r7;	 Catch:{ all -> 0x00a8 }
        a(r6, r2);	 Catch:{ all -> 0x00a8 }
        return;	 Catch:{ all -> 0x00a8 }
    L_0x007b:
        r0 = r6.i;	 Catch:{ all -> 0x00a8 }
        r1 = "biz";	 Catch:{ all -> 0x00a8 }
        r3 = "SchemePayWrongHashEx";	 Catch:{ all -> 0x00a8 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a8 }
        r4.<init>();	 Catch:{ all -> 0x00a8 }
        r5 = "Expected ";	 Catch:{ all -> 0x00a8 }
        r4.append(r5);	 Catch:{ all -> 0x00a8 }
        r5 = com.alipay.sdk.app.PayResultActivity.a.a;	 Catch:{ all -> 0x00a8 }
        r4.append(r5);	 Catch:{ all -> 0x00a8 }
        r5 = ", got ";	 Catch:{ all -> 0x00a8 }
        r4.append(r5);	 Catch:{ all -> 0x00a8 }
        r4.append(r7);	 Catch:{ all -> 0x00a8 }
        r7 = r4.toString();	 Catch:{ all -> 0x00a8 }
        com.alipay.sdk.app.statistic.a.a(r0, r1, r3, r7);	 Catch:{ all -> 0x00a8 }
        r7 = com.alipay.sdk.app.PayResultActivity.a.a;	 Catch:{ all -> 0x00a8 }
        a(r7);	 Catch:{ all -> 0x00a8 }
        a(r6, r2);	 Catch:{ all -> 0x00a8 }
        return;
    L_0x00a8:
        r6.finish();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayResultActivity.onCreate(android.os.Bundle):void");
    }

    private static void a(android.app.Activity r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "UTF-8";
        r1 = android.text.TextUtils.isEmpty(r6);
        if (r1 != 0) goto L_0x0066;
    L_0x0008:
        r1 = android.text.TextUtils.isEmpty(r7);
        if (r1 != 0) goto L_0x0066;
    L_0x000e:
        r1 = new android.content.Intent;
        r1.<init>();
        r2 = "hk.alipay.wallet";	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r1.setPackage(r2);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2 = new java.lang.StringBuilder;	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.<init>();	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r3 = "alipayhk://platformapi/startApp?appId=20000125&schemePaySession=";	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r3);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = java.net.URLEncoder.encode(r5, r0);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = "&orderSuffix=";	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = java.net.URLEncoder.encode(r6, r0);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = "&packageName=";	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = java.net.URLEncoder.encode(r7, r0);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = "&externalPkgName=";	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = java.net.URLEncoder.encode(r7, r0);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r2.append(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = r2.toString();	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r5 = android.net.Uri.parse(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        r1.setData(r5);	 Catch:{ UnsupportedEncodingException -> 0x0059 }
        goto L_0x005d;
    L_0x0059:
        r5 = move-exception;
        com.alipay.sdk.util.c.a(r5);
    L_0x005d:
        if (r4 == 0) goto L_0x0066;
    L_0x005f:
        r4.startActivity(r1);	 Catch:{ all -> 0x0063 }
        goto L_0x0066;
    L_0x0063:
        r4.finish();
    L_0x0066:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayResultActivity.a(android.app.Activity, java.lang.String, java.lang.String, java.lang.String):void");
    }

    private static void a(String str) {
        a.b = j.c();
        a(b, str);
    }

    private static void a(String str, String str2) {
        a.b = str;
        a(b, str2);
    }

    private static void a(Activity activity, int i) {
        new Handler().postDelayed(new f(activity), (long) i);
    }

    private static boolean a(HashMap<String, Object> hashMap, String str) {
        if (hashMap != null) {
            if (str != null) {
                hashMap = hashMap.get(str);
                if (hashMap == null) {
                    return false;
                }
                synchronized (hashMap) {
                    hashMap.notifyAll();
                }
                return true;
            }
        }
        return false;
    }
}
