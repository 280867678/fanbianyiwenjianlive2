package com.wasai.apk.p429d;

import android.util.Base64;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.wasai.apk.d.e */
/* loaded from: classes2.dex */
public class GenerateTestUserSig {
    /* renamed from: a */
    public static String m4434a(String str) {
        return m4435a(1400618732L, str, 604800L, null, "d20247b7c518e7b8969ce152f02b42902553d553b46b4989a5b4797c3564d844");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m4435a(long r15, java.lang.String r17, long r18, byte[] r20, java.lang.String r21) {
        /*
            r1 = r20
            boolean r0 = android.text.TextUtils.isEmpty(r21)
            if (r0 == 0) goto L_0x000b
            java.lang.String r0 = ""
            return r0
        L_0x000b:
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r9 = r2 / r4
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "TLS.ver"
            java.lang.String r3 = "2.0"
            r2.put(r0, r3)     // Catch: JSONException -> 0x0040
            java.lang.String r0 = "TLS.identifier"
            r3 = r17
            r2.put(r0, r3)     // Catch: JSONException -> 0x003d
            java.lang.String r0 = "TLS.sdkappid"
            r4 = r15
            r2.put(r0, r4)     // Catch: JSONException -> 0x003b
            java.lang.String r0 = "TLS.expire"
            r11 = r18
            r2.put(r0, r11)     // Catch: JSONException -> 0x0039
            java.lang.String r0 = "TLS.time"
            r2.put(r0, r9)     // Catch: JSONException -> 0x0039
            goto L_0x0049
        L_0x0039:
            r0 = move-exception
            goto L_0x0046
        L_0x003b:
            r0 = move-exception
            goto L_0x0044
        L_0x003d:
            r0 = move-exception
            r4 = r15
            goto L_0x0044
        L_0x0040:
            r0 = move-exception
            r4 = r15
            r3 = r17
        L_0x0044:
            r11 = r18
        L_0x0046:
            r0.printStackTrace()
        L_0x0049:
            r0 = 0
            if (r1 == 0) goto L_0x005d
            r0 = 2
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)
            java.lang.String r0 = "TLS.userbuf"
            r2.put(r0, r1)     // Catch: JSONException -> 0x0057
            goto L_0x005b
        L_0x0057:
            r0 = move-exception
            r0.printStackTrace()
        L_0x005b:
            r14 = r1
            goto L_0x005e
        L_0x005d:
            r14 = r0
        L_0x005e:
            r6 = r15
            r8 = r17
            r11 = r18
            r13 = r21
            java.lang.String r0 = m4436a(r6, r8, r9, r11, r13, r14)
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0072
            java.lang.String r0 = ""
            return r0
        L_0x0072:
            java.lang.String r1 = "TLS.sig"
            r2.put(r1, r0)     // Catch: JSONException -> 0x0078
            goto L_0x007c
        L_0x0078:
            r0 = move-exception
            r0.printStackTrace()
        L_0x007c:
            java.util.zip.Deflater r0 = new java.util.zip.Deflater
            r0.<init>()
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "UTF-8"
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            byte[] r1 = r1.getBytes(r2)
            r0.setInput(r1)
            r0.finish()
            r1 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r1]
            int r2 = r0.deflate(r1)
            r0.end()
            java.lang.String r0 = new java.lang.String
            r3 = 0
            byte[] r1 = java.util.Arrays.copyOfRange(r1, r3, r2)
            byte[] r1 = m4433a(r1)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.p429d.GenerateTestUserSig.m4435a(long, java.lang.String, long, byte[], java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static String m4436a(long j, String str, long j2, long j3, String str2, String str3) {
        String str4 = "TLS.identifier:" + str + "\nTLS.sdkappid:" + j + "\nTLS.time:" + j2 + "\nTLS.expire:" + j3 + IOUtils.LINE_SEPARATOR_UNIX;
        if (str3 != null) {
            str4 = str4 + "TLS.userbuf:" + str3 + IOUtils.LINE_SEPARATOR_UNIX;
        }
        try {
            byte[] bytes = str2.getBytes("UTF-8");
            Mac instance = Mac.getInstance("HmacSHA256");
            instance.init(new SecretKeySpec(bytes, "HmacSHA256"));
            return new String(Base64.encode(instance.doFinal(str4.getBytes("UTF-8")), 2));
        } catch (UnsupportedEncodingException unused) {
            return "";
        } catch (InvalidKeyException unused2) {
            return "";
        } catch (NoSuchAlgorithmException unused3) {
            return "";
        }
    }

    /* renamed from: a */
    private static byte[] m4433a(byte[] bArr) {
        byte[] bytes = new String(Base64.encode(bArr, 2)).getBytes();
        for (int i = 0; i < bytes.length; i++) {
            byte b = bytes[i];
            if (b == 43) {
                bytes[i] = 42;
            } else if (b == 47) {
                bytes[i] = 45;
            } else if (b == 61) {
                bytes[i] = 95;
            }
        }
        return bytes;
    }
}
