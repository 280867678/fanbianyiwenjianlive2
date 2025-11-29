package com.alipay.sdk.app;

import android.app.Activity;
import android.os.Bundle;
import com.alipay.sdk.util.l;
import java.util.concurrent.ConcurrentHashMap;

public class AlipayResultActivity extends Activity {
    public static final ConcurrentHashMap<String, a> a = new ConcurrentHashMap();

    public interface a {
        void a(int i, String str, String str2);
    }

    protected void onCreate(android.os.Bundle r12) {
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
        r11 = this;
        r0 = "result";
        r1 = "session";
        r2 = "biz";
        super.onCreate(r12);
        r12 = r11.getIntent();	 Catch:{ all -> 0x0106 }
        r3 = 0;
        r4 = r12.getStringExtra(r1);	 Catch:{ all -> 0x00f7 }
        r5 = r12.getBundleExtra(r0);	 Catch:{ all -> 0x00f7 }
        r6 = "scene";	 Catch:{ all -> 0x00f7 }
        r6 = r12.getStringExtra(r6);	 Catch:{ all -> 0x00f7 }
        r3 = com.alipay.sdk.sys.a.a.a(r4);	 Catch:{ all -> 0x00f7 }
        if (r3 != 0) goto L_0x0026;	 Catch:{ all -> 0x00f7 }
    L_0x0022:
        r11.finish();	 Catch:{ all -> 0x00f7 }
        return;	 Catch:{ all -> 0x00f7 }
    L_0x0026:
        r7 = "BSPSession";	 Catch:{ all -> 0x00f7 }
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00f7 }
        r8.<init>();	 Catch:{ all -> 0x00f7 }
        r8.append(r4);	 Catch:{ all -> 0x00f7 }
        r9 = "|";	 Catch:{ all -> 0x00f7 }
        r8.append(r9);	 Catch:{ all -> 0x00f7 }
        r9 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x00f7 }
        r8.append(r9);	 Catch:{ all -> 0x00f7 }
        r8 = r8.toString();	 Catch:{ all -> 0x00f7 }
        com.alipay.sdk.app.statistic.a.b(r3, r2, r7, r8);	 Catch:{ all -> 0x00f7 }
        r7 = "mqpSchemePay";	 Catch:{ all -> 0x0106 }
        r6 = android.text.TextUtils.equals(r7, r6);	 Catch:{ all -> 0x0106 }
        if (r6 == 0) goto L_0x0050;	 Catch:{ all -> 0x0106 }
    L_0x004c:
        r11.a(r4, r5);	 Catch:{ all -> 0x0106 }
        return;	 Catch:{ all -> 0x0106 }
    L_0x0050:
        r6 = android.text.TextUtils.isEmpty(r4);	 Catch:{ all -> 0x0106 }
        if (r6 != 0) goto L_0x0058;	 Catch:{ all -> 0x0106 }
    L_0x0056:
        if (r5 != 0) goto L_0x00b1;	 Catch:{ all -> 0x0106 }
    L_0x0058:
        r6 = r12.getData();	 Catch:{ all -> 0x0106 }
        if (r6 == 0) goto L_0x00b1;
    L_0x005e:
        r12 = r12.getData();	 Catch:{ all -> 0x00a6 }
        r12 = r12.getQuery();	 Catch:{ all -> 0x00a6 }
        r6 = new java.lang.String;	 Catch:{ all -> 0x00a6 }
        r7 = 2;	 Catch:{ all -> 0x00a6 }
        r12 = android.util.Base64.decode(r12, r7);	 Catch:{ all -> 0x00a6 }
        r7 = "UTF-8";	 Catch:{ all -> 0x00a6 }
        r6.<init>(r12, r7);	 Catch:{ all -> 0x00a6 }
        r12 = new org.json.JSONObject;	 Catch:{ all -> 0x00a6 }
        r12.<init>(r6);	 Catch:{ all -> 0x00a6 }
        r0 = r12.getJSONObject(r0);	 Catch:{ all -> 0x00a6 }
        r4 = r12.getString(r1);	 Catch:{ all -> 0x00a6 }
        r12 = "BSPUriSession";	 Catch:{ all -> 0x00a6 }
        com.alipay.sdk.app.statistic.a.b(r3, r2, r12, r4);	 Catch:{ all -> 0x00a6 }
        r12 = new android.os.Bundle;	 Catch:{ all -> 0x00a6 }
        r12.<init>();	 Catch:{ all -> 0x00a6 }
        r1 = r0.keys();	 Catch:{ all -> 0x00a3 }
    L_0x008d:
        r5 = r1.hasNext();	 Catch:{ all -> 0x00a3 }
        if (r5 == 0) goto L_0x00a1;	 Catch:{ all -> 0x00a3 }
    L_0x0093:
        r5 = r1.next();	 Catch:{ all -> 0x00a3 }
        r5 = (java.lang.String) r5;	 Catch:{ all -> 0x00a3 }
        r6 = r0.getString(r5);	 Catch:{ all -> 0x00a3 }
        r12.putString(r5, r6);	 Catch:{ all -> 0x00a3 }
        goto L_0x008d;
    L_0x00a1:
        r5 = r12;
        goto L_0x00b1;
    L_0x00a3:
        r0 = move-exception;
        r5 = r12;
        goto L_0x00a7;
    L_0x00a6:
        r0 = move-exception;
    L_0x00a7:
        r12 = "BSPResEx";	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.a(r3, r2, r12, r0);	 Catch:{ all -> 0x0106 }
        r12 = "ParseSchemeQueryError";	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.a(r3, r2, r12, r0);	 Catch:{ all -> 0x0106 }
    L_0x00b1:
        r12 = android.text.TextUtils.isEmpty(r4);	 Catch:{ all -> 0x0106 }
        r0 = "";
        if (r12 != 0) goto L_0x00ee;
    L_0x00b9:
        if (r5 != 0) goto L_0x00bc;
    L_0x00bb:
        goto L_0x00ee;
    L_0x00bc:
        r12 = "PgReturn";	 Catch:{ all -> 0x00e4 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00e4 }
        r1.<init>();	 Catch:{ all -> 0x00e4 }
        r1.append(r0);	 Catch:{ all -> 0x00e4 }
        r6 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x00e4 }
        r1.append(r6);	 Catch:{ all -> 0x00e4 }
        r1 = r1.toString();	 Catch:{ all -> 0x00e4 }
        com.alipay.sdk.app.statistic.a.b(r3, r2, r12, r1);	 Catch:{ all -> 0x00e4 }
        r12 = 9000; // 0x2328 float:1.2612E-41 double:4.4466E-320;	 Catch:{ all -> 0x00e4 }
        r1 = "OK";	 Catch:{ all -> 0x00e4 }
        com.alipay.sdk.app.OpenAuthTask.a(r4, r12, r1, r5);	 Catch:{ all -> 0x00e4 }
        r12 = r3.p;	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.b(r11, r3, r0, r12);	 Catch:{ all -> 0x0106 }
        r11.finish();	 Catch:{ all -> 0x0106 }
        goto L_0x0109;	 Catch:{ all -> 0x0106 }
    L_0x00e4:
        r12 = move-exception;	 Catch:{ all -> 0x0106 }
        r1 = r3.p;	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.b(r11, r3, r0, r1);	 Catch:{ all -> 0x0106 }
        r11.finish();	 Catch:{ all -> 0x0106 }
        throw r12;	 Catch:{ all -> 0x0106 }
    L_0x00ee:
        r12 = r3.p;	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.b(r11, r3, r0, r12);	 Catch:{ all -> 0x0106 }
        r11.finish();	 Catch:{ all -> 0x0106 }
        goto L_0x0109;	 Catch:{ all -> 0x0106 }
    L_0x00f7:
        r12 = move-exception;	 Catch:{ all -> 0x0106 }
        r0 = "BSPSerError";	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.a(r3, r2, r0, r12);	 Catch:{ all -> 0x0106 }
        r0 = "ParseBundleSerializableError";	 Catch:{ all -> 0x0106 }
        com.alipay.sdk.app.statistic.a.a(r3, r2, r0, r12);	 Catch:{ all -> 0x0106 }
        r11.finish();	 Catch:{ all -> 0x0106 }
        return;
    L_0x0106:
        r11.finish();
    L_0x0109:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.AlipayResultActivity.onCreate(android.os.Bundle):void");
    }

    private void a(String str, Bundle bundle) {
        a aVar = (a) a.remove(str);
        if (aVar == null) {
            finish();
            return;
        }
        try {
            aVar.a(bundle.getInt("endCode"), bundle.getString(l.b), bundle.getString(l.c));
        } finally {
            finish();
        }
    }
}
