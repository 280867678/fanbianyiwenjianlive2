package defpackage;

import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: RSAEncryptor3.java */
/* renamed from: sl  reason: default package */
/* loaded from: classes2.dex */
public class sl {
    private RSAPrivateKey a;

    public sl(String str, String str2) {
        try {
            c(str);
            b(str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String a(String str) throws Exception {
        return new String(a(a(), ql.b(str)));
    }

    public void b(String str) throws Exception {
        try {
            this.a = (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(ql.b(str)));
        } catch (NullPointerException unused) {
            throw new Exception("私钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
            throw new Exception("私钥非法");
        }
    }

    public void c(String str) throws Exception {
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(ql.b(str)));
        } catch (NullPointerException unused) {
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("公钥非法");
        }
    }

    public RSAPrivateKey a() {
        return this.a;
    }

    public byte[] a(RSAPrivateKey rSAPrivateKey, byte[] bArr) throws Exception {
        if (rSAPrivateKey != null) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, rSAPrivateKey);
                return cipher.doFinal(bArr);
            } catch (InvalidKeyException unused) {
                throw new Exception("解密私钥非法,请检查");
            } catch (NoSuchAlgorithmException unused2) {
                throw new Exception("无此解密算法");
            } catch (BadPaddingException unused3) {
                throw new Exception("密文数据已损坏");
            } catch (IllegalBlockSizeException unused4) {
                throw new Exception("密文长度非法");
            } catch (NoSuchPaddingException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            throw new Exception("解密私钥为空, 请设置");
        }
    }
}
