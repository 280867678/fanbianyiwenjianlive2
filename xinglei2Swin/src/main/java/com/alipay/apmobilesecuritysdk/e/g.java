package com.alipay.apmobilesecuritysdk.e;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import com.alipay.security.mobile.module.a.a;
import com.alipay.security.mobile.module.a.a.c;
import com.alipay.security.mobile.module.c.e;

public final class g {
    public static synchronized String a(Context context, String str) {
        synchronized (g.class) {
            StringBuilder stringBuilder = new StringBuilder("openApi");
            stringBuilder.append(str);
            String a = e.a(context, "openapi_file_pri", stringBuilder.toString(), "");
            if (a.a(a)) {
                a = "";
                return a;
            }
            a = c.b(c.a(), a);
            if (a.a(a)) {
                a = "";
                return a;
            }
            return a;
        }
    }

    public static synchronized void a() {
        synchronized (g.class) {
        }
    }

    public static synchronized void a(Context context) {
        synchronized (g.class) {
            Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    public static synchronized void a(android.content.Context r3, java.lang.String r4, java.lang.String r5) {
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
        r0 = com.alipay.apmobilesecuritysdk.e.g.class;
        monitor-enter(r0);
        r1 = "openapi_file_pri";	 Catch:{ all -> 0x002e }
        r2 = 0;	 Catch:{ all -> 0x002e }
        r3 = r3.getSharedPreferences(r1, r2);	 Catch:{ all -> 0x002e }
        r3 = r3.edit();	 Catch:{ all -> 0x002e }
        if (r3 == 0) goto L_0x002c;	 Catch:{ all -> 0x002e }
    L_0x0010:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x002e }
        r2 = "openApi";	 Catch:{ all -> 0x002e }
        r1.<init>(r2);	 Catch:{ all -> 0x002e }
        r1.append(r4);	 Catch:{ all -> 0x002e }
        r4 = r1.toString();	 Catch:{ all -> 0x002e }
        r1 = com.alipay.security.mobile.module.a.a.c.a();	 Catch:{ all -> 0x002e }
        r5 = com.alipay.security.mobile.module.a.a.c.a(r1, r5);	 Catch:{ all -> 0x002e }
        r3.putString(r4, r5);	 Catch:{ all -> 0x002e }
        r3.commit();	 Catch:{ all -> 0x002e }
    L_0x002c:
        monitor-exit(r0);
        return;
    L_0x002e:
        monitor-exit(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.e.g.a(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
