package com.ta.utdid2.a.a;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.facebook.stetho.dumpapp.Framer;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;

public class a {
    public static java.lang.String a(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = a();	 Catch:{ Exception -> 0x000e }
        r2 = r2.getBytes();	 Catch:{ Exception -> 0x000e }
        r2 = a(r1, r2);	 Catch:{ Exception -> 0x000e }
        goto L_0x000f;
    L_0x000e:
        r2 = r0;
    L_0x000f:
        if (r2 == 0) goto L_0x0016;
    L_0x0011:
        r2 = a(r2);
        return r2;
    L_0x0016:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.a.a(java.lang.String):java.lang.String");
    }

    public static java.lang.String b(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = a();	 Catch:{ Exception -> 0x0012 }
        r1 = a(r1);	 Catch:{ Exception -> 0x0012 }
        r1 = b(r0, r1);	 Catch:{ Exception -> 0x0012 }
        r0 = new java.lang.String;	 Catch:{ Exception -> 0x0012 }
        r0.<init>(r1);	 Catch:{ Exception -> 0x0012 }
        return r0;
    L_0x0012:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.a.b(java.lang.String):java.lang.String");
    }

    private static byte[] a() throws Exception {
        return f.a(new byte[]{Framer.ENTER_FRAME_PREFIX, TarConstants.LF_GNUTYPE_SPARSE, (byte) -50, (byte) -89, (byte) -84, (byte) -114, (byte) 80, (byte) 99, (byte) 10, Utf8.REPLACEMENT_BYTE, (byte) 22, (byte) -65, (byte) -11, (byte) 30, (byte) 101, (byte) -118});
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) throws Exception {
        Key secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        bArr = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
        bArr.init(1, secretKeySpec, new IvParameterSpec(b()));
        return bArr.doFinal(bArr2);
    }

    private static byte[] b(byte[] bArr, byte[] bArr2) throws Exception {
        Key secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        bArr = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
        bArr.init(2, secretKeySpec, new IvParameterSpec(b()));
        return bArr.doFinal(bArr2);
    }

    private static byte[] a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte a : bArr) {
            a(stringBuffer, a);
        }
        return stringBuffer.toString();
    }

    private static void a(StringBuffer stringBuffer, byte b) {
        String str = "0123456789ABCDEF";
        stringBuffer.append(str.charAt((b >> 4) & 15));
        stringBuffer.append(str.charAt(b & 15));
    }

    private static byte[] b() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "IUQSvE6r1TfFPdPEjfklLw==";	 Catch:{ Exception -> 0x0014 }
        r1 = "UTF-8";	 Catch:{ Exception -> 0x0014 }
        r0 = r0.getBytes(r1);	 Catch:{ Exception -> 0x0014 }
        r1 = 2;	 Catch:{ Exception -> 0x0014 }
        r0 = com.ta.utdid2.a.a.b.decode(r0, r1);	 Catch:{ Exception -> 0x0014 }
        if (r0 == 0) goto L_0x0014;	 Catch:{ Exception -> 0x0014 }
    L_0x000f:
        r0 = com.ta.utdid2.a.a.f.a(r0);	 Catch:{ Exception -> 0x0014 }
        return r0;
    L_0x0014:
        r0 = 16;
        r0 = new byte[r0];
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.a.b():byte[]");
    }
}
