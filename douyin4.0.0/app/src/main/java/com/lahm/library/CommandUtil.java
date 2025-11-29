package com.lahm.library;

import java.io.BufferedInputStream;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:92)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
    */
/* renamed from: com.lahm.library.c */
/* loaded from: classes2.dex */
public class CommandUtil {
    private CommandUtil() {
    }

    /* compiled from: CommandUtil.java */
    /* renamed from: com.lahm.library.c$a */
    /* loaded from: classes2.dex */
    private static class C4724a {

        /* renamed from: a */
        private static final CommandUtil f26813a = new CommandUtil();

        private C4724a() {
        }
    }

    /* renamed from: a */
    public static final CommandUtil m14562a() {
        return C4724a.f26813a;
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
    public java.lang.String m14560a(java.lang.String r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.lahm.library.CommandUtil.m14560a(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m14559b(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x005a, Exception -> 0x0077
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: all -> 0x005a, Exception -> 0x0077
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: all -> 0x0055, Exception -> 0x0058
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: all -> 0x0055, Exception -> 0x0058
            r2.<init>(r3)     // Catch: all -> 0x0055, Exception -> 0x0058
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: all -> 0x0051, Exception -> 0x0053
            java.io.InputStream r4 = r1.getInputStream()     // Catch: all -> 0x0051, Exception -> 0x0053
            r3.<init>(r4)     // Catch: all -> 0x0051, Exception -> 0x0053
            byte[] r6 = r6.getBytes()     // Catch: all -> 0x004c, Exception -> 0x004f
            r2.write(r6)     // Catch: all -> 0x004c, Exception -> 0x004f
            r6 = 10
            r2.write(r6)     // Catch: all -> 0x004c, Exception -> 0x004f
            r2.flush()     // Catch: all -> 0x004c, Exception -> 0x004f
            r2.close()     // Catch: all -> 0x004c, Exception -> 0x004f
            r1.waitFor()     // Catch: all -> 0x004c, Exception -> 0x004f
            java.lang.String r6 = m14561a(r3)     // Catch: all -> 0x004c, Exception -> 0x004f
            r2.close()     // Catch: IOException -> 0x003a
            goto L_0x003e
        L_0x003a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003e:
            r3.close()     // Catch: IOException -> 0x0042
            goto L_0x0046
        L_0x0042:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0046:
            if (r1 == 0) goto L_0x004b
            r1.destroy()
        L_0x004b:
            return r6
        L_0x004c:
            r6 = move-exception
            r0 = r3
            goto L_0x005d
        L_0x004f:
            goto L_0x007a
        L_0x0051:
            r6 = move-exception
            goto L_0x005d
        L_0x0053:
            r3 = r0
            goto L_0x007a
        L_0x0055:
            r6 = move-exception
            r2 = r0
            goto L_0x005d
        L_0x0058:
            r2 = r0
            goto L_0x0079
        L_0x005a:
            r6 = move-exception
            r1 = r0
            r2 = r1
        L_0x005d:
            if (r2 == 0) goto L_0x0067
            r2.close()     // Catch: IOException -> 0x0063
            goto L_0x0067
        L_0x0063:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0067:
            if (r0 == 0) goto L_0x0071
            r0.close()     // Catch: IOException -> 0x006d
            goto L_0x0071
        L_0x006d:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0071:
            if (r1 == 0) goto L_0x0076
            r1.destroy()
        L_0x0076:
            throw r6
        L_0x0077:
            r1 = r0
            r2 = r1
        L_0x0079:
            r3 = r2
        L_0x007a:
            if (r2 == 0) goto L_0x0084
            r2.close()     // Catch: IOException -> 0x0080
            goto L_0x0084
        L_0x0080:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0084:
            if (r3 == 0) goto L_0x008e
            r3.close()     // Catch: IOException -> 0x008a
            goto L_0x008e
        L_0x008a:
            r6 = move-exception
            r6.printStackTrace()
        L_0x008e:
            if (r1 == 0) goto L_0x0093
            r1.destroy()
        L_0x0093:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lahm.library.CommandUtil.m14559b(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static String m14561a(BufferedInputStream bufferedInputStream) {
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
            } catch (Exception e) {
                e.printStackTrace();
            }
        } while (read >= 512);
        return sb.toString();
    }
}
