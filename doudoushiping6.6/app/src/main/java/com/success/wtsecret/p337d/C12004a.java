package com.success.wtsecret.p337d;

import com.success.wtsecret.p334a.C11989a;
import com.success.wtsecret.wtsecret.C12034g;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.BufferedReader;
import java.io.FileReader;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.success.wtsecret.d.a */
/* loaded from: classes3.dex */
public class C12004a {

    /* renamed from: a */
    public static C12004a f40766a;

    /* renamed from: d */
    private static final char[] f40767d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private RSAPrivateKey f40768b;

    /* renamed from: c */
    private RSAPublicKey f40769c;

    public C12004a() {
        try {
            m31822d(C12034g.m31585a().m31582c());
            m31821e(C12034g.m31585a().m31581d());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public String m31829a(String str) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        ArrayList arrayList = new ArrayList();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            arrayList.add(readLine);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < arrayList.size() - 1; i++) {
            sb.append((String) arrayList.get(i));
            sb.append("\r");
        }
        return sb.toString();
    }

    /* renamed from: b */
    public String m31824b(String str) throws Exception {
        return new String(m31828a(m31831a(), C11989a.m31859f(str)));
    }

    /* renamed from: c */
    public String m31823c(String str) throws Exception {
        return C11989a.m31864a(m31827a(m31825b(), str.getBytes()));
    }

    /* renamed from: a */
    public static void m31830a(C12004a aVar) {
        f40766a = aVar;
    }

    /* renamed from: a */
    public RSAPrivateKey m31831a() {
        return this.f40768b;
    }

    /* renamed from: b */
    public RSAPublicKey m31825b() {
        return this.f40769c;
    }

    /* renamed from: d */
    public void m31822d(String str) throws Exception {
        try {
            this.f40769c = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(C11989a.m31859f(str)));
        } catch (NullPointerException unused) {
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("公钥非法");
        }
    }

    /* renamed from: e */
    public void m31821e(String str) throws Exception {
        try {
            this.f40768b = (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(C11989a.m31859f(str)));
        } catch (NullPointerException unused) {
            throw new Exception("私钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
            throw new Exception("私钥非法");
        }
    }

    /* renamed from: a */
    public byte[] m31827a(RSAPublicKey rSAPublicKey, byte[] bArr) throws Exception {
        if (rSAPublicKey != null) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, rSAPublicKey);
                return cipher.doFinal(bArr);
            } catch (InvalidKeyException unused) {
                throw new Exception("加密公钥非法,请检查");
            } catch (NoSuchAlgorithmException unused2) {
                throw new Exception("无此加密算法");
            } catch (BadPaddingException unused3) {
                throw new Exception("明文数据已损坏");
            } catch (IllegalBlockSizeException unused4) {
                throw new Exception("明文长度非法");
            } catch (NoSuchPaddingException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            throw new Exception("加密公钥为空, 请设置");
        }
    }

    /* renamed from: a */
    public byte[] m31828a(RSAPrivateKey rSAPrivateKey, byte[] bArr) throws Exception {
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

    /* renamed from: a */
    public static String m31826a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            sb.append(f40767d[(bArr[i] & 240) >>> 4]);
            sb.append(f40767d[bArr[i] & C16075n.f50006m]);
            if (i < bArr.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
