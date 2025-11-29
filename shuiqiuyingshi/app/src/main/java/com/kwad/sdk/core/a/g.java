package com.kwad.sdk.core.a;

import com.lingrui.app.utils.RSAEncrypt;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: classes6.dex */
public final class g {
    private static int a(KeyFactory keyFactory, Key key) {
        try {
            return (((RSAPublicKeySpec) keyFactory.getKeySpec(key, RSAPublicKeySpec.class)).getModulus().bitLength() / 8) - 11;
        } catch (Exception unused) {
            return 117;
        }
    }

    public static byte[] a(byte[] bArr, String str) {
        return a(bArr, str, RSAEncrypt.ECB_PKCS1_PADDING);
    }

    private static byte[] a(byte[] bArr, String str, String str2) {
        ByteArrayOutputStream byteArrayOutputStream;
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(c.b().a(str));
        KeyFactory keyFactory = KeyFactory.getInstance(RSAEncrypt.KEY_ALGORITHM);
        PublicKey generatePublic = keyFactory.generatePublic(x509EncodedKeySpec);
        Cipher cipher = Cipher.getInstance(str2);
        cipher.init(1, generatePublic);
        int a2 = a(keyFactory, generatePublic);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byte[] bArr2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    int length = bArr.length;
                    for (int i = 0; i < bArr.length; i += a2) {
                        int i2 = length - i;
                        if (i2 >= a2) {
                            i2 = a2;
                        }
                        byteArrayOutputStream.write(cipher.doFinal(bArr, i, i2));
                    }
                    bArr2 = byteArrayOutputStream.toByteArray();
                } catch (Exception e) {
                    e = e;
                    com.kwad.sdk.core.d.b.a(e);
                    com.kwad.sdk.crash.utils.b.a(byteArrayOutputStream);
                    return bArr2;
                }
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream2 = byteArrayOutputStream;
                com.kwad.sdk.crash.utils.b.a(byteArrayOutputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            com.kwad.sdk.crash.utils.b.a(byteArrayOutputStream2);
            throw th;
        }
        com.kwad.sdk.crash.utils.b.a(byteArrayOutputStream);
        return bArr2;
    }

    private static int b(KeyFactory keyFactory, Key key) {
        try {
            return ((RSAPrivateKeySpec) keyFactory.getKeySpec(key, RSAPrivateKeySpec.class)).getModulus().bitLength() / 8;
        } catch (Exception unused) {
            return 128;
        }
    }

    public static String b(byte[] bArr, String str) {
        return new String(b(bArr, str, RSAEncrypt.ECB_PKCS1_PADDING), "UTF-8");
    }

    private static byte[] b(byte[] bArr, String str, String str2) {
        ByteArrayOutputStream byteArrayOutputStream;
        PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(c.b().a(str));
        KeyFactory keyFactory = KeyFactory.getInstance(RSAEncrypt.KEY_ALGORITHM);
        PrivateKey generatePrivate = keyFactory.generatePrivate(pKCS8EncodedKeySpec);
        Cipher cipher = Cipher.getInstance(str2);
        cipher.init(2, generatePrivate);
        int b2 = b(keyFactory, generatePrivate);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        r0 = null;
        byte[] bArr2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                int length = bArr.length;
                for (int i = 0; i < length; i += b2) {
                    int i2 = length - i;
                    if (i2 >= b2) {
                        i2 = b2;
                    }
                    byteArrayOutputStream.write(cipher.doFinal(bArr, i, i2));
                }
                bArr2 = byteArrayOutputStream.toByteArray();
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream2 = byteArrayOutputStream;
                com.kwad.sdk.crash.utils.b.a(byteArrayOutputStream2);
                throw th;
            }
        } catch (Exception unused2) {
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        com.kwad.sdk.crash.utils.b.a(byteArrayOutputStream);
        return bArr2;
    }
}
