package com.amap.api.p213a.p214a;

import com.amap.api.p213a.p214a.C2141iq;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.jg */
/* loaded from: classes.dex */
public class LogEngine {
    /* renamed from: a */
    public static void m14374a(String str, byte[] bArr, LogConfig jfVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        Throwable th;
        C2141iq iqVar;
        OutputStream outputStream = null;
        try {
            if (!m14375a(jfVar.f10320a, str)) {
                File file = new File(jfVar.f10320a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                iqVar = C2141iq.m14481a(file, 1, 1, jfVar.f10321b);
                try {
                    iqVar.m14487a(jfVar.f10323d);
                    byte[] b = jfVar.f10324e.m14855b(bArr);
                    C2141iq.C2145a b2 = iqVar.m14475b(str);
                    outputStream = b2.m14454a(0);
                    outputStream.write(b);
                    b2.m14455a();
                    iqVar.m14468e();
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    if (iqVar != null) {
                        try {
                            iqVar.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                    if (iqVar != null) {
                        try {
                            iqVar.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            iqVar = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
        r8.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m14376a(com.amap.api.p213a.p214a.LogConfig r8) {
        /*
            r0 = 0
            com.amap.api.a.a.ka r1 = r8.f10325f     // Catch: Throwable -> 0x0093
            boolean r1 = r1.m14322c()     // Catch: Throwable -> 0x0093
            if (r1 == 0) goto L_0x0085
            com.amap.api.a.a.ka r1 = r8.f10325f     // Catch: Throwable -> 0x0093
            r2 = 1
            r1.mo14324a(r2)     // Catch: Throwable -> 0x0093
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x0093
            java.lang.String r3 = r8.f10320a     // Catch: Throwable -> 0x0093
            r1.<init>(r3)     // Catch: Throwable -> 0x0093
            long r3 = r8.f10321b     // Catch: Throwable -> 0x0093
            com.amap.api.a.a.iq r1 = com.amap.api.p213a.p214a.C2141iq.m14481a(r1, r2, r2, r3)     // Catch: Throwable -> 0x0093
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: Throwable -> 0x0082
            r3.<init>()     // Catch: Throwable -> 0x0082
            byte[] r4 = m14378a(r1, r8, r3)     // Catch: Throwable -> 0x0082
            if (r4 == 0) goto L_0x0075
            int r5 = r4.length     // Catch: Throwable -> 0x0082
            if (r5 != 0) goto L_0x002b
            goto L_0x0075
        L_0x002b:
            com.amap.api.a.a.gy r5 = new com.amap.api.a.a.gy     // Catch: Throwable -> 0x0082
            java.lang.String r6 = r8.f10322c     // Catch: Throwable -> 0x0082
            r5.<init>(r4, r6)     // Catch: Throwable -> 0x0082
            com.amap.api.a.a.iv r6 = com.amap.api.p213a.p214a.BaseNetManager.m14428a()     // Catch: Throwable -> 0x0082
            byte[] r5 = r6.mo14389b(r5)     // Catch: Throwable -> 0x0082
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: Throwable -> 0x0082
            java.lang.String r7 = new java.lang.String     // Catch: Throwable -> 0x0082
            r7.<init>(r5)     // Catch: Throwable -> 0x0082
            r6.<init>(r7)     // Catch: Throwable -> 0x0082
            java.lang.String r5 = "code"
            boolean r5 = r6.has(r5)     // Catch: Throwable -> 0x0082
            if (r5 == 0) goto L_0x0073
            java.lang.String r5 = "code"
            int r5 = r6.getInt(r5)     // Catch: Throwable -> 0x0082
            if (r5 != r2) goto L_0x0073
            com.amap.api.a.a.ka r2 = r8.f10325f     // Catch: Throwable -> 0x0082
            if (r2 == 0) goto L_0x0060
            if (r4 == 0) goto L_0x0060
            com.amap.api.a.a.ka r2 = r8.f10325f     // Catch: Throwable -> 0x0082
            int r4 = r4.length     // Catch: Throwable -> 0x0082
            r2.mo14325a(r4)     // Catch: Throwable -> 0x0082
        L_0x0060:
            com.amap.api.a.a.ka r8 = r8.f10325f     // Catch: Throwable -> 0x0082
            int r8 = r8.mo14323b()     // Catch: Throwable -> 0x0082
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r8 >= r2) goto L_0x006f
            m14377a(r1, r3)     // Catch: Throwable -> 0x0082
            goto L_0x0085
        L_0x006f:
            m14379a(r1)     // Catch: Throwable -> 0x0082
            goto L_0x0085
        L_0x0073:
            r0 = r1
            goto L_0x0085
        L_0x0075:
            if (r1 == 0) goto L_0x007f
            r1.close()     // Catch: Throwable -> 0x007b
            goto L_0x007f
        L_0x007b:
            r8 = move-exception
            r8.printStackTrace()
        L_0x007f:
            return
        L_0x0080:
            r8 = move-exception
            goto L_0x00a1
        L_0x0082:
            r8 = move-exception
            r0 = r1
            goto L_0x0094
        L_0x0085:
            if (r0 == 0) goto L_0x00a0
            r0.close()     // Catch: Throwable -> 0x008b
            goto L_0x00a0
        L_0x008b:
            r8 = move-exception
            r8.printStackTrace()
            goto L_0x00a0
        L_0x0090:
            r8 = move-exception
            r1 = r0
            goto L_0x00a1
        L_0x0093:
            r8 = move-exception
        L_0x0094:
            java.lang.String r1 = "leg"
            java.lang.String r2 = "uts"
            com.amap.api.p213a.p214a.SDKLogHandler.m14807c(r8, r1, r2)     // Catch: all -> 0x0090
            if (r0 == 0) goto L_0x00a0
            r0.close()     // Catch: Throwable -> 0x008b
        L_0x00a0:
            return
        L_0x00a1:
            if (r1 == 0) goto L_0x00ab
            r1.close()     // Catch: Throwable -> 0x00a7
            goto L_0x00ab
        L_0x00a7:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00ab:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.LogEngine.m14376a(com.amap.api.a.a.jf):void");
    }

    /* renamed from: a */
    private static byte[] m14378a(C2141iq iqVar, LogConfig jfVar, List<String> list) {
        String[] list2;
        try {
            File c = iqVar.m14474c();
            if (c != null && c.exists()) {
                int i = 0;
                for (String str : c.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a = C2170jn.m14338a(iqVar, str2, false);
                        i += a.length;
                        list.add(str2);
                        if (i > jfVar.f10325f.mo14323b()) {
                            break;
                        }
                        jfVar.f10326g.mo14331b(a);
                    }
                }
                return jfVar.f10326g.m14332a();
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    /* renamed from: a */
    private static void m14379a(C2141iq iqVar) {
        if (iqVar != null) {
            try {
                iqVar.m14465f();
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "ofm", "dlo");
            }
        }
    }

    /* renamed from: a */
    private static void m14377a(C2141iq iqVar, List<String> list) {
        if (iqVar != null) {
            try {
                for (String str : list) {
                    iqVar.m14472c(str);
                }
                iqVar.close();
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "ofm", "dlo");
            }
        }
    }

    /* renamed from: a */
    private static boolean m14375a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "leg", "fet");
            return false;
        }
    }
}
