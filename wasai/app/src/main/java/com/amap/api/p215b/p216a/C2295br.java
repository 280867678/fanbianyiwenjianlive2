package com.amap.api.p215b.p216a;

import com.amap.api.p215b.p216a.C2265bc;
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

/* compiled from: LogEngine.java */
/* renamed from: com.amap.api.b.a.br */
/* loaded from: classes.dex */
public class C2295br {
    /* renamed from: a */
    public static void m13371a(String str, byte[] bArr, C2294bq bqVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        Throwable th;
        C2265bc bcVar;
        OutputStream outputStream = null;
        try {
            if (!m13372a(bqVar.f11175a, str)) {
                File file = new File(bqVar.f11175a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                bcVar = C2265bc.m13481a(file, 1, 1, bqVar.f11176b);
                try {
                    bcVar.m13487a(bqVar.f11178d);
                    byte[] b = bqVar.f11179e.m13064b(bArr);
                    C2265bc.C2269a b2 = bcVar.m13475b(str);
                    outputStream = b2.m13456a(0);
                    outputStream.write(b);
                    b2.m13457a();
                    bcVar.m13474c();
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    if (bcVar != null) {
                        try {
                            bcVar.close();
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
                    if (bcVar != null) {
                        try {
                            bcVar.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            bcVar = null;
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
    public static void m13373a(com.amap.api.p215b.p216a.C2294bq r8) {
        /*
            r0 = 0
            com.amap.api.b.a.cj r1 = r8.f11180f     // Catch: Throwable -> 0x0093
            boolean r1 = r1.m13332c()     // Catch: Throwable -> 0x0093
            if (r1 == 0) goto L_0x0085
            com.amap.api.b.a.cj r1 = r8.f11180f     // Catch: Throwable -> 0x0093
            r2 = 1
            r1.mo13334a(r2)     // Catch: Throwable -> 0x0093
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x0093
            java.lang.String r3 = r8.f11175a     // Catch: Throwable -> 0x0093
            r1.<init>(r3)     // Catch: Throwable -> 0x0093
            long r3 = r8.f11176b     // Catch: Throwable -> 0x0093
            com.amap.api.b.a.bc r1 = com.amap.api.p215b.p216a.C2265bc.m13481a(r1, r2, r2, r3)     // Catch: Throwable -> 0x0093
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: Throwable -> 0x0082
            r3.<init>()     // Catch: Throwable -> 0x0082
            byte[] r4 = m13375a(r1, r8, r3)     // Catch: Throwable -> 0x0082
            if (r4 == 0) goto L_0x0075
            int r5 = r4.length     // Catch: Throwable -> 0x0082
            if (r5 != 0) goto L_0x002b
            goto L_0x0075
        L_0x002b:
            com.amap.api.b.a.ad r5 = new com.amap.api.b.a.ad     // Catch: Throwable -> 0x0082
            java.lang.String r6 = r8.f11177c     // Catch: Throwable -> 0x0082
            r5.<init>(r4, r6)     // Catch: Throwable -> 0x0082
            com.amap.api.b.a.bh r6 = com.amap.api.p215b.p216a.C2278bh.m13430a()     // Catch: Throwable -> 0x0082
            byte[] r5 = r6.mo13389b(r5)     // Catch: Throwable -> 0x0082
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
            com.amap.api.b.a.cj r2 = r8.f11180f     // Catch: Throwable -> 0x0082
            if (r2 == 0) goto L_0x0060
            if (r4 == 0) goto L_0x0060
            com.amap.api.b.a.cj r2 = r8.f11180f     // Catch: Throwable -> 0x0082
            int r4 = r4.length     // Catch: Throwable -> 0x0082
            r2.mo13335a(r4)     // Catch: Throwable -> 0x0082
        L_0x0060:
            com.amap.api.b.a.cj r8 = r8.f11180f     // Catch: Throwable -> 0x0082
            int r8 = r8.mo13333b()     // Catch: Throwable -> 0x0082
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r8 >= r2) goto L_0x006f
            m13374a(r1, r3)     // Catch: Throwable -> 0x0082
            goto L_0x0085
        L_0x006f:
            m13376a(r1)     // Catch: Throwable -> 0x0082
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
            com.amap.api.p215b.p216a.C2226ae.m13664c(r8, r1, r2)     // Catch: all -> 0x0090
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
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2295br.m13373a(com.amap.api.b.a.bq):void");
    }

    /* renamed from: a */
    private static byte[] m13375a(C2265bc bcVar, C2294bq bqVar, List<String> list) {
        String[] list2;
        try {
            File b = bcVar.m13477b();
            if (b != null && b.exists()) {
                int i = 0;
                for (String str : b.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a = C2304bw.m13352a(bcVar, str2, false);
                        i += a.length;
                        list.add(str2);
                        if (i > bqVar.f11180f.mo13333b()) {
                            break;
                        }
                        bqVar.f11181g.mo13341b(a);
                    }
                }
                return bqVar.f11181g.m13342a();
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    /* renamed from: a */
    private static void m13376a(C2265bc bcVar) {
        if (bcVar != null) {
            try {
                bcVar.m13471d();
            } catch (Throwable th) {
                C2226ae.m13664c(th, "ofm", "dlo");
            }
        }
    }

    /* renamed from: a */
    private static void m13374a(C2265bc bcVar, List<String> list) {
        if (bcVar != null) {
            try {
                for (String str : list) {
                    bcVar.m13472c(str);
                }
                bcVar.close();
            } catch (Throwable th) {
                C2226ae.m13664c(th, "ofm", "dlo");
            }
        }
    }

    /* renamed from: a */
    private static boolean m13372a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            C2226ae.m13664c(th, "leg", "fet");
            return false;
        }
    }
}
