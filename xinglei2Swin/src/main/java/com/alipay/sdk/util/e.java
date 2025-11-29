package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.i;
import com.alipay.sdk.app.statistic.c;
import java.util.List;

public class e {
    public static final String a = "failed";
    public static final String b = "scheme_failed";
    private Activity c;
    private volatile IAlixPay d;
    private final Object e = IAlixPay.class;
    private boolean f;
    private a g;
    private final com.alipay.sdk.sys.a h;
    private ServiceConnection i = new f(this);
    private String j = null;
    private IRemoteServiceCallback k = new h(this);

    public interface a {
        void a();

        void b();
    }

    public e(Activity activity, com.alipay.sdk.sys.a aVar, a aVar2) {
        this.c = activity;
        this.h = aVar;
        this.g = aVar2;
    }

    public String a(String str) {
        String str2 = "";
        PackageInfo packageInfo = null;
        try {
            List i = com.alipay.sdk.data.a.j().i();
            if (!com.alipay.sdk.data.a.j().a || i == null) {
                i = i.a;
            }
            com.alipay.sdk.util.n.a a = n.a(this.h, this.c, i);
            String str3 = a;
            if (a != null) {
                if (!a.a(this.h)) {
                    if (!a.a()) {
                        if (n.a(a.a)) {
                            return str3;
                        }
                        if (a.a != null) {
                            if (!"com.eg.android.AlipayGphone".equals(a.a.packageName)) {
                                str2 = a.a.packageName;
                                if (a.a != null) {
                                    packageInfo = a.a;
                                }
                                a(a);
                                return a(str, str2, packageInfo);
                            }
                        }
                        str2 = n.a();
                        if (a.a != null) {
                            packageInfo = a.a;
                        }
                        a(a);
                        return a(str, str2, packageInfo);
                    }
                }
            }
            return str3;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(this.h, c.b, c.G, th);
        }
    }

