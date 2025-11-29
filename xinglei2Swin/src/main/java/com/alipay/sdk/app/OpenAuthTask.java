package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.net.Uri.Builder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.c;
import com.slzhibo.library.utils.LogConstants;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public final class OpenAuthTask {
    public static final int Duplex = 5000;
    public static final int NOT_INSTALLED = 4001;
    public static final int OK = 9000;
    public static final int SYS_ERR = 4000;
    private static final Map<String, Callback> a = new ConcurrentHashMap();
    private static long b = -1;
    private static final int c = 122;
    private volatile boolean d = false;
    private final Activity e;
    private Callback f;
    private final Handler g = new Handler(Looper.getMainLooper());

    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");
        
        private String appId;

        private BizType(String str) {
            this.appId = str;
        }
    }

    public interface Callback {
        void onResult(int i, String str, Bundle bundle);
    }

    private final class a implements Runnable {
        final int a;
        final String b;
        final Bundle c;
        final /* synthetic */ OpenAuthTask d;

        private a(OpenAuthTask openAuthTask, int i, String str, Bundle bundle) {
            this.d = openAuthTask;
            this.a = i;
            this.b = str;
            this.c = bundle;
        }

        public void run() {
            if (this.d.f != null) {
                this.d.f.onResult(this.a, this.b, this.c);
            }
        }
    }

    public OpenAuthTask(Activity activity) {
        this.e = activity;
        b.a().a(activity);
    }

    public void execute(String str, BizType bizType, Map<String, String> map, Callback callback, boolean z) {
        Context context = this.e;
        String valueOf = String.valueOf(map);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("oa-");
        stringBuilder.append(bizType);
        com.alipay.sdk.sys.a aVar = new com.alipay.sdk.sys.a(context, valueOf, stringBuilder.toString());
        this.f = callback;
        if (a(aVar, str, bizType, map, z) != null) {
            com.alipay.sdk.app.statistic.a.b(this.e, aVar, "", aVar.p);
        }
    }

    private boolean a(com.alipay.sdk.sys.a r18, java.lang.String r19, com.alipay.sdk.app.OpenAuthTask.BizType r20, java.util.Map<java.lang.String, java.lang.String> r21, boolean r22) {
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
        r17 = this;
        r7 = r17;
        r8 = r18;
        r5 = r20;
        r9 = "biz";
        r0 = r7.d;
        r10 = 1;
        if (r0 == 0) goto L_0x0022;
    L_0x000d:
        r0 = r7.g;
        r8 = new com.alipay.sdk.app.OpenAuthTask$a;
        r3 = 4000; // 0xfa0 float:5.605E-42 double:1.9763E-320;
        r5 = 0;
        r6 = 0;
        r4 = "该 OpenAuthTask 已在执行";
        r1 = r8;
        r2 = r17;
        r1.<init>(r3, r4, r5);
        r0.post(r8);
        return r10;
    L_0x0022:
        r7.d = r10;
        r11 = android.os.SystemClock.elapsedRealtime();
        r0 = b;
        r0 = r11 - r0;
        r2 = 3000; // 0xbb8 float:4.204E-42 double:1.482E-320;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 > 0) goto L_0x0046;
    L_0x0032:
        r0 = r7.g;
        r8 = new com.alipay.sdk.app.OpenAuthTask$a;
        r3 = 5000; // 0x1388 float:7.006E-42 double:2.4703E-320;
        r5 = 0;
        r6 = 0;
        r4 = "3s 内重复支付";
        r1 = r8;
        r2 = r17;
        r1.<init>(r3, r4, r5);
        r0.post(r8);
        return r10;
    L_0x0046:
        b = r11;
        r0 = 32;
        r13 = com.alipay.sdk.util.n.a(r0);
        r1 = new java.util.HashMap;
        r0 = r21;
        r1.<init>(r0);
        r0 = r7.e;
        r0 = r0.getPackageName();
        r2 = "mqpPkgName";
        r1.put(r2, r0);
        r0 = "mqpScene";
        r2 = "sdk";
        r1.put(r0, r2);
        r2 = com.alipay.sdk.data.a.j();
        r2 = r2.i();
        r3 = com.alipay.sdk.data.a.j();
        r3 = r3.a;
        if (r3 == 0) goto L_0x0079;
    L_0x0077:
        if (r2 != 0) goto L_0x007b;
    L_0x0079:
        r2 = com.alipay.sdk.app.i.a;
    L_0x007b:
        r3 = r7.e;
        r14 = com.alipay.sdk.util.n.a(r8, r3, r2);
        r15 = 0;
        if (r14 == 0) goto L_0x0176;
    L_0x0084:
        r2 = r14.a(r8);
        if (r2 != 0) goto L_0x0176;
    L_0x008a:
        r2 = r14.a();
        if (r2 != 0) goto L_0x0176;
    L_0x0090:
        r2 = r14.a;
        if (r2 == 0) goto L_0x0176;
    L_0x0094:
        r2 = r2.versionCode;
        r3 = 122; // 0x7a float:1.71E-43 double:6.03E-322;
        if (r2 >= r3) goto L_0x009c;
    L_0x009a:
        goto L_0x0176;
    L_0x009c:
        r0 = com.alipay.sdk.sys.a.a(r18);	 Catch:{ all -> 0x00bc }
        r2 = "ts_scheme";	 Catch:{ all -> 0x00bc }
        r3 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x00bc }
        r3 = java.lang.String.valueOf(r3);	 Catch:{ all -> 0x00bc }
        r0.put(r2, r3);	 Catch:{ all -> 0x00bc }
        r2 = new org.json.JSONObject;	 Catch:{ all -> 0x00bc }
        r2.<init>(r0);	 Catch:{ all -> 0x00bc }
        r0 = "mqpLoc";	 Catch:{ all -> 0x00bc }
        r2 = r2.toString();	 Catch:{ all -> 0x00bc }
        r1.put(r0, r2);	 Catch:{ all -> 0x00bc }
        goto L_0x00c2;
    L_0x00bc:
        r0 = move-exception;
        r2 = "OpenAuthLocEx";	 Catch:{ all -> 0x0161 }
        com.alipay.sdk.app.statistic.a.a(r8, r9, r2, r0);	 Catch:{ all -> 0x0161 }
    L_0x00c2:
        r6 = r7.a(r5, r1);	 Catch:{ all -> 0x0161 }
        r0 = a;
        r1 = r7.f;
        r0.put(r13, r1);
        r16 = 0;
        r1 = r17;
        r2 = r11;
        r4 = r13;
        r5 = r20;
        r16 = r1.a(r2, r4, r5, r6);	 Catch:{ JSONException -> 0x00dc }
    L_0x00d9:
        r0 = r16;
        goto L_0x00e4;
    L_0x00dc:
        r0 = move-exception;
        r1 = r0;
        r0 = "JSONEx";
        com.alipay.sdk.app.statistic.a.a(r8, r9, r0, r1);
        goto L_0x00d9;
    L_0x00e4:
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 == 0) goto L_0x00ff;
    L_0x00ea:
        r0 = r7.g;
        r8 = new com.alipay.sdk.app.OpenAuthTask$a;
        r3 = 4000; // 0xfa0 float:5.605E-42 double:1.9763E-320;
        r5 = 0;
        r6 = 0;
        r4 = "参数错误";
        r1 = r8;
        r2 = r17;
        r1.<init>(r3, r4, r5);
        r0.post(r8);
        return r10;
    L_0x00ff:
        r1 = new android.net.Uri$Builder;
        r1.<init>();
        r2 = "alipays";
        r1 = r1.scheme(r2);
        r2 = "platformapi";
        r1 = r1.authority(r2);
        r2 = "startapp";
        r1 = r1.path(r2);
        r2 = "appId";
        r3 = "20001129";
        r1 = r1.appendQueryParameter(r2, r3);
        r2 = "payload";
        r0 = r1.appendQueryParameter(r2, r0);
        r0 = r0.build();
        r1 = new android.content.Intent;
        r2 = "android.intent.action.VIEW";
        r1.<init>(r2, r0);
        r0 = 268435456; // 0x10000000 float:2.5243549E-29 double:1.32624737E-315;
        r1.addFlags(r0);
        r0 = r14.a;
        r0 = r0.packageName;
        r1.setPackage(r0);
        r0 = "PgOpenStarting";	 Catch:{ all -> 0x015a }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x015a }
        r2.<init>();	 Catch:{ all -> 0x015a }
        r3 = "";	 Catch:{ all -> 0x015a }
        r2.append(r3);	 Catch:{ all -> 0x015a }
        r2.append(r11);	 Catch:{ all -> 0x015a }
        r2 = r2.toString();	 Catch:{ all -> 0x015a }
        com.alipay.sdk.app.statistic.a.b(r8, r9, r0, r2);	 Catch:{ all -> 0x015a }
        com.alipay.sdk.sys.a.a.a(r8, r13);	 Catch:{ all -> 0x015a }
        r0 = r7.e;	 Catch:{ all -> 0x015a }
        r0.startActivity(r1);	 Catch:{ all -> 0x015a }
        goto L_0x0160;
    L_0x015a:
        r0 = move-exception;
        r1 = "StartWalletEx";
        com.alipay.sdk.app.statistic.a.a(r8, r9, r1, r0);
    L_0x0160:
        return r15;
    L_0x0161:
        r0 = r7.g;
        r8 = new com.alipay.sdk.app.OpenAuthTask$a;
        r3 = 4000; // 0xfa0 float:5.605E-42 double:1.9763E-320;
        r5 = 0;
        r6 = 0;
        r4 = "业务参数错误";
        r1 = r8;
        r2 = r17;
        r1.<init>(r3, r4, r5);
        r0.post(r8);
        return r10;
    L_0x0176:
        if (r22 == 0) goto L_0x01b4;
    L_0x0178:
        r2 = java.lang.String.valueOf(r19);
        r3 = "mqpScheme";
        r1.put(r3, r2);
        r2 = "mqpNotifyName";
        r1.put(r2, r13);
        r2 = "landing";
        r1.put(r0, r2);
        r0 = r7.a(r5, r1);
        r1 = new android.content.Intent;
        r2 = r7.e;
        r3 = com.alipay.sdk.app.H5OpenAuthActivity.class;
        r1.<init>(r2, r3);
        r2 = new java.lang.Object[r10];
        r0 = android.net.Uri.encode(r0);
        r2[r15] = r0;
        r0 = "https://render.alipay.com/p/s/i?scheme=%s";
        r0 = java.lang.String.format(r0, r2);
        r2 = "url";
        r1.putExtra(r2, r0);
        com.alipay.sdk.sys.a.a.a(r8, r1);
        r0 = r7.e;
        r0.startActivity(r1);
        return r15;
    L_0x01b4:
        r0 = r7.g;
        r8 = new com.alipay.sdk.app.OpenAuthTask$a;
        r3 = 4001; // 0xfa1 float:5.607E-42 double:1.977E-320;
        r5 = 0;
        r6 = 0;
        r4 = "支付宝未安装或签名错误";
        r1 = r8;
        r2 = r17;
        r1.<init>(r3, r4, r5);
        r0.post(r8);
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.OpenAuthTask.a(com.alipay.sdk.sys.a, java.lang.String, com.alipay.sdk.app.OpenAuthTask$BizType, java.util.Map, boolean):boolean");
    }

    private String a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Builder appendQueryParameter = new Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, bizType.appId);
            if (e.a[bizType.ordinal()] == 1) {
                appendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Entry entry : map.entrySet()) {
                appendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            return appendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    private String a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.e.getPackageName());
        if (bizType != null) {
            jSONObject.put(LogConstants.APP_ID, bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.4");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    static void a(String str, int i, String str2, Bundle bundle) {
        Callback callback = (Callback) a.remove(str);
        if (callback != null) {
            try {
                callback.onResult(i, str2, bundle);
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }
}
