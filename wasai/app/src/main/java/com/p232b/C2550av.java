package com.p232b;

import com.p232b.C2526aj;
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
/* renamed from: com.b.av */
/* loaded from: classes.dex */
public final class C2550av {
    /* renamed from: a */
    private static void m12440a(C2526aj ajVar, List<String> list) {
        if (ajVar != null) {
            try {
                for (String str : list) {
                    ajVar.m12512c(str);
                }
                ajVar.close();
            } catch (Throwable th) {
                C2664k.m11672b(th, "ofm", "dlo");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
        r8.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m12439a(com.p232b.C2549au r8) {
        /*
            r0 = 0
            com.b.bp r1 = r8.f12523f     // Catch: Throwable -> 0x009d
            boolean r1 = r1.m12401c()     // Catch: Throwable -> 0x009d
            if (r1 == 0) goto L_0x008f
            com.b.bp r1 = r8.f12523f     // Catch: Throwable -> 0x009d
            r2 = 1
            r1.mo12403a(r2)     // Catch: Throwable -> 0x009d
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x009d
            java.lang.String r3 = r8.f12518a     // Catch: Throwable -> 0x009d
            r1.<init>(r3)     // Catch: Throwable -> 0x009d
            long r3 = r8.f12519b     // Catch: Throwable -> 0x009d
            com.b.aj r1 = com.p232b.C2526aj.m12520a(r1, r3)     // Catch: Throwable -> 0x009d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: Throwable -> 0x008c
            r3.<init>()     // Catch: Throwable -> 0x008c
            byte[] r4 = m12441a(r1, r8, r3)     // Catch: Throwable -> 0x008c
            if (r4 == 0) goto L_0x007f
            int r5 = r4.length     // Catch: Throwable -> 0x008c
            if (r5 != 0) goto L_0x002b
            goto L_0x007f
        L_0x002b:
            com.b.j r5 = new com.b.j     // Catch: Throwable -> 0x008c
            java.lang.String r6 = r8.f12520c     // Catch: Throwable -> 0x008c
            r5.<init>(r4, r6)     // Catch: Throwable -> 0x008c
            com.p232b.C2539ao.m12470a()     // Catch: Throwable -> 0x008c
            byte[] r5 = com.p232b.C2539ao.m12467b(r5)     // Catch: Throwable -> 0x008c
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: Throwable -> 0x008c
            java.lang.String r7 = new java.lang.String     // Catch: Throwable -> 0x008c
            r7.<init>(r5)     // Catch: Throwable -> 0x008c
            r6.<init>(r7)     // Catch: Throwable -> 0x008c
            java.lang.String r5 = "code"
            boolean r5 = r6.has(r5)     // Catch: Throwable -> 0x008c
            if (r5 == 0) goto L_0x007d
            java.lang.String r5 = "code"
            int r5 = r6.getInt(r5)     // Catch: Throwable -> 0x008c
            if (r5 != r2) goto L_0x007d
            com.b.bp r2 = r8.f12523f     // Catch: Throwable -> 0x008c
            if (r2 == 0) goto L_0x005f
            if (r4 == 0) goto L_0x005f
            com.b.bp r2 = r8.f12523f     // Catch: Throwable -> 0x008c
            int r4 = r4.length     // Catch: Throwable -> 0x008c
            r2.mo12404a(r4)     // Catch: Throwable -> 0x008c
        L_0x005f:
            com.b.bp r8 = r8.f12523f     // Catch: Throwable -> 0x008c
            int r8 = r8.mo12402b()     // Catch: Throwable -> 0x008c
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r8 >= r2) goto L_0x006e
            m12440a(r1, r3)     // Catch: Throwable -> 0x008c
            goto L_0x008f
        L_0x006e:
            if (r1 == 0) goto L_0x008f
            r1.m12511d()     // Catch: Throwable -> 0x0074
            goto L_0x008f
        L_0x0074:
            r8 = move-exception
            java.lang.String r2 = "ofm"
            java.lang.String r3 = "dlo"
            com.p232b.C2664k.m11672b(r8, r2, r3)     // Catch: Throwable -> 0x008c
            goto L_0x008f
        L_0x007d:
            r0 = r1
            goto L_0x008f
        L_0x007f:
            if (r1 == 0) goto L_0x0089
            r1.close()     // Catch: Throwable -> 0x0085
            goto L_0x0089
        L_0x0085:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0089:
            return
        L_0x008a:
            r8 = move-exception
            goto L_0x00b0
        L_0x008c:
            r8 = move-exception
            r0 = r1
            goto L_0x009e
        L_0x008f:
            if (r0 == 0) goto L_0x0099
            r0.close()     // Catch: Throwable -> 0x0095
            goto L_0x0099
        L_0x0095:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0099:
            return
        L_0x009a:
            r8 = move-exception
            r1 = r0
            goto L_0x00b0
        L_0x009d:
            r8 = move-exception
        L_0x009e:
            java.lang.String r1 = "leg"
            java.lang.String r2 = "uts"
            com.p232b.C2664k.m11672b(r8, r1, r2)     // Catch: all -> 0x009a
            if (r0 == 0) goto L_0x00af
            r0.close()     // Catch: Throwable -> 0x00ab
            goto L_0x00af
        L_0x00ab:
            r8 = move-exception
            r8.printStackTrace()
        L_0x00af:
            return
        L_0x00b0:
            if (r1 == 0) goto L_0x00ba
            r1.close()     // Catch: Throwable -> 0x00b6
            goto L_0x00ba
        L_0x00b6:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00ba:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2550av.m12439a(com.b.au):void");
    }

    /* renamed from: a */
    public static void m12437a(String str, byte[] bArr, C2549au auVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        Throwable th;
        C2526aj ajVar;
        OutputStream outputStream = null;
        try {
            if (!m12438a(auVar.f12518a, str)) {
                File file = new File(auVar.f12518a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                ajVar = C2526aj.m12520a(file, auVar.f12519b);
                try {
                    ajVar.m12525a(auVar.f12521d);
                    byte[] a = auVar.f12522e.m12425a(bArr);
                    C2526aj.C2530a b = ajVar.m12515b(str);
                    outputStream = b.m12495a();
                    outputStream.write(a);
                    b.m12493b();
                    ajVar.m12514c();
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    if (ajVar != null) {
                        try {
                            ajVar.close();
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
                    if (ajVar != null) {
                        try {
                            ajVar.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            ajVar = null;
        }
    }

    /* renamed from: a */
    private static boolean m12438a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            C2664k.m11672b(th, "leg", "fet");
            return false;
        }
    }

    /* renamed from: a */
    private static byte[] m12441a(C2526aj ajVar, C2549au auVar, List<String> list) {
        String[] list2;
        try {
            File b = ajVar.m12517b();
            if (b != null && b.exists()) {
                int i = 0;
                for (String str : b.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a = C2563bb.m12417a(ajVar, str2);
                        i += a.length;
                        list.add(str2);
                        if (i > auVar.f12523f.mo12402b()) {
                            break;
                        }
                        auVar.f12524g.mo12407b(a);
                    }
                }
                return auVar.f12524g.m12408a();
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "leg", "gCo");
        }
        return new byte[0];
    }
}
