package com.alipay.apmobilesecuritysdk.p016f;

import android.content.Context;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p017a.p018a.C1084c;
import com.alipay.security.mobile.module.p020c.C1091b;
import com.alipay.security.mobile.module.p020c.C1094e;
import java.util.HashMap;
import org.json.JSONObject;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: classes.dex */
public class C0972a {
    /* renamed from: a */
    public static String m2448a(Context context, String str, String str2) {
        String a;
        if (context == null || C1081a.m2018a(str)) {
            return null;
        }
        if (!C1081a.m2018a(str2)) {
            try {
                a = C1094e.m1928a(context, str, str2, "");
                if (C1081a.m2018a(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return C1084c.m2000b(C1084c.m2005a(), a);
    }

    /* renamed from: a */
    public static String m2446a(String str, String str2) {
        synchronized (C0972a.class) {
            if (C1081a.m2018a(str) || C1081a.m2018a(str2)) {
                return null;
            }
            String a = C1091b.m1932a(str);
            if (C1081a.m2018a(a)) {
                return null;
            }
            String string = new JSONObject(a).getString(str2);
            if (C1081a.m2018a(string)) {
                return null;
            }
            return C1084c.m2000b(C1084c.m2005a(), string);
        }
    }

    /* renamed from: a */
    public static void m2447a(Context context, String str, String str2, String str3) {
        if (!C1081a.m2018a(str) && !C1081a.m2018a(str2) && context != null) {
            try {
                String a = C1084c.m2003a(C1084c.m2005a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a);
                C1094e.m1927a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x0072
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    /* renamed from: a */
    public static void m2445a(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.Class<com.alipay.apmobilesecuritysdk.f.a> r0 = com.alipay.apmobilesecuritysdk.p016f.C0972a.class
            monitor-enter(r0)
            com.alipay.security.mobile.module.p017a.C1081a.m2018a(r4)     // Catch: java.lang.Throwable -> L76
            r1 = move-result     // Catch: java.lang.Throwable -> L76
            if (r1 != 0) goto L74     // Catch: java.lang.Throwable -> L76
            com.alipay.security.mobile.module.p017a.C1081a.m2018a(r5)     // Catch: java.lang.Throwable -> L76
            r1 = move-result     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L10
            goto L74
            com.alipay.security.mobile.module.p020c.C1091b.m1932a(r4)     // Catch: java.lang.Exception -> L72
            r1 = move-result     // Catch: java.lang.Exception -> L72
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L72
            r2.<init>()     // Catch: java.lang.Exception -> L72
            com.alipay.security.mobile.module.p017a.C1081a.m2014b(r1)     // Catch: java.lang.Exception -> L72
            r3 = move-result     // Catch: java.lang.Exception -> L72
            if (r3 == 0) goto L2a
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25 java.lang.Exception -> L72
            r2.<init>(r1)     // Catch: java.lang.Exception -> L25 java.lang.Exception -> L72
            goto L2a
        L25:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L72
            r2.<init>()     // Catch: java.lang.Exception -> L72
            com.alipay.security.mobile.module.p017a.p018a.C1084c.m2005a()     // Catch: java.lang.Exception -> L72
            r1 = move-result     // Catch: java.lang.Exception -> L72
            com.alipay.security.mobile.module.p017a.p018a.C1084c.m2003a(r1, r6)     // Catch: java.lang.Exception -> L72
            r6 = move-result     // Catch: java.lang.Exception -> L72
            r2.put(r5, r6)     // Catch: java.lang.Exception -> L72
            r2.toString()     // Catch: java.lang.Exception -> L72
            java.lang.System.clearProperty(r4)     // Catch: java.lang.Throwable -> L3b
        L3b:
            com.alipay.security.mobile.module.p020c.C1092c.m1931a()     // Catch: java.lang.Exception -> L72
            r5 = move-result     // Catch: java.lang.Exception -> L72
            if (r5 == 0) goto L72     // Catch: java.lang.Exception -> L72
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L72
            java.lang.String r6 = ".SystemConfig"     // Catch: java.lang.Exception -> L72
            r5.<init>(r6)     // Catch: java.lang.Exception -> L72
            java.lang.String r6 = java.io.File.separator     // Catch: java.lang.Exception -> L72
            r5.append(r6)     // Catch: java.lang.Exception -> L72
            r5.append(r4)     // Catch: java.lang.Exception -> L72
            r5.toString()     // Catch: java.lang.Exception -> L72
            r4 = move-result     // Catch: java.lang.Exception -> L72
            com.alipay.security.mobile.module.p020c.C1092c.m1931a()
            r5 = move-result
            if (r5 == 0) goto L72
            java.io.File r5 = new java.io.File
            android.os.Environment.getExternalStorageDirectory()
            r6 = move-result
            r5.<init>(r6, r4)
            r5.exists()
            r4 = move-result
            if (r4 == 0) goto L72
            r5.isFile()
            r4 = move-result
            if (r4 == 0) goto L72
            r5.delete()
        L72:
            monitor-exit(r0)
            return
            monitor-exit(r0)
            return
        L76:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.p016f.C0972a.m2445a(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
