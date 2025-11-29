package com.limit.cache.p346h;

import android.util.Base64;
import com.limit.cache.p343f.C5592h;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p089d.p090a.p093l.C1474g;

/* renamed from: com.limit.cache.h.c0 */
/* loaded from: classes.dex */
public class C5653c0 {

    /* renamed from: a */
    private static final IvParameterSpec f23499a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: b */
    private Key f23500b;

    /* renamed from: c */
    private IvParameterSpec f23501c;

    /* renamed from: d */
    private Cipher f23502d;

    public C5653c0(String str, int i, String str2) {
        this.f23500b = i == 256 ? new SecretKeySpec(m7684i("SHA-256", str), "AES") : new SecretKeySpec(m7684i("MD5", str), "AES");
        this.f23501c = str2 != null ? new IvParameterSpec(m7684i("MD5", str2)) : f23499a;
        m7681l();
    }

    /* renamed from: a */
    public static String m7692a(String str) {
        String m7689d = m7689d(str);
        C1474g.m21707b("SpLogUtils", m7689d);
        return m7689d;
    }

    /* renamed from: d */
    public static String m7689d(String str) {
        try {
            return new C5653c0(C1474g.f6865b, 128, "################").m7691b(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static String m7688e(String str) {
        String m7685h = m7685h(str);
        C1474g.m21707b("SpLogUtils", m7685h);
        return m7685h;
    }

    /* renamed from: h */
    public static String m7685h(String str) {
        return new C5653c0(C1474g.f6865b, 128, "################").m7687f(str);
    }

    /* renamed from: i */
    private static byte[] m7684i(String str, String str2) {
        try {
            return m7683j(str, str2.getBytes("UTF-8"));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: j */
    private static byte[] m7683j(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: k */
    public static String m7682k() {
        String str = System.currentTimeMillis() + "";
        C1474g.m21707b("SpLogUtils==", str);
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(C5592h.m7842a(String.valueOf(c)));
        }
        String trim = sb.toString().toLowerCase().trim();
        C1474g.m21706c("SpLogUtils", trim);
        return trim;
    }

    /* renamed from: l */
    private void m7681l() {
        try {
            this.f23502d = Cipher.getInstance("AES/CBC/PKCS5Padding");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: b */
    public String m7691b(String str) {
        try {
            return m7690c(Base64.decode(str, 0));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: c */
    public String m7690c(byte[] bArr) {
        try {
            this.f23502d.init(2, this.f23500b, this.f23501c);
            return new String(this.f23502d.doFinal(bArr), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: f */
    public String m7687f(String str) {
        try {
            return m7686g(str.getBytes("UTF-8"));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: g */
    public String m7686g(byte[] bArr) {
        try {
            this.f23502d.init(1, this.f23500b, this.f23501c);
            return new String(Base64.encode(this.f23502d.doFinal(bArr), 0), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
