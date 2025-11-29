package com.p037io.liquidlink.p040c;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* renamed from: com.io.liquidlink.c.a */
/* loaded from: classes7.dex */
public class C3045a {
    private C3045a() {
    }

    /* renamed from: a */
    public static final C3045a m1458a() {
        C3045a aVar;
        aVar = C3047c.f1264a;
        return aVar;
    }

    /* renamed from: a */
    private static String m1457a(BufferedInputStream bufferedInputStream) {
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
    public java.lang.String m1456a(java.lang.String r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.p040c.C3045a.m1456a(java.lang.String):java.lang.String");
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
    */
    public String m1455b(String str) {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        Process process;
        BufferedInputStream bufferedInputStream2;
        Throwable th;
        BufferedOutputStream bufferedOutputStream2;
        BufferedInputStream bufferedInputStream3 = null;
        try {
            process = Runtime.getRuntime().exec("sh");
            try {
                bufferedOutputStream2 = new BufferedOutputStream(process.getOutputStream());
                try {
                    bufferedInputStream = new BufferedInputStream(process.getInputStream());
                    try {
                        bufferedOutputStream2.write(str.getBytes());
                        bufferedOutputStream2.write(10);
                        bufferedOutputStream2.flush();
                        bufferedOutputStream2.close();
                        process.waitFor();
                        String a = m1457a(bufferedInputStream);
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException unused) {
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                        if (process != null) {
                            process.destroy();
                        }
                        return a;
                    } catch (Exception unused3) {
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != 0) {
                        }
                        if (bufferedInputStream != null) {
                        }
                        if (process != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream3 = bufferedInputStream;
                        if (bufferedOutputStream2 != null) {
                            try {
                                bufferedOutputStream2.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (bufferedInputStream3 != null) {
                            try {
                                bufferedInputStream3.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (process != null) {
                            process.destroy();
                        }
                        throw th;
                    }
                } catch (Exception unused6) {
                    bufferedInputStream = null;
                    bufferedOutputStream = bufferedOutputStream2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception unused7) {
                bufferedInputStream2 = null;
                bufferedInputStream = bufferedInputStream2;
                bufferedOutputStream = bufferedInputStream2;
                if (bufferedOutputStream != 0) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused8) {
                    }
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused9) {
                    }
                }
                if (process != null) {
                    process.destroy();
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream2 = null;
            }
        } catch (Exception unused10) {
            process = null;
            bufferedInputStream2 = null;
        } catch (Throwable th5) {
            th = th5;
            process = null;
            bufferedOutputStream2 = null;
        }
    }
}
