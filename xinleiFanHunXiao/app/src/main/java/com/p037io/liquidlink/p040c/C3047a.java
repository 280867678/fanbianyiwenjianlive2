package com.p037io.liquidlink.p040c;

import java.io.BufferedInputStream;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:92)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
    */
/* renamed from: com.io.liquidlink.c.a */
/* loaded from: classes6.dex */
public class C3047a {
    private C3047a() {
    }

    /* renamed from: a */
    public static final C3047a m1585a() {
        C3047a aVar;
        aVar = C3049c.f1264a;
        return aVar;
    }

    /* renamed from: a */
    private static String m1584a(BufferedInputStream bufferedInputStream) {
        int read;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                    continue;
                }
            } catch (Exception unused) {
            }
        } while (read >= 512);
        return sb.toString();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x0024
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    /* renamed from: a */
    public java.lang.String m1583a(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = "android.os.SystemProperties"
            java.lang.Class.forName(r1)
            r1 = move-result
            java.lang.String r2 = "get"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r6 = 0
            r4[r6] = r5
            r1.getMethod(r2, r4)
            r1 = move-result
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r6] = r8
            r1.invoke(r0, r2)
            r8 = move-result
            if (r8 == 0) goto L22
            java.lang.String r8 = (java.lang.String) r8
            goto L23
            r8 = r0
            return r8
        L24:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.p040c.C3047a.m1583a(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m1582b(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L69
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L69
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L50
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r2.write(r6)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r6 = 10
            r2.write(r6)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r2.flush()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r2.close()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r1.waitFor()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            java.lang.String r6 = m1584a(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r2.close()     // Catch: java.io.IOException -> L39
        L39:
            r3.close()     // Catch: java.io.IOException -> L3d
            goto L3e
        L3d:
        L3e:
            if (r1 == 0) goto L43
            r1.destroy()
        L43:
            return r6
        L44:
            r6 = move-exception
            r0 = r3
            goto L55
        L47:
            goto L6c
        L49:
            r6 = move-exception
            goto L55
        L4b:
            r3 = r0
            goto L6c
        L4d:
            r6 = move-exception
            r2 = r0
            goto L55
        L50:
            r2 = r0
            goto L6b
        L52:
            r6 = move-exception
            r1 = r0
            r2 = r1
        L55:
            if (r2 == 0) goto L5c
            r2.close()     // Catch: java.io.IOException -> L5b
            goto L5c
        L5b:
        L5c:
            if (r0 == 0) goto L63
            r0.close()     // Catch: java.io.IOException -> L62
            goto L63
        L62:
        L63:
            if (r1 == 0) goto L68
            r1.destroy()
        L68:
            throw r6
        L69:
            r1 = r0
            r2 = r1
        L6b:
            r3 = r2
        L6c:
            if (r2 == 0) goto L73
            r2.close()     // Catch: java.io.IOException -> L72
            goto L73
        L72:
        L73:
            if (r3 == 0) goto L7a
            r3.close()     // Catch: java.io.IOException -> L79
            goto L7a
        L79:
        L7a:
            if (r1 == 0) goto L7f
            r1.destroy()
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.p040c.C3047a.m1582b(java.lang.String):java.lang.String");
    }
}
