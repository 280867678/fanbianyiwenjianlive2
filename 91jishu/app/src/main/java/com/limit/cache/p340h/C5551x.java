package com.limit.cache.p340h;

import android.util.Base64;
import com.limit.cache.p338f.C5480h;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p089d.p090a.p093l.C1459g;

/* renamed from: com.limit.cache.h.x */
/* loaded from: classes.dex */
public class C5551x {

    /* renamed from: a */
    private static final IvParameterSpec f23217a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: b */
    private Key f23218b;

    /* renamed from: c */
    private IvParameterSpec f23219c;

    /* renamed from: d */
    private Cipher f23220d;

    public C5551x(String str, int i, String str2) {
        this.f23218b = i == 256 ? new SecretKeySpec(m6930i("SHA-256", str), "AES") : new SecretKeySpec(m6930i("MD5", str), "AES");
        this.f23219c = str2 != null ? new IvParameterSpec(m6930i("MD5", str2)) : f23217a;
        m6927l();
    }

    /* renamed from: a */
    public static String m6938a(String str) {
        String m6935d = m6935d(str);
        C1459g.m20686b("SpLogUtils", m6935d);
        return m6935d;
    }

    /* renamed from: d */
    public static String m6935d(String str) {
        try {
            return new C5551x(C1459g.f6861b, 128, "################").m6937b(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static String m6934e(String str) {
        String m6931h = m6931h(str);
        C1459g.m20686b("SpLogUtils", m6931h);
        return m6931h;
    }

    /* renamed from: h */
    public static String m6931h(String str) {
        return new C5551x(C1459g.f6861b, 128, "################").m6933f(str);
    }

    /* renamed from: i */
    private static byte[] m6930i(String str, String str2) {
        try {
            return m6929j(str, str2.getBytes("UTF-8"));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: j */
    private static byte[] m6929j(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: k */
    public static String m6928k() {
        String str = System.currentTimeMillis() + "";
        C1459g.m20686b("SpLogUtils==", str);
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(C5480h.m7104a(String.valueOf(c)));
        }
        String trim = sb.toString().toLowerCase().trim();
        C1459g.m20685c("SpLogUtils", trim);
        return trim;
    }

    /* renamed from: l */
    private void m6927l() {
        try {
            this.f23220d = Cipher.getInstance("AES/CBC/PKCS5Padding");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: b */
    public String m6937b(String str) {
        try {
            return m6936c(Base64.decode(str, 0));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: c */
    public String m6936c(byte[] bArr) {
        try {
            this.f23220d.init(2, this.f23218b, this.f23219c);
            return new String(this.f23220d.doFinal(bArr), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: f */
    public String m6933f(String str) {
        try {
            return m6932g(str.getBytes("UTF-8"));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* renamed from: g */
    public String m6932g(byte[] bArr) {
        try {
            this.f23220d.init(1, this.f23218b, this.f23219c);
            return new String(Base64.encode(this.f23220d.doFinal(bArr), 0), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
