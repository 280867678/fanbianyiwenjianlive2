package com.limit.cache.p341h;

import android.util.Base64;
import com.limit.cache.p339f.C5454h;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p089d.p090a.p093l.C1441g;

/* renamed from: com.limit.cache.h.x */
/* loaded from: classes.dex */
public class C5525x {

    /* renamed from: a */
    private static final IvParameterSpec f21065a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: b */
    private Key f21066b;

    /* renamed from: c */
    private IvParameterSpec f21067c;

    /* renamed from: d */
    private Cipher f21068d;

    public C5525x(String str, int i, String str2) {
        this.f21066b = i == 256 ? new SecretKeySpec(m24510i("SHA-256", str), "AES") : new SecretKeySpec(m24510i("MD5", str), "AES");
        this.f21067c = str2 != null ? new IvParameterSpec(m24510i("MD5", str2)) : f21065a;
        m24513l();
    }

    /* renamed from: a */
    public static String m24506a(String str) {
        String m24507d = m24507d(str);
        C1441g.m7354b("SpLogUtils", m24507d);
        return m24507d;
    }

    /* renamed from: d */
    public static String m24507d(String str) {
        try {
            return new C5525x(C1441g.f6855b, 128, "################").mo21172b(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static String m24508e(String str) {
        String m24509h = m24509h(str);
        C1441g.m7354b("SpLogUtils", m24509h);
        return m24509h;
    }

    /* renamed from: h */
    public static String m24509h(String str) {
        return new C5525x(C1441g.f6855b, 128, "################").mo21174f(str);
    }

    /* renamed from: i */
    private static byte[] m24510i(String str, String str2) {
        try {
            return m24511j(str, str2.getBytes("UTF-8"));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: j */
    private static byte[] m24511j(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: k */
    public static String m24512k() {
        String str = System.currentTimeMillis() + "";
        C1441g.m7354b("SpLogUtils==", str);
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(C5454h.m24292a(String.valueOf(c)));
        }
        String trim = sb.toString().toLowerCase().trim();
        C1441g.m7355c("SpLogUtils", trim);
        return trim;
    }

    /* renamed from: l */
    private void m24513l() {
        try {
            this.f21068d = Cipher.getInstance("AES/CBC/PKCS5Padding");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: b */
    public String mo21172b(String str) {
        try {
            return mo21173c(Base64.decode(str, 0));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: c */
    public String mo21173c(byte[] bArr) {
        try {
            this.f21068d.init(2, this.f21066b, this.f21067c);
            return new String(this.f21068d.doFinal(bArr), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: f */
    public String mo21174f(String str) {
        try {
            return mo21175g(str.getBytes("UTF-8"));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: g */
    public String mo21175g(byte[] bArr) {
        try {
            this.f21068d.init(1, this.f21066b, this.f21067c);
            return new String(Base64.encode(this.f21068d.doFinal(bArr), 0), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
