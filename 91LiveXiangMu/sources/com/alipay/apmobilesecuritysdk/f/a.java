package com.alipay.apmobilesecuritysdk.f;

import android.content.Context;
import com.alipay.security.mobile.module.a.a.c;
import com.alipay.security.mobile.module.c.b;
import com.alipay.security.mobile.module.c.e;
import java.util.HashMap;
import org.json.JSONObject;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:92)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
    */
/* loaded from: classes2.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String a2;
        if (context == null || com.alipay.security.mobile.module.a.a.a(str)) {
            return null;
        }
        if (!com.alipay.security.mobile.module.a.a.a(str2)) {
            try {
                a2 = e.a(context, str, str2, "");
                if (com.alipay.security.mobile.module.a.a.a(a2)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return c.b(c.a(), a2);
    }

    public static String a(String str, String str2) {
        synchronized (a.class) {
            if (com.alipay.security.mobile.module.a.a.a(str) || com.alipay.security.mobile.module.a.a.a(str2)) {
                return null;
            }
            String a2 = b.a(str);
            if (com.alipay.security.mobile.module.a.a.a(a2)) {
                return null;
            }
            String string = new JSONObject(a2).getString(str2);
            if (com.alipay.security.mobile.module.a.a.a(string)) {
                return null;
            }
            return c.b(c.a(), string);
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (!com.alipay.security.mobile.module.a.a.a(str) && !com.alipay.security.mobile.module.a.a.a(str2) && context != null) {
            try {
                String a2 = c.a(c.a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, a2);
                e.a(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x0073
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public static void a(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.Class<com.alipay.apmobilesecuritysdk.f.a> r0 = com.alipay.apmobilesecuritysdk.f.a.class
            monitor-enter(r0)
            com.alipay.security.mobile.module.a.a.a(r4)     // Catch: all -> 0x0077
            r1 = move-result     // Catch: all -> 0x0077
            if (r1 != 0) goto L_0x0075     // Catch: all -> 0x0077
            com.alipay.security.mobile.module.a.a.a(r5)     // Catch: all -> 0x0077
            r1 = move-result     // Catch: all -> 0x0077
            if (r1 == 0) goto L_0x0010
            goto L_0x0075
            com.alipay.security.mobile.module.c.b.a(r4)     // Catch: Exception -> 0x0073
            r1 = move-result     // Catch: Exception -> 0x0073
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Exception -> 0x0073
            r2.<init>()     // Catch: Exception -> 0x0073
            com.alipay.security.mobile.module.a.a.b(r1)     // Catch: Exception -> 0x0073
            r3 = move-result     // Catch: Exception -> 0x0073
            if (r3 == 0) goto L_0x002a
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Exception -> 0x0025, Exception -> 0x0073
            r2.<init>(r1)     // Catch: Exception -> 0x0025, Exception -> 0x0073
            goto L_0x002a
        L_0x0025:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Exception -> 0x0073
            r2.<init>()     // Catch: Exception -> 0x0073
            com.alipay.security.mobile.module.a.a.c.a()     // Catch: Exception -> 0x0073
            r1 = move-result     // Catch: Exception -> 0x0073
            com.alipay.security.mobile.module.a.a.c.a(r1, r6)     // Catch: Exception -> 0x0073
            r6 = move-result     // Catch: Exception -> 0x0073
            r2.put(r5, r6)     // Catch: Exception -> 0x0073
            r2.toString()     // Catch: Exception -> 0x0073
            java.lang.System.clearProperty(r4)     // Catch: all -> 0x003b
        L_0x003b:
            com.alipay.security.mobile.module.c.c.a()     // Catch: Exception -> 0x0073
            r5 = move-result     // Catch: Exception -> 0x0073
            if (r5 == 0) goto L_0x0073     // Catch: Exception -> 0x0073
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x0073
            java.lang.String r6 = ".SystemConfig"     // Catch: Exception -> 0x0073
            r5.<init>(r6)     // Catch: Exception -> 0x0073
            java.lang.String r6 = java.io.File.separator     // Catch: Exception -> 0x0073
            r5.append(r6)     // Catch: Exception -> 0x0073
            r5.append(r4)     // Catch: Exception -> 0x0073
            r5.toString()     // Catch: Exception -> 0x0073
            r4 = move-result     // Catch: Exception -> 0x0073
            com.alipay.security.mobile.module.c.c.a()
            r5 = move-result
            if (r5 == 0) goto L_0x0073
            java.io.File r5 = new java.io.File
            android.os.Environment.getExternalStorageDirectory()
            r6 = move-result
            r5.<init>(r6, r4)
            r5.exists()
            r4 = move-result
            if (r4 == 0) goto L_0x0073
            r5.isFile()
            r4 = move-result
            if (r4 == 0) goto L_0x0073
            r5.delete()
        L_0x0073:
            monitor-exit(r0)
            return
            monitor-exit(r0)
            return
        L_0x0077:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.f.a.a(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
