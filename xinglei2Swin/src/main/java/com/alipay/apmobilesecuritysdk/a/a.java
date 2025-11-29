package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.b;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.security.mobile.module.http.model.c;
import com.alipay.security.mobile.module.http.model.d;
import com.eclipsesource.v8.Platform;
import java.util.Map;

public final class a {
    private Context a;
    private com.alipay.apmobilesecuritysdk.b.a b = com.alipay.apmobilesecuritysdk.b.a.a();
    private int c = 4;

    public a(Context context) {
        this.a = context;
    }

    public static String a(Context context) {
        String b = b(context);
        return com.alipay.security.mobile.module.a.a.a(b) ? h.f(context) : b;
    }

    public static java.lang.String a(android.content.Context r2, java.lang.String r3) {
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
        b();	 Catch:{ all -> 0x001c }
        r0 = com.alipay.apmobilesecuritysdk.e.i.a(r3);	 Catch:{ all -> 0x001c }
        r1 = com.alipay.security.mobile.module.a.a.a(r0);	 Catch:{ all -> 0x001c }
        if (r1 != 0) goto L_0x000e;	 Catch:{ all -> 0x001c }
    L_0x000d:
        return r0;	 Catch:{ all -> 0x001c }
    L_0x000e:
        r2 = com.alipay.apmobilesecuritysdk.e.g.a(r2, r3);	 Catch:{ all -> 0x001c }
        com.alipay.apmobilesecuritysdk.e.i.a(r3, r2);	 Catch:{ all -> 0x001c }
        r3 = com.alipay.security.mobile.module.a.a.a(r2);	 Catch:{ all -> 0x001c }
        if (r3 != 0) goto L_0x001c;
    L_0x001b:
        return r2;
    L_0x001c:
        r2 = "";
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.a(android.content.Context, java.lang.String):java.lang.String");
    }

