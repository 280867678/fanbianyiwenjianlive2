package com.io.liquidlink.c;

import java.io.BufferedInputStream;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes6.dex */
public class a {
    private a() {
    }

    public static final a a() {
        a aVar;
        aVar = c.a;
        return aVar;
    }

    private static String a(BufferedInputStream bufferedInputStream) {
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
    public java.lang.String a(java.lang.String r8) {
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
            if (r8 == 0) goto L_0x0022
            java.lang.String r8 = (java.lang.String) r8
            goto L_0x0023
            r8 = r0
            return r8
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.c.a.a(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x0052, Exception -> 0x0069
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: all -> 0x0052, Exception -> 0x0069
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: all -> 0x004d, Exception -> 0x0050
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: all -> 0x004d, Exception -> 0x0050
            r2.<init>(r3)     // Catch: all -> 0x004d, Exception -> 0x0050
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: all -> 0x0049, Exception -> 0x004b
            java.io.InputStream r4 = r1.getInputStream()     // Catch: all -> 0x0049, Exception -> 0x004b
            r3.<init>(r4)     // Catch: all -> 0x0049, Exception -> 0x004b
            byte[] r6 = r6.getBytes()     // Catch: all -> 0x0044, Exception -> 0x0047
            r2.write(r6)     // Catch: all -> 0x0044, Exception -> 0x0047
            r6 = 10
            r2.write(r6)     // Catch: all -> 0x0044, Exception -> 0x0047
            r2.flush()     // Catch: all -> 0x0044, Exception -> 0x0047
            r2.close()     // Catch: all -> 0x0044, Exception -> 0x0047
            r1.waitFor()     // Catch: all -> 0x0044, Exception -> 0x0047
            java.lang.String r6 = a(r3)     // Catch: all -> 0x0044, Exception -> 0x0047
            r2.close()     // Catch: IOException -> 0x0039
        L_0x0039:
            r3.close()     // Catch: IOException -> 0x003d
            goto L_0x003e
        L_0x003d:
        L_0x003e:
            if (r1 == 0) goto L_0x0043
            r1.destroy()
        L_0x0043:
            return r6
        L_0x0044:
            r6 = move-exception
            r0 = r3
            goto L_0x0055
        L_0x0047:
            goto L_0x006c
        L_0x0049:
            r6 = move-exception
            goto L_0x0055
        L_0x004b:
            r3 = r0
            goto L_0x006c
        L_0x004d:
            r6 = move-exception
            r2 = r0
            goto L_0x0055
        L_0x0050:
            r2 = r0
            goto L_0x006b
        L_0x0052:
            r6 = move-exception
            r1 = r0
            r2 = r1
        L_0x0055:
            if (r2 == 0) goto L_0x005c
            r2.close()     // Catch: IOException -> 0x005b
            goto L_0x005c
        L_0x005b:
        L_0x005c:
            if (r0 == 0) goto L_0x0063
            r0.close()     // Catch: IOException -> 0x0062
            goto L_0x0063
        L_0x0062:
        L_0x0063:
            if (r1 == 0) goto L_0x0068
            r1.destroy()
        L_0x0068:
            throw r6
        L_0x0069:
            r1 = r0
            r2 = r1
        L_0x006b:
            r3 = r2
        L_0x006c:
            if (r2 == 0) goto L_0x0073
            r2.close()     // Catch: IOException -> 0x0072
            goto L_0x0073
        L_0x0072:
        L_0x0073:
            if (r3 == 0) goto L_0x007a
            r3.close()     // Catch: IOException -> 0x0079
            goto L_0x007a
        L_0x0079:
        L_0x007a:
            if (r1 == 0) goto L_0x007f
            r1.destroy()
        L_0x007f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.c.a.b(java.lang.String):java.lang.String");
    }
}