    private void a(com.alipay.sdk.util.n.a aVar) throws InterruptedException {
        if (aVar != null) {
            aVar = aVar.a;
            if (aVar != null) {
                aVar = aVar.packageName;
                Intent intent = new Intent();
                intent.setClassName(aVar, "com.alipay.android.app.TransProcessPayActivity");
                try {
                    this.c.startActivity(intent);
                } catch (Throwable th) {
                    com.alipay.sdk.app.statistic.a.a(this.h, c.b, c.V, th);
                }
                Thread.sleep(200);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.lang.String r20, java.lang.String r21, android.content.pm.PackageInfo r22) {
        /*
        r19 = this;
        r1 = r19;
        r2 = r20;
        r3 = r21;
        r0 = r22;
        r4 = "sc";
        if (r0 == 0) goto L_0x000f;
    L_0x000c:
        r6 = r0.versionCode;
        goto L_0x0010;
    L_0x000f:
        r6 = 0;
    L_0x0010:
        r7 = "";
        if (r0 == 0) goto L_0x0017;
    L_0x0014:
        r0 = r0.versionName;
        goto L_0x0018;
    L_0x0017:
        r0 = r7;
    L_0x0018:
        r8 = "mspl";
        r9 = "pay bind or scheme";
        com.alipay.sdk.util.c.b(r8, r9);
        r9 = r1.h;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r3);
        r11 = "|";
        r10.append(r11);
        r10.append(r0);
        r0 = r10.toString();
        r10 = "biz";
        r12 = "PgWltVer";
        com.alipay.sdk.app.statistic.a.b(r9, r10, r12, r0);
        r0 = r1.h;
        r0 = r1.a(r2, r3, r0);
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r12 = "pay bind result: ";
        r9.append(r12);
        r9.append(r0);
        r9 = r9.toString();
        com.alipay.sdk.util.c.b(r8, r9);
        r9 = r1.c;
        r12 = r1.h;
        r13 = r12.p;
        com.alipay.sdk.app.statistic.a.a(r9, r12, r2, r13);
        r9 = com.alipay.sdk.data.a.j();
        r9 = r9.c();
        r12 = "failed";
        r13 = r12.equals(r0);
        r14 = 125; // 0x7d float:1.75E-43 double:6.2E-322;
        r15 = "com.eg.android.AlipayGphone";
        if (r13 == 0) goto L_0x0085;
    L_0x0074:
        r13 = r15.equals(r3);
        if (r13 == 0) goto L_0x0085;
    L_0x007a:
        if (r6 <= r14) goto L_0x0085;
    L_0x007c:
        if (r9 != 0) goto L_0x0085;
    L_0x007e:
        r13 = r1.h;
        r5 = "BSPNotStartByConfig";
        com.alipay.sdk.app.statistic.a.a(r13, r10, r5);
    L_0x0085:
        r5 = r12.equals(r0);
        if (r5 == 0) goto L_0x02db;
    L_0x008b:
        r5 = r15.equals(r3);
        if (r5 == 0) goto L_0x02db;
    L_0x0091:
        if (r6 <= r14) goto L_0x02db;
    L_0x0093:
        if (r9 == 0) goto L_0x02db;
    L_0x0095:
        r0 = r1.c;
        r5 = "scheme_failed";
        if (r0 == 0) goto L_0x02da;
    L_0x009b:
        r6 = r1.h;
        r0 = a(r3, r0, r6);
        if (r0 != 0) goto L_0x00a5;
    L_0x00a3:
        goto L_0x02da;
    L_0x00a5:
        r6 = new java.util.concurrent.CountDownLatch;
        r0 = 1;
        r6.<init>(r0);
        r9 = 32;
        r9 = com.alipay.sdk.util.n.a(r9);
        r12 = android.os.SystemClock.elapsedRealtime();
        r14 = r1.h;
        r15 = new java.lang.StringBuilder;
        r15.<init>();
        r15.append(r9);
        r15.append(r11);
        r15.append(r12);
        r11 = r15.toString();
        r15 = "BSPStart";
        com.alipay.sdk.app.statistic.a.b(r14, r10, r15, r11);
        r11 = r1.h;
        com.alipay.sdk.sys.a.a.a(r11, r9);
        r11 = new com.alipay.sdk.util.g;
        r11.<init>(r1, r6);
        r14 = com.alipay.sdk.app.AlipayResultActivity.a;
        r14.put(r9, r11);
        r14 = "&";
        r15 = -1;
        r14 = r2.split(r14, r15);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r15 = r14.length;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r11 = 0;
    L_0x00e6:
        r17 = 0;
        if (r11 >= r15) goto L_0x014f;
    L_0x00ea:
        r0 = r14[r11];	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r18 = r14;
        r14 = "bizcontext=";
        r14 = r0.startsWith(r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        if (r14 == 0) goto L_0x0146;
    L_0x00f6:
        r11 = "{";
        r11 = r0.indexOf(r11);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r14 = "}";
        r14 = r0.lastIndexOf(r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r17 = 1;
        r14 = r14 + 1;
        r11 = r0.substring(r11, r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r14 = r0.indexOf(r11);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r15 = 0;
        r15 = r0.substring(r15, r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r16 = r11.length();	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r14 = r14 + r16;
        r14 = r0.substring(r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r16 = r0;
        r0 = new org.json.JSONObject;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r0.<init>(r11);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r11 = r0.optString(r4);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r17 = r14;
        r14 = "h5tonative";
        r11 = r11.equals(r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        if (r11 == 0) goto L_0x013a;
    L_0x0134:
        r11 = "h5tonative_scheme";
        r0.put(r4, r11);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        goto L_0x013f;
    L_0x013a:
        r11 = "h5tonative_sdkscheme";
        r0.put(r4, r11);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
    L_0x013f:
        r4 = r17;
        r17 = r0;
        r0 = r16;
        goto L_0x0153;
    L_0x0146:
        r0 = 0;
        r17 = 1;
        r11 = r11 + 1;
        r14 = r18;
        r0 = 1;
        goto L_0x00e6;
    L_0x014f:
        r4 = r7;
        r15 = r4;
        r0 = r17;
    L_0x0153:
        r11 = android.text.TextUtils.isEmpty(r0);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        if (r11 != 0) goto L_0x0187;
    L_0x0159:
        r11 = r2.indexOf(r0);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r14 = r2.lastIndexOf(r0);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        if (r11 != r14) goto L_0x017f;
    L_0x0163:
        r11 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r11.<init>();	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r11.append(r15);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r14 = r17.toString();	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r11.append(r14);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r11.append(r4);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r4 = r11.toString();	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r0 = r2.replace(r0, r4);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r2 = r0;
        goto L_0x01a3;
    L_0x017f:
        r0 = new java.lang.RuntimeException;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r4 = "multi ctx_args";
        r0.<init>(r4);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        throw r0;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
    L_0x0187:
        r0 = new java.lang.RuntimeException;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        r4 = "empty ctx_args";
        r0.<init>(r4);	 Catch:{ Exception -> 0x0192, all -> 0x018f }
        throw r0;	 Catch:{ Exception -> 0x0192, all -> 0x018f }
    L_0x018f:
        r0 = move-exception;
        goto L_0x02ba;
    L_0x0192:
        r0 = move-exception;
        r4 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r11 = "BSPSCReplaceEx";
        r14 = r20.getBytes();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r15 = 2;
        r14 = android.util.Base64.encodeToString(r14, r15);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        com.alipay.sdk.app.statistic.a.a(r4, r10, r11, r0, r14);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
    L_0x01a3:
        r0 = new org.json.JSONObject;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0.<init>();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = "sourcePid";
        r11 = android.os.Binder.getCallingPid();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0.put(r4, r11);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = "external_info";
        r0.put(r4, r2);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = "pkgName";
        r11 = r1.c;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r11 = r11.getPackageName();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0.put(r4, r11);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = "session";
        r0.put(r4, r9);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0 = r0.toString();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = "UTF-8";
        r0 = r0.getBytes(r4);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = 2;
        r0 = android.util.Base64.encodeToString(r0, r4);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = new android.net.Uri$Builder;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4.<init>();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r9 = "alipays";
        r4 = r4.scheme(r9);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r9 = "platformapi";
        r4 = r4.authority(r9);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r9 = "startapp";
        r4 = r4.path(r9);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r9 = "appId";
        r11 = "20000125";
        r4 = r4.appendQueryParameter(r9, r11);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r9 = "mqpSchemePay";
        r4.appendQueryParameter(r9, r0);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0 = r1.h;	 Catch:{ all -> 0x0217 }
        r0 = com.alipay.sdk.sys.a.a(r0);	 Catch:{ all -> 0x0217 }
        r9 = "ts_scheme";
        r11 = java.lang.String.valueOf(r12);	 Catch:{ all -> 0x0217 }
        r0.put(r9, r11);	 Catch:{ all -> 0x0217 }
        r9 = new org.json.JSONObject;	 Catch:{ all -> 0x0217 }
        r9.<init>(r0);	 Catch:{ all -> 0x0217 }
        r0 = "mqpLoc";
        r9 = r9.toString();	 Catch:{ all -> 0x0217 }
        r4.appendQueryParameter(r0, r9);	 Catch:{ all -> 0x0217 }
        goto L_0x021f;
    L_0x0217:
        r0 = move-exception;
        r9 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r11 = "BSPLocEx";
        com.alipay.sdk.app.statistic.a.a(r9, r10, r11, r0);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
    L_0x021f:
        r0 = r4.build();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0 = r0.toString();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = new android.content.Intent;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4.<init>();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4.setPackage(r3);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = 268435456; // 0x10000000 float:2.5243549E-29 double:1.32624737E-315;
        r4.addFlags(r3);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = android.net.Uri.parse(r0);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4.setData(r3);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = r1.c;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r9 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r11 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r11 = r11.p;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        com.alipay.sdk.app.statistic.a.a(r3, r9, r2, r11);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2 = r1.c;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2.startActivity(r4);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2 = com.alipay.sdk.data.a.j();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = r1.c;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r4 = r4.getApplicationContext();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2.a(r3, r4);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2 = new java.lang.StringBuilder;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2.<init>();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = "pay scheme waiting ";
        r2.append(r3);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2.append(r0);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0 = r2.toString();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        com.alipay.sdk.util.c.b(r8, r0);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r6.await();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2 = r1.j;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = "unknown";
        r0 = r1.h;	 Catch:{ all -> 0x028b }
        r0 = com.alipay.sdk.util.l.a(r0, r2);	 Catch:{ all -> 0x028b }
        r4 = "resultStatus";
        r0 = r0.get(r4);	 Catch:{ all -> 0x028b }
        r4 = r0;
        r4 = (java.lang.String) r4;	 Catch:{ all -> 0x028b }
        if (r4 != 0) goto L_0x0294;
    L_0x0286:
        r4 = "null";
        goto L_0x0294;
    L_0x0289:
        r0 = move-exception;
        goto L_0x028d;
    L_0x028b:
        r0 = move-exception;
        r4 = r3;
    L_0x028d:
        r3 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r6 = "BSPStatEx";
        com.alipay.sdk.app.statistic.a.a(r3, r10, r6, r0);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
    L_0x0294:
        r0 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = new java.lang.StringBuilder;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3.<init>();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r6 = "BSPDone-";
        r3.append(r6);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3.append(r4);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r3 = r3.toString();	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        com.alipay.sdk.app.statistic.a.a(r0, r10, r3);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r0 = android.text.TextUtils.isEmpty(r2);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        if (r0 == 0) goto L_0x02b8;
    L_0x02b0:
        r0 = r1.h;	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        r2 = "BSPEmpty";
        com.alipay.sdk.app.statistic.a.a(r0, r10, r2);	 Catch:{ InterruptedException -> 0x02c2, all -> 0x018f }
        goto L_0x02da;
    L_0x02b8:
        r5 = r2;
        goto L_0x02da;
    L_0x02ba:
        r2 = r1.h;
        r3 = "BSPEx";
        com.alipay.sdk.app.statistic.a.a(r2, r10, r3, r0);
        goto L_0x02da;
    L_0x02c2:
        r0 = move-exception;
        r2 = r1.h;
        r3 = "BSPWaiting";
        com.alipay.sdk.app.statistic.a.a(r2, r10, r3, r0);
        r0 = com.alipay.sdk.app.k.PAY_WAITTING;
        r0 = r0.a();
        r2 = com.alipay.sdk.app.k.PAY_WAITTING;
        r2 = r2.b();
        r5 = com.alipay.sdk.app.j.a(r0, r2, r7);
    L_0x02da:
        return r5;
    L_0x02db:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String, java.lang.String, android.content.pm.PackageInfo):java.lang.String");
    }

    private static boolean a(String str, Context context, com.alipay.sdk.sys.a aVar) {
        String str2 = "BSPDetectFail";
        String str3 = c.b;
        try {
            Intent intent = new Intent("android.intent.action.MAIN", null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            com.alipay.sdk.app.statistic.a.a(aVar, str3, str2);
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, str3, str2, th);
            return false;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.lang.String r13, java.lang.String r14, com.alipay.sdk.sys.a r15) {
        /*
        r12 = this;
        r0 = new android.content.Intent;
        r0.<init>();
        r0.setPackage(r14);
        r1 = com.alipay.sdk.util.n.a(r14);
        r0.setAction(r1);
        r1 = r12.c;
        r1 = com.alipay.sdk.util.n.a(r1, r14);
        r2 = android.os.SystemClock.elapsedRealtime();
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "";
        r4.append(r5);
        r4.append(r2);
        r5 = "|";
        r4.append(r5);
        r5 = 0;
        if (r13 == 0) goto L_0x0034;
    L_0x002f:
        r6 = r13.length();
        goto L_0x0035;
    L_0x0034:
        r6 = 0;
    L_0x0035:
        r4.append(r6);
        r4 = r4.toString();
        r6 = "biz";
        r7 = "PgBindStarting";
        com.alipay.sdk.app.statistic.a.b(r15, r6, r7, r4);
        r4 = r12.c;
        r6 = r15.p;
        com.alipay.sdk.app.statistic.a.a(r4, r15, r13, r6);
        r4 = com.alipay.sdk.data.a.j();	 Catch:{ all -> 0x0079 }
        r4 = r4.h();	 Catch:{ all -> 0x0079 }
        if (r4 != 0) goto L_0x006f;
    L_0x0054:
        r4 = r12.c;	 Catch:{ all -> 0x0079 }
        r4 = r4.getApplication();	 Catch:{ all -> 0x0079 }
        r4 = r4.startService(r0);	 Catch:{ all -> 0x0079 }
        r6 = "biz";
        r7 = "stSrv";
        if (r4 == 0) goto L_0x0069;
    L_0x0064:
        r4 = r4.getPackageName();	 Catch:{ all -> 0x0079 }
        goto L_0x006b;
    L_0x0069:
        r4 = "null";
    L_0x006b:
        com.alipay.sdk.app.statistic.a.b(r15, r6, r7, r4);	 Catch:{ all -> 0x0079 }
        goto L_0x0081;
    L_0x006f:
        r4 = "biz";
        r6 = "stSrv";
        r7 = "skipped";
        com.alipay.sdk.app.statistic.a.b(r15, r4, r6, r7);	 Catch:{ all -> 0x0079 }
        goto L_0x0081;
    L_0x0079:
        r4 = move-exception;
        r6 = "biz";
        r7 = "TryStartServiceEx";
        com.alipay.sdk.app.statistic.a.a(r15, r6, r7, r4);	 Catch:{ all -> 0x02d2 }
    L_0x0081:
        r4 = r12.c;	 Catch:{ all -> 0x02d2 }
        r4 = r4.getApplicationContext();	 Catch:{ all -> 0x02d2 }
        r6 = r12.i;	 Catch:{ all -> 0x02d2 }
        r7 = 1;
        r0 = r4.bindService(r0, r6, r7);	 Catch:{ all -> 0x02d2 }
        if (r0 == 0) goto L_0x02ca;
    L_0x0090:
        r0 = r12.e;
        monitor-enter(r0);
        r4 = r12.d;	 Catch:{ all -> 0x02c7 }
        if (r4 != 0) goto L_0x00ae;
    L_0x0097:
        r4 = r12.e;	 Catch:{ InterruptedException -> 0x00a6 }
        r6 = com.alipay.sdk.data.a.j();	 Catch:{ InterruptedException -> 0x00a6 }
        r6 = r6.a();	 Catch:{ InterruptedException -> 0x00a6 }
        r8 = (long) r6;	 Catch:{ InterruptedException -> 0x00a6 }
        r4.wait(r8);	 Catch:{ InterruptedException -> 0x00a6 }
        goto L_0x00ae;
    L_0x00a6:
        r4 = move-exception;
        r6 = "biz";
        r8 = "BindWaitTimeoutEx";
        com.alipay.sdk.app.statistic.a.a(r15, r6, r8, r4);	 Catch:{ all -> 0x02c7 }
    L_0x00ae:
        monitor-exit(r0);	 Catch:{ all -> 0x02c7 }
        r0 = 0;
        r4 = r12.d;	 Catch:{ all -> 0x0214 }
        if (r4 != 0) goto L_0x012d;
    L_0x00b4:
        r2 = r12.c;	 Catch:{ all -> 0x0214 }
        r14 = com.alipay.sdk.util.n.a(r2, r14);	 Catch:{ all -> 0x0214 }
        r2 = "biz";
        r3 = "ClientBindFailed";
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0214 }
        r4.<init>();	 Catch:{ all -> 0x0214 }
        r4.append(r1);	 Catch:{ all -> 0x0214 }
        r1 = "|";
        r4.append(r1);	 Catch:{ all -> 0x0214 }
        r4.append(r14);	 Catch:{ all -> 0x0214 }
        r14 = r4.toString();	 Catch:{ all -> 0x0214 }
        com.alipay.sdk.app.statistic.a.a(r15, r2, r3, r14);	 Catch:{ all -> 0x0214 }
        r14 = "failed";
        r1 = r12.d;	 Catch:{ all -> 0x00e0 }
        r2 = r12.k;	 Catch:{ all -> 0x00e0 }
        r1.unregisterCallback(r2);	 Catch:{ all -> 0x00e0 }
        goto L_0x00e4;
    L_0x00e0:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x00e4:
        r1 = r12.c;	 Catch:{ all -> 0x00f0 }
        r1 = r1.getApplicationContext();	 Catch:{ all -> 0x00f0 }
        r2 = r12.i;	 Catch:{ all -> 0x00f0 }
        r1.unbindService(r2);	 Catch:{ all -> 0x00f0 }
        goto L_0x00f4;
    L_0x00f0:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x00f4:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = android.os.SystemClock.elapsedRealtime();
        r1.append(r2);
        r1 = r1.toString();
        r2 = "biz";
        r3 = "PgBindEnd";
        com.alipay.sdk.app.statistic.a.b(r15, r2, r3, r1);
        r1 = r12.c;
        r2 = r15.p;
        com.alipay.sdk.app.statistic.a.a(r1, r15, r13, r2);
        r12.g = r0;
        r12.k = r0;
        r12.i = r0;
        r12.d = r0;
        r13 = r12.f;
        if (r13 == 0) goto L_0x012c;
    L_0x0123:
        r13 = r12.c;
        if (r13 == 0) goto L_0x012c;
    L_0x0127:
        r13.setRequestedOrientation(r5);
        r12.f = r5;
    L_0x012c:
        return r14;
    L_0x012d:
        r8 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x0214 }
        r14 = "biz";
        r1 = "PgBinded";
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0214 }
        r4.<init>();	 Catch:{ all -> 0x0214 }
        r6 = "";
        r4.append(r6);	 Catch:{ all -> 0x0214 }
        r4.append(r8);	 Catch:{ all -> 0x0214 }
        r4 = r4.toString();	 Catch:{ all -> 0x0214 }
        com.alipay.sdk.app.statistic.a.b(r15, r14, r1, r4);	 Catch:{ all -> 0x0214 }
        r14 = r12.g;	 Catch:{ all -> 0x0214 }
        if (r14 == 0) goto L_0x0152;
    L_0x014d:
        r14 = r12.g;	 Catch:{ all -> 0x0214 }
        r14.a();	 Catch:{ all -> 0x0214 }
    L_0x0152:
        r14 = r12.c;	 Catch:{ all -> 0x0214 }
        r14 = r14.getRequestedOrientation();	 Catch:{ all -> 0x0214 }
        if (r14 != 0) goto L_0x0161;
    L_0x015a:
        r14 = r12.c;	 Catch:{ all -> 0x0214 }
        r14.setRequestedOrientation(r7);	 Catch:{ all -> 0x0214 }
        r12.f = r7;	 Catch:{ all -> 0x0214 }
    L_0x0161:
        r14 = r12.d;	 Catch:{ all -> 0x0168 }
        r14 = r14.getVersion();	 Catch:{ all -> 0x0168 }
        goto L_0x016d;
    L_0x0168:
        r14 = move-exception;
        com.alipay.sdk.util.c.a(r14);	 Catch:{ all -> 0x0214 }
        r14 = 0;
    L_0x016d:
        r1 = r12.d;	 Catch:{ all -> 0x0214 }
        r4 = r12.k;	 Catch:{ all -> 0x0214 }
        r1.registerCallback(r4);	 Catch:{ all -> 0x0214 }
        r6 = android.os.SystemClock.elapsedRealtime();	 Catch:{ all -> 0x0214 }
        r1 = "biz";
        r4 = "PgBindPay";
        r10 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0214 }
        r10.<init>();	 Catch:{ all -> 0x0214 }
        r11 = "";
        r10.append(r11);	 Catch:{ all -> 0x0214 }
        r10.append(r6);	 Catch:{ all -> 0x0214 }
        r10 = r10.toString();	 Catch:{ all -> 0x0214 }
        com.alipay.sdk.app.statistic.a.b(r15, r1, r4, r10);	 Catch:{ all -> 0x0214 }
        r1 = 2;
        if (r14 < r1) goto L_0x01b9;
    L_0x0193:
        r14 = com.alipay.sdk.sys.a.a(r15);	 Catch:{ all -> 0x0214 }
        r1 = "ts_bind";
        r2 = java.lang.String.valueOf(r2);	 Catch:{ all -> 0x0214 }
        r14.put(r1, r2);	 Catch:{ all -> 0x0214 }
        r1 = "ts_bend";
        r2 = java.lang.String.valueOf(r8);	 Catch:{ all -> 0x0214 }
        r14.put(r1, r2);	 Catch:{ all -> 0x0214 }
        r1 = "ts_pay";
        r2 = java.lang.String.valueOf(r6);	 Catch:{ all -> 0x0214 }
        r14.put(r1, r2);	 Catch:{ all -> 0x0214 }
        r1 = r12.d;	 Catch:{ all -> 0x0214 }
        r14 = r1.pay02(r13, r14);	 Catch:{ all -> 0x0214 }
        goto L_0x01bf;
    L_0x01b9:
        r14 = r12.d;	 Catch:{ all -> 0x0214 }
        r14 = r14.Pay(r13);	 Catch:{ all -> 0x0214 }
    L_0x01bf:
        r1 = r12.d;	 Catch:{ all -> 0x01c7 }
        r2 = r12.k;	 Catch:{ all -> 0x01c7 }
        r1.unregisterCallback(r2);	 Catch:{ all -> 0x01c7 }
        goto L_0x01cb;
    L_0x01c7:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x01cb:
        r1 = r12.c;	 Catch:{ all -> 0x01d7 }
        r1 = r1.getApplicationContext();	 Catch:{ all -> 0x01d7 }
        r2 = r12.i;	 Catch:{ all -> 0x01d7 }
        r1.unbindService(r2);	 Catch:{ all -> 0x01d7 }
        goto L_0x01db;
    L_0x01d7:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x01db:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = android.os.SystemClock.elapsedRealtime();
        r1.append(r2);
        r1 = r1.toString();
        r2 = "biz";
        r3 = "PgBindEnd";
        com.alipay.sdk.app.statistic.a.b(r15, r2, r3, r1);
        r1 = r12.c;
        r2 = r15.p;
        com.alipay.sdk.app.statistic.a.a(r1, r15, r13, r2);
        r12.g = r0;
        r12.k = r0;
        r12.i = r0;
        r12.d = r0;
        r13 = r12.f;
        if (r13 == 0) goto L_0x0270;
    L_0x020a:
        r13 = r12.c;
        if (r13 == 0) goto L_0x0270;
    L_0x020e:
        r13.setRequestedOrientation(r5);
        r12.f = r5;
        goto L_0x0270;
    L_0x0214:
        r14 = move-exception;
        r1 = "biz";
        r2 = "ClientBindException";
        com.alipay.sdk.app.statistic.a.a(r15, r1, r2, r14);	 Catch:{ all -> 0x0271 }
        r14 = com.alipay.sdk.app.j.c();	 Catch:{ all -> 0x0271 }
        r1 = r12.d;	 Catch:{ all -> 0x0228 }
        r2 = r12.k;	 Catch:{ all -> 0x0228 }
        r1.unregisterCallback(r2);	 Catch:{ all -> 0x0228 }
        goto L_0x022c;
    L_0x0228:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x022c:
        r1 = r12.c;	 Catch:{ all -> 0x0238 }
        r1 = r1.getApplicationContext();	 Catch:{ all -> 0x0238 }
        r2 = r12.i;	 Catch:{ all -> 0x0238 }
        r1.unbindService(r2);	 Catch:{ all -> 0x0238 }
        goto L_0x023c;
    L_0x0238:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x023c:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = android.os.SystemClock.elapsedRealtime();
        r1.append(r2);
        r1 = r1.toString();
        r2 = "biz";
        r3 = "PgBindEnd";
        com.alipay.sdk.app.statistic.a.b(r15, r2, r3, r1);
        r1 = r12.c;
        r2 = r15.p;
        com.alipay.sdk.app.statistic.a.a(r1, r15, r13, r2);
        r12.g = r0;
        r12.k = r0;
        r12.i = r0;
        r12.d = r0;
        r13 = r12.f;
        if (r13 == 0) goto L_0x0270;
    L_0x026b:
        r13 = r12.c;
        if (r13 == 0) goto L_0x0270;
    L_0x026f:
        goto L_0x020e;
    L_0x0270:
        return r14;
    L_0x0271:
        r14 = move-exception;
        r1 = r12.d;	 Catch:{ all -> 0x027a }
        r2 = r12.k;	 Catch:{ all -> 0x027a }
        r1.unregisterCallback(r2);	 Catch:{ all -> 0x027a }
        goto L_0x027e;
    L_0x027a:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x027e:
        r1 = r12.c;	 Catch:{ all -> 0x028a }
        r1 = r1.getApplicationContext();	 Catch:{ all -> 0x028a }
        r2 = r12.i;	 Catch:{ all -> 0x028a }
        r1.unbindService(r2);	 Catch:{ all -> 0x028a }
        goto L_0x028e;
    L_0x028a:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);
    L_0x028e:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = android.os.SystemClock.elapsedRealtime();
        r1.append(r2);
        r1 = r1.toString();
        r2 = "biz";
        r3 = "PgBindEnd";
        com.alipay.sdk.app.statistic.a.b(r15, r2, r3, r1);
        r1 = r12.c;
        r2 = r15.p;
        com.alipay.sdk.app.statistic.a.a(r1, r15, r13, r2);
        r12.g = r0;
        r12.k = r0;
        r12.i = r0;
        r12.d = r0;
        r13 = r12.f;
        if (r13 == 0) goto L_0x02c6;
    L_0x02bd:
        r13 = r12.c;
        if (r13 == 0) goto L_0x02c6;
    L_0x02c1:
        r13.setRequestedOrientation(r5);
        r12.f = r5;
    L_0x02c6:
        throw r14;
    L_0x02c7:
        r13 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x02c7 }
        throw r13;
    L_0x02ca:
        r13 = new java.lang.Throwable;	 Catch:{ all -> 0x02d2 }
        r14 = "bindService fail";
        r13.<init>(r14);	 Catch:{ all -> 0x02d2 }
        throw r13;	 Catch:{ all -> 0x02d2 }
    L_0x02d2:
        r13 = move-exception;
        r14 = "biz";
        r0 = "ClientBindServiceFailed";
        com.alipay.sdk.app.statistic.a.a(r15, r14, r0, r13);
        r13 = "failed";
        return r13;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String, java.lang.String, com.alipay.sdk.sys.a):java.lang.String");
    }

    public void a() {
        this.c = null;
    }
}