    private static boolean a() {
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
        r0 = new java.text.SimpleDateFormat;
        r1 = "yyyy-MM-dd HH:mm:ss";
        r0.<init>(r1);
        r1 = "2017-01-27 2017-01-28";
        r2 = "2017-11-10 2017-11-11";
        r3 = "2017-12-11 2017-12-12";
        r1 = new java.lang.String[]{r1, r2, r3};
        r2 = java.lang.Math.random();
        r4 = 4627448617123184640; // 0x4038000000000000 float:0.0 double:24.0;
        r2 = r2 * r4;
        r4 = 4633641066610819072; // 0x404e000000000000 float:0.0 double:60.0;
        r2 = r2 * r4;
        r2 = r2 * r4;
        r2 = (int) r2;
        r3 = 1;
        r2 = r2 * 1;
        r4 = 0;
        r5 = 0;
    L_0x0026:
        r6 = 3;
        if (r5 >= r6) goto L_0x008a;
    L_0x0029:
        r6 = r1[r5];	 Catch:{ Exception -> 0x008a }
        r7 = " ";	 Catch:{ Exception -> 0x008a }
        r6 = r6.split(r7);	 Catch:{ Exception -> 0x008a }
        if (r6 == 0) goto L_0x0087;	 Catch:{ Exception -> 0x008a }
    L_0x0033:
        r7 = r6.length;	 Catch:{ Exception -> 0x008a }
        r8 = 2;	 Catch:{ Exception -> 0x008a }
        if (r7 != r8) goto L_0x0087;	 Catch:{ Exception -> 0x008a }
    L_0x0037:
        r7 = new java.util.Date;	 Catch:{ Exception -> 0x008a }
        r7.<init>();	 Catch:{ Exception -> 0x008a }
        r8 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x008a }
        r8.<init>();	 Catch:{ Exception -> 0x008a }
        r9 = r6[r4];	 Catch:{ Exception -> 0x008a }
        r8.append(r9);	 Catch:{ Exception -> 0x008a }
        r9 = " 00:00:00";	 Catch:{ Exception -> 0x008a }
        r8.append(r9);	 Catch:{ Exception -> 0x008a }
        r8 = r8.toString();	 Catch:{ Exception -> 0x008a }
        r8 = r0.parse(r8);	 Catch:{ Exception -> 0x008a }
        r9 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x008a }
        r9.<init>();	 Catch:{ Exception -> 0x008a }
        r6 = r6[r3];	 Catch:{ Exception -> 0x008a }
        r9.append(r6);	 Catch:{ Exception -> 0x008a }
        r6 = " 23:59:59";	 Catch:{ Exception -> 0x008a }
        r9.append(r6);	 Catch:{ Exception -> 0x008a }
        r6 = r9.toString();	 Catch:{ Exception -> 0x008a }
        r6 = r0.parse(r6);	 Catch:{ Exception -> 0x008a }
        r9 = java.util.Calendar.getInstance();	 Catch:{ Exception -> 0x008a }
        r9.setTime(r6);	 Catch:{ Exception -> 0x008a }
        r6 = 13;	 Catch:{ Exception -> 0x008a }
        r9.add(r6, r2);	 Catch:{ Exception -> 0x008a }
        r6 = r9.getTime();	 Catch:{ Exception -> 0x008a }
        r8 = r7.after(r8);	 Catch:{ Exception -> 0x008a }
        if (r8 == 0) goto L_0x0087;	 Catch:{ Exception -> 0x008a }
    L_0x0080:
        r6 = r7.before(r6);	 Catch:{ Exception -> 0x008a }
        if (r6 == 0) goto L_0x0087;
    L_0x0086:
        return r3;
    L_0x0087:
        r5 = r5 + 1;
        goto L_0x0026;
    L_0x008a:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.a():boolean");
    }

    private c b(Map<String, String> map) {
        String str = "";
        try {
            Context context = this.a;
            d dVar = new d();
            String a = com.alipay.security.mobile.module.a.a.a(map, "appName", str);
            String a2 = com.alipay.security.mobile.module.a.a.a(map, "sessionId", str);
            String a3 = com.alipay.security.mobile.module.a.a.a(map, "rpcVersion", str);
            a = a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = h.d(context);
            if (com.alipay.security.mobile.module.a.a.b(a2)) {
                dVar.c = a2;
            } else {
                dVar.c = a;
            }
            dVar.d = securityToken;
            dVar.e = d;
            dVar.a = Platform.ANDROID;
            com.alipay.apmobilesecuritysdk.e.c c = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (c != null) {
                a2 = c.a;
                a = c.c;
            } else {
                a = str;
                a2 = a;
            }
            if (com.alipay.security.mobile.module.a.a.a(a2)) {
                b c2 = com.alipay.apmobilesecuritysdk.e.a.c(context);
                if (c2 != null) {
                    a2 = c2.a;
                    a = c2.c;
                }
            }
            com.alipay.apmobilesecuritysdk.e.c b = com.alipay.apmobilesecuritysdk.e.d.b();
            if (b != null) {
                str = b.a;
                securityToken = b.c;
            } else {
                securityToken = str;
            }
            if (com.alipay.security.mobile.module.a.a.a(str)) {
                b b2 = com.alipay.apmobilesecuritysdk.e.a.b();
                if (b2 != null) {
                    str = b2.a;
                    securityToken = b2.c;
                }
            }
            dVar.h = a2;
            dVar.g = str;
            dVar.j = a3;
            if (com.alipay.security.mobile.module.a.a.a(a2)) {
                dVar.b = str;
                dVar.i = securityToken;
            } else {
                dVar.b = a2;
                dVar.i = a;
            }
            dVar.f = e.a(context, map);
            return com.alipay.security.mobile.module.http.d.b(this.a, this.b.c()).a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    private static java.lang.String b(android.content.Context r2) {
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
        r0 = com.alipay.apmobilesecuritysdk.e.i.b();	 Catch:{ all -> 0x002f }
        r1 = com.alipay.security.mobile.module.a.a.a(r0);	 Catch:{ all -> 0x002f }
        if (r1 != 0) goto L_0x000b;	 Catch:{ all -> 0x002f }
    L_0x000a:
        return r0;	 Catch:{ all -> 0x002f }
    L_0x000b:
        r0 = com.alipay.apmobilesecuritysdk.e.d.b(r2);	 Catch:{ all -> 0x002f }
        if (r0 == 0) goto L_0x001d;	 Catch:{ all -> 0x002f }
    L_0x0011:
        com.alipay.apmobilesecuritysdk.e.i.a(r0);	 Catch:{ all -> 0x002f }
        r0 = r0.a;	 Catch:{ all -> 0x002f }
        r1 = com.alipay.security.mobile.module.a.a.b(r0);	 Catch:{ all -> 0x002f }
        if (r1 == 0) goto L_0x001d;	 Catch:{ all -> 0x002f }
    L_0x001c:
        return r0;	 Catch:{ all -> 0x002f }
    L_0x001d:
        r2 = com.alipay.apmobilesecuritysdk.e.a.b(r2);	 Catch:{ all -> 0x002f }
        if (r2 == 0) goto L_0x002f;	 Catch:{ all -> 0x002f }
    L_0x0023:
        com.alipay.apmobilesecuritysdk.e.i.a(r2);	 Catch:{ all -> 0x002f }
        r2 = r2.a;	 Catch:{ all -> 0x002f }
        r0 = com.alipay.security.mobile.module.a.a.b(r2);	 Catch:{ all -> 0x002f }
        if (r0 == 0) goto L_0x002f;
    L_0x002e:
        return r2;
    L_0x002f:
        r2 = "";
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.b(android.content.Context):java.lang.String");
    }

    private static void b() {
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
        r0 = "device_feature_file_name";	 Catch:{ all -> 0x0041 }
        r1 = "wallet_times";	 Catch:{ all -> 0x0041 }
        r2 = "wxcasxx_v3";	 Catch:{ all -> 0x0041 }
        r3 = "wxcasxx_v4";	 Catch:{ all -> 0x0041 }
        r4 = "wxxzyy_v1";	 Catch:{ all -> 0x0041 }
        r0 = new java.lang.String[]{r0, r1, r2, r3, r4};	 Catch:{ all -> 0x0041 }
        r1 = 0;	 Catch:{ all -> 0x0041 }
    L_0x0013:
        r2 = 5;	 Catch:{ all -> 0x0041 }
        if (r1 >= r2) goto L_0x0041;	 Catch:{ all -> 0x0041 }
    L_0x0016:
        r2 = r0[r1];	 Catch:{ all -> 0x0041 }
        r3 = new java.io.File;	 Catch:{ all -> 0x0041 }
        r4 = android.os.Environment.getExternalStorageDirectory();	 Catch:{ all -> 0x0041 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0041 }
        r6 = ".SystemConfig/";	 Catch:{ all -> 0x0041 }
        r5.<init>(r6);	 Catch:{ all -> 0x0041 }
        r5.append(r2);	 Catch:{ all -> 0x0041 }
        r2 = r5.toString();	 Catch:{ all -> 0x0041 }
        r3.<init>(r4, r2);	 Catch:{ all -> 0x0041 }
        r2 = r3.exists();	 Catch:{ all -> 0x0041 }
        if (r2 == 0) goto L_0x003e;	 Catch:{ all -> 0x0041 }
    L_0x0035:
        r2 = r3.canWrite();	 Catch:{ all -> 0x0041 }
        if (r2 == 0) goto L_0x003e;	 Catch:{ all -> 0x0041 }
    L_0x003b:
        r3.delete();	 Catch:{ all -> 0x0041 }
    L_0x003e:
        r1 = r1 + 1;
        goto L_0x0013;
    L_0x0041:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.b():void");
    }

    public final int a(Map<String, String> map) {
        String str = com.alipay.sdk.cons.b.g;
        String str2 = "tid";
        String str3 = "";
        try {
            Object obj;
            Context context;
            com.alipay.apmobilesecuritysdk.c.b bVar;
            com.alipay.security.mobile.module.http.model.a b;
            int a;
            StringBuilder stringBuilder;
            String stringBuilder2;
            int i;
            com.alipay.security.mobile.module.http.v2.a b2;
            Context context2;
            NetworkInfo networkInfo;
            ConnectivityManager connectivityManager;
            StringBuilder stringBuilder3;
            com.alipay.apmobilesecuritysdk.c.a.a(this.a, com.alipay.security.mobile.module.a.a.a(map, str2, str3), com.alipay.security.mobile.module.a.a.a(map, str, str3), a(this.a));
            String a2 = com.alipay.security.mobile.module.a.a.a(map, "appName", str3);
            b();
            b(this.a);
            a(this.a, a2);
            i.a();
            Object obj2 = null;
            if (!a()) {
                if (!com.alipay.apmobilesecuritysdk.common.a.a(this.a)) {
                    e.a();
                    if ((com.alipay.security.mobile.module.a.a.a(e.b(this.a, map), i.c()) ^ 1) == 0) {
                        String a3 = com.alipay.security.mobile.module.a.a.a(map, str2, str3);
                        String a4 = com.alipay.security.mobile.module.a.a.a(map, str, str3);
                        if (!com.alipay.security.mobile.module.a.a.b(a3) || com.alipay.security.mobile.module.a.a.a(a3, i.d())) {
                            if (!com.alipay.security.mobile.module.a.a.b(a4) || com.alipay.security.mobile.module.a.a.a(a4, i.e())) {
                                if (i.a(this.a, a2)) {
                                    if (!com.alipay.security.mobile.module.a.a.a(a(this.a, a2))) {
                                        if (com.alipay.security.mobile.module.a.a.a(b(this.a))) {
                                        }
                                        obj = null;
                                        context = this.a;
                                        com.alipay.security.mobile.module.b.b.a();
                                        h.b(context, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
                                        if (obj != null) {
                                            bVar = new com.alipay.apmobilesecuritysdk.c.b();
                                            UmidSdkWrapper.startUmidTaskSync(this.a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                                            b = b((Map) map);
                                            a = b == null ? b.a() : 2;
                                            if (a == 1) {
                                                if (a == 3) {
                                                    if (b == null) {
                                                        stringBuilder = new StringBuilder("Server error, result:");
                                                        stringBuilder.append(b.b);
                                                        stringBuilder2 = stringBuilder.toString();
                                                    } else {
                                                        stringBuilder2 = "Server error, returned null";
                                                    }
                                                    com.alipay.apmobilesecuritysdk.c.a.a(stringBuilder2);
                                                    if (com.alipay.security.mobile.module.a.a.a(a(this.a, a2))) {
                                                        i = 4;
                                                    }
                                                } else {
                                                    i = 1;
                                                }
                                                this.c = i;
                                                b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                                                context2 = this.a;
                                                networkInfo = null;
                                                connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                                                if (connectivityManager != null) {
                                                    networkInfo = connectivityManager.getActiveNetworkInfo();
                                                }
                                                if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1) {
                                                    obj2 = 1;
                                                }
                                                if (obj2 != null && h.c(context2)) {
                                                    stringBuilder3 = new StringBuilder();
                                                    stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                                                    stringBuilder3.append("/log/ap");
                                                    new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                                                }
                                                return this.c;
                                            }
                                            h.a(this.a, b.b());
                                            h.d(this.a, b.c());
                                            h.e(this.a, b.l);
                                            h.a(this.a, b.m);
                                            h.f(this.a, b.n);
                                            h.g(this.a, b.p);
                                            i.c(e.b(this.a, map));
                                            i.a(a2, b.i);
                                            i.b(b.h);
                                            i.d(b.o);
                                            str2 = com.alipay.security.mobile.module.a.a.a(map, str2, str3);
                                            if (com.alipay.security.mobile.module.a.a.b(str2) || com.alipay.security.mobile.module.a.a.a(str2, i.d())) {
                                                str2 = i.d();
                                            } else {
                                                i.e(str2);
                                            }
                                            i.e(str2);
                                            stringBuilder2 = com.alipay.security.mobile.module.a.a.a(map, str, str3);
                                            if (com.alipay.security.mobile.module.a.a.b(stringBuilder2) || com.alipay.security.mobile.module.a.a.a(stringBuilder2, i.e())) {
                                                stringBuilder2 = i.e();
                                            } else {
                                                i.f(stringBuilder2);
                                            }
                                            i.f(stringBuilder2);
                                            i.a();
                                            com.alipay.apmobilesecuritysdk.e.d.a(this.a, i.g());
                                            com.alipay.apmobilesecuritysdk.e.d.a();
                                            com.alipay.apmobilesecuritysdk.e.a.a(this.a, new b(i.b(), i.c(), i.f()));
                                            com.alipay.apmobilesecuritysdk.e.a.a();
                                            g.a(this.a, a2, i.a(a2));
                                            g.a();
                                            h.a(this.a, a2, System.currentTimeMillis());
                                        }
                                        i = 0;
                                        this.c = i;
                                        b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                                        context2 = this.a;
                                        networkInfo = null;
                                        connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                                        if (connectivityManager != null) {
                                            networkInfo = connectivityManager.getActiveNetworkInfo();
                                        }
                                        obj2 = 1;
                                        stringBuilder3 = new StringBuilder();
                                        stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                                        stringBuilder3.append("/log/ap");
                                        new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                                        return this.c;
                                    }
                                }
                            }
                        }
                    }
                    obj = 1;
                    context = this.a;
                    com.alipay.security.mobile.module.b.b.a();
                    h.b(context, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
                    if (obj != null) {
                        bVar = new com.alipay.apmobilesecuritysdk.c.b();
                        UmidSdkWrapper.startUmidTaskSync(this.a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                        b = b((Map) map);
                        if (b == null) {
                        }
                        if (a == 1) {
                            h.a(this.a, b.b());
                            h.d(this.a, b.c());
                            h.e(this.a, b.l);
                            h.a(this.a, b.m);
                            h.f(this.a, b.n);
                            h.g(this.a, b.p);
                            i.c(e.b(this.a, map));
                            i.a(a2, b.i);
                            i.b(b.h);
                            i.d(b.o);
                            str2 = com.alipay.security.mobile.module.a.a.a(map, str2, str3);
                            if (com.alipay.security.mobile.module.a.a.b(str2)) {
                            }
                            str2 = i.d();
                            i.e(str2);
                            stringBuilder2 = com.alipay.security.mobile.module.a.a.a(map, str, str3);
                            if (com.alipay.security.mobile.module.a.a.b(stringBuilder2)) {
                            }
                            stringBuilder2 = i.e();
                            i.f(stringBuilder2);
                            i.a();
                            com.alipay.apmobilesecuritysdk.e.d.a(this.a, i.g());
                            com.alipay.apmobilesecuritysdk.e.d.a();
                            com.alipay.apmobilesecuritysdk.e.a.a(this.a, new b(i.b(), i.c(), i.f()));
                            com.alipay.apmobilesecuritysdk.e.a.a();
                            g.a(this.a, a2, i.a(a2));
                            g.a();
                            h.a(this.a, a2, System.currentTimeMillis());
                        } else {
                            if (a == 3) {
                                i = 1;
                            } else {
                                if (b == null) {
                                    stringBuilder2 = "Server error, returned null";
                                } else {
                                    stringBuilder = new StringBuilder("Server error, result:");
                                    stringBuilder.append(b.b);
                                    stringBuilder2 = stringBuilder.toString();
                                }
                                com.alipay.apmobilesecuritysdk.c.a.a(stringBuilder2);
                                if (com.alipay.security.mobile.module.a.a.a(a(this.a, a2))) {
                                    i = 4;
                                }
                            }
                            this.c = i;
                            b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                            context2 = this.a;
                            networkInfo = null;
                            connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                            if (connectivityManager != null) {
                                networkInfo = connectivityManager.getActiveNetworkInfo();
                            }
                            obj2 = 1;
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                            stringBuilder3.append("/log/ap");
                            new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                            return this.c;
                        }
                    }
                    i = 0;
                    this.c = i;
                    b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                    context2 = this.a;
                    networkInfo = null;
                    connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                    if (connectivityManager != null) {
                        networkInfo = connectivityManager.getActiveNetworkInfo();
                    }
                    obj2 = 1;
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                    stringBuilder3.append("/log/ap");
                    new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                    return this.c;
                }
            }
            if (!com.alipay.security.mobile.module.a.a.a(a(this.a, a2))) {
                if (com.alipay.security.mobile.module.a.a.a(b(this.a))) {
                }
                obj = null;
                context = this.a;
                com.alipay.security.mobile.module.b.b.a();
                h.b(context, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
                if (obj != null) {
                    bVar = new com.alipay.apmobilesecuritysdk.c.b();
                    UmidSdkWrapper.startUmidTaskSync(this.a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                    b = b((Map) map);
                    if (b == null) {
                    }
                    if (a == 1) {
                        if (a == 3) {
                            if (b == null) {
                                stringBuilder = new StringBuilder("Server error, result:");
                                stringBuilder.append(b.b);
                                stringBuilder2 = stringBuilder.toString();
                            } else {
                                stringBuilder2 = "Server error, returned null";
                            }
                            com.alipay.apmobilesecuritysdk.c.a.a(stringBuilder2);
                            if (com.alipay.security.mobile.module.a.a.a(a(this.a, a2))) {
                                i = 4;
                            }
                        } else {
                            i = 1;
                        }
                        this.c = i;
                        b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                        context2 = this.a;
                        networkInfo = null;
                        connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                        if (connectivityManager != null) {
                            networkInfo = connectivityManager.getActiveNetworkInfo();
                        }
                        obj2 = 1;
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                        stringBuilder3.append("/log/ap");
                        new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                        return this.c;
                    }
                    h.a(this.a, b.b());
                    h.d(this.a, b.c());
                    h.e(this.a, b.l);
                    h.a(this.a, b.m);
                    h.f(this.a, b.n);
                    h.g(this.a, b.p);
                    i.c(e.b(this.a, map));
                    i.a(a2, b.i);
                    i.b(b.h);
                    i.d(b.o);
                    str2 = com.alipay.security.mobile.module.a.a.a(map, str2, str3);
                    if (com.alipay.security.mobile.module.a.a.b(str2)) {
                    }
                    str2 = i.d();
                    i.e(str2);
                    stringBuilder2 = com.alipay.security.mobile.module.a.a.a(map, str, str3);
                    if (com.alipay.security.mobile.module.a.a.b(stringBuilder2)) {
                    }
                    stringBuilder2 = i.e();
                    i.f(stringBuilder2);
                    i.a();
                    com.alipay.apmobilesecuritysdk.e.d.a(this.a, i.g());
                    com.alipay.apmobilesecuritysdk.e.d.a();
                    com.alipay.apmobilesecuritysdk.e.a.a(this.a, new b(i.b(), i.c(), i.f()));
                    com.alipay.apmobilesecuritysdk.e.a.a();
                    g.a(this.a, a2, i.a(a2));
                    g.a();
                    h.a(this.a, a2, System.currentTimeMillis());
                }
                i = 0;
                this.c = i;
                b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                context2 = this.a;
                networkInfo = null;
                connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager != null) {
                    networkInfo = connectivityManager.getActiveNetworkInfo();
                }
                obj2 = 1;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                stringBuilder3.append("/log/ap");
                new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                return this.c;
            }
            obj = 1;
            context = this.a;
            com.alipay.security.mobile.module.b.b.a();
            h.b(context, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
            if (obj != null) {
                bVar = new com.alipay.apmobilesecuritysdk.c.b();
                UmidSdkWrapper.startUmidTaskSync(this.a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                b = b((Map) map);
                if (b == null) {
                }
                if (a == 1) {
                    h.a(this.a, b.b());
                    h.d(this.a, b.c());
                    h.e(this.a, b.l);
                    h.a(this.a, b.m);
                    h.f(this.a, b.n);
                    h.g(this.a, b.p);
                    i.c(e.b(this.a, map));
                    i.a(a2, b.i);
                    i.b(b.h);
                    i.d(b.o);
                    str2 = com.alipay.security.mobile.module.a.a.a(map, str2, str3);
                    if (com.alipay.security.mobile.module.a.a.b(str2)) {
                    }
                    str2 = i.d();
                    i.e(str2);
                    stringBuilder2 = com.alipay.security.mobile.module.a.a.a(map, str, str3);
                    if (com.alipay.security.mobile.module.a.a.b(stringBuilder2)) {
                    }
                    stringBuilder2 = i.e();
                    i.f(stringBuilder2);
                    i.a();
                    com.alipay.apmobilesecuritysdk.e.d.a(this.a, i.g());
                    com.alipay.apmobilesecuritysdk.e.d.a();
                    com.alipay.apmobilesecuritysdk.e.a.a(this.a, new b(i.b(), i.c(), i.f()));
                    com.alipay.apmobilesecuritysdk.e.a.a();
                    g.a(this.a, a2, i.a(a2));
                    g.a();
                    h.a(this.a, a2, System.currentTimeMillis());
                } else {
                    if (a == 3) {
                        i = 1;
                    } else {
                        if (b == null) {
                            stringBuilder2 = "Server error, returned null";
                        } else {
                            stringBuilder = new StringBuilder("Server error, result:");
                            stringBuilder.append(b.b);
                            stringBuilder2 = stringBuilder.toString();
                        }
                        com.alipay.apmobilesecuritysdk.c.a.a(stringBuilder2);
                        if (com.alipay.security.mobile.module.a.a.a(a(this.a, a2))) {
                            i = 4;
                        }
                    }
                    this.c = i;
                    b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                    context2 = this.a;
                    networkInfo = null;
                    connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                    if (connectivityManager != null) {
                        networkInfo = connectivityManager.getActiveNetworkInfo();
                    }
                    obj2 = 1;
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
                    stringBuilder3.append("/log/ap");
                    new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
                    return this.c;
                }
            }
            i = 0;
            this.c = i;
            b2 = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
            context2 = this.a;
            networkInfo = null;
            connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
            if (connectivityManager != null) {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            }
            obj2 = 1;
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(context2.getFilesDir().getAbsolutePath());
            stringBuilder3.append("/log/ap");
            new com.alipay.security.mobile.module.d.b(stringBuilder3.toString(), b2).a();
        } catch (Throwable e) {
            com.alipay.apmobilesecuritysdk.c.a.a(e);
        }
        return this.c;
    }
}
