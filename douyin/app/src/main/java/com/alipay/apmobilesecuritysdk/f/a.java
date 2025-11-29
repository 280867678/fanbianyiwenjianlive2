package com.alipay.apmobilesecuritysdk.f;

import android.content.Context;
import c.a.c.a.a.a.a.c;
import c.a.c.a.a.a.b;
import c.a.c.a.a.c.e;
import java.util.HashMap;
import org.json.JSONObject;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:92)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
    */
/* loaded from: classes.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String a2;
        if (context == null || b.a(str)) {
            return null;
        }
        if (!b.a(str2)) {
            try {
                a2 = e.a(context, str, str2, "");
                if (b.a(a2)) {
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
            if (b.a(str) || b.a(str2)) {
                return null;
            }
            String a2 = c.a.c.a.a.c.b.a(str);
            if (b.a(a2)) {
                return null;
            }
            String string = new JSONObject(a2).getString(str2);
            if (b.a(string)) {
                return null;
            }
            return c.b(c.a(), string);
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (!b.a(str) && !b.a(str2) && context != null) {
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
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x0072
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
            c.a.c.a.a.a.b.a(r4)     // Catch: all -> 0x0076
            r1 = move-result     // Catch: all -> 0x0076
            if (r1 != 0) goto L_0x0074     // Catch: all -> 0x0076
            c.a.c.a.a.a.b.a(r5)     // Catch: all -> 0x0076
            r1 = move-result     // Catch: all -> 0x0076
            if (r1 == 0) goto L_0x0010
            goto L_0x0074
            c.a.c.a.a.c.b.a(r4)     // Catch: Exception -> 0x0072
            r1 = move-result     // Catch: Exception -> 0x0072
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Exception -> 0x0072
            r2.<init>()     // Catch: Exception -> 0x0072
            c.a.c.a.a.a.b.b(r1)     // Catch: Exception -> 0x0072
            r3 = move-result     // Catch: Exception -> 0x0072
            if (r3 == 0) goto L_0x002a
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Exception -> 0x0025, Exception -> 0x0072
            r2.<init>(r1)     // Catch: Exception -> 0x0025, Exception -> 0x0072
            goto L_0x002a
        L_0x0025:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: Exception -> 0x0072
            r2.<init>()     // Catch: Exception -> 0x0072
            c.a.c.a.a.a.a.c.a()     // Catch: Exception -> 0x0072
            r1 = move-result     // Catch: Exception -> 0x0072
            c.a.c.a.a.a.a.c.a(r1, r6)     // Catch: Exception -> 0x0072
            r6 = move-result     // Catch: Exception -> 0x0072
            r2.put(r5, r6)     // Catch: Exception -> 0x0072
            r2.toString()     // Catch: Exception -> 0x0072
            java.lang.System.clearProperty(r4)     // Catch: all -> 0x003b
        L_0x003b:
            c.a.c.a.a.c.c.a()     // Catch: Exception -> 0x0072
            r5 = move-result     // Catch: Exception -> 0x0072
            if (r5 == 0) goto L_0x0072     // Catch: Exception -> 0x0072
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x0072
            java.lang.String r6 = ".SystemConfig"     // Catch: Exception -> 0x0072
            r5.<init>(r6)     // Catch: Exception -> 0x0072
            java.lang.String r6 = java.io.File.separator     // Catch: Exception -> 0x0072
            r5.append(r6)     // Catch: Exception -> 0x0072
            r5.append(r4)     // Catch: Exception -> 0x0072
            r5.toString()     // Catch: Exception -> 0x0072
            r4 = move-result     // Catch: Exception -> 0x0072
            c.a.c.a.a.c.c.a()
            r5 = move-result
            if (r5 == 0) goto L_0x0072
            java.io.File r5 = new java.io.File
            android.os.Environment.getExternalStorageDirectory()
            r6 = move-result
            r5.<init>(r6, r4)
            r5.exists()
            r4 = move-result
            if (r4 == 0) goto L_0x0072
            r5.isFile()
            r4 = move-result
            if (r4 == 0) goto L_0x0072
            r5.delete()
        L_0x0072:
            monitor-exit(r0)
            return
            monitor-exit(r0)
            return
        L_0x0076:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.f.a.a(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
