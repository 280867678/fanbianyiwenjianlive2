package com.gen.p172mh.webapp_extensions.utils;

import android.util.Base64;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.gen.mh.webapp_extensions.utils.b */
/* loaded from: classes4.dex */
public class C5449b {

    /* renamed from: a */
    private String f15868a;

    /* renamed from: c */
    private String f15870c;

    /* renamed from: b */
    private String f15869b = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKzfcbQHLCXqVRrcBOj8H+4ccWd6rwEc+p1LDfMQCCz9CTguRQOh15/pMwqkQW8EWX9FmQkJOM6/vENcUcP7emMCAwEAAQ==";

    /* renamed from: d */
    private int f15871d = 2;

    public C5449b(long j) {
        this.f15868a = "a70f318a787706d612b83336acd4f297";
        this.f15870c = "a396202596eacb41";
        String valueOf = String.valueOf(j);
        String a = m52109a(new Random(), "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789", 12);
        this.f15868a = valueOf.substring(valueOf.length() - 4) + a;
        this.f15870c = this.f15868a;
    }

    /* renamed from: a */
    public String m52109a(Random random, String str, int i) {
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = str.charAt(random.nextInt(str.length()));
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public String m52110a(String str) {
        return C5451d.m52101a(C5452e.m52098a(str.getBytes(), this.f15868a.getBytes(), JceEncryptionConstants.f8530b, this.f15870c.getBytes()));
    }

    /* renamed from: b */
    public String m52108b(String str) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f15870c.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f15868a.getBytes("UTF-8"), JceEncryptionConstants.f8529a);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 2)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public String m52111a() throws Exception {
        byte[] decode = Base64.decode(this.f15869b, 2);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode)));
        return Base64.encodeToString(cipher.doFinal(this.f15868a.getBytes("UTF-8")), 2);
    }
}
