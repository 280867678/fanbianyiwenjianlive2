package com.duoduo.util.s0;

import android.util.Base64;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import e.a.a.c.b;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: MagicCrypt.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: d  reason: collision with root package name */
    private static final IvParameterSpec f4987d = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: e  reason: collision with root package name */
    private static final String f4988e = "AES";

    /* renamed from: f  reason: collision with root package name */
    private static final String f4989f = "AES/CBC/PKCS5Padding";

    /* renamed from: a  reason: collision with root package name */
    private Key f4990a;

    /* renamed from: b  reason: collision with root package name */
    private IvParameterSpec f4991b;

    /* renamed from: c  reason: collision with root package name */
    private Cipher f4992c;

    public c(String str) {
        this(str, b.FILTER_TYPE_DUPLICATE_MERGE);
    }

    private static byte[] a(String str, String str2) {
        try {
            return a(str, str2.getBytes(m4084("꣑\udefe풩ￒꢼ").intern()));
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    public static String c(String str) {
        String e2 = e(str);
        return k0.e(e2) ? m4084("\ua8ff\uded7").intern() : e2;
    }

    public static String d(String str) {
        try {
            return new c(m4084("ꣷ\udec6풉ￍ\ua8fd\udec5풫ﾪ\ua8cb\uded8풅ﾊ꣭\udec5풌ﾊ").intern(), b.FILTER_TYPE_DUPLICATE_MERGE, m4084("ꢶ\udec7풇ﾞ꣩\udee9풄ￎ꣬\udecf풃ﾌꣶ\udefe").intern()).a(str);
        } catch (Exception e2) {
            String j2 = j(str);
            e2.printStackTrace();
            return j2;
        }
    }

    public static String e(String str) {
        try {
            return new c(m4084("ꣷ\udece풉ￍ꣣\udec5풫ﾪ\ua8cb\udece풅ﾊ꣩\udec5품ﾊ").intern(), b.FILTER_TYPE_DUPLICATE_MERGE, m4084("ꢶ\udecd풇ﾓ꣩\udee9풃ￎ꣬\udec8풃ﾌꣵ\udefe").intern()).a(str);
        } catch (Exception e2) {
            String j2 = j(str);
            e2.printStackTrace();
            return j2;
        }
    }

    public static String f(String str) {
        try {
            return new c(m4084("ꣷ\udec6풉ￍ\ua8fd\udec5풫ﾪ\ua8cb\uded8퓜ﾛ꣭\udec5풌ﾊ").intern(), b.FILTER_TYPE_DUPLICATE_MERGE, m4084("ꢶ\udec7풇ﾞ꣩\udee9풄ￎ꣬\udecf풃ﾌꣶ\udefe").intern()).a(str);
        } catch (Exception e2) {
            String j2 = j(str);
            e2.printStackTrace();
            return j2;
        }
    }

    public static String g(String str) {
        return new c(m4084("ꣷ\udece풉ￍ꣣\udec5풫ﾪ\ua8cb\udece풅ﾊ꣩\udec5품ﾊ").intern(), b.FILTER_TYPE_DUPLICATE_MERGE, m4084("ꢶ\udecd풇ﾓ꣩\udee9풃ￎ꣬\udec8풃ﾌꣵ\udefe").intern()).b(str);
    }

    public static String h(String str) {
        return new c(m4084("ꣷ\udec6풉ￍ\ua8fd\udec5풫ﾪ\ua8cb\uded8퓜ﾛ꣭\udec5풌ﾊ").intern(), b.FILTER_TYPE_DUPLICATE_MERGE, m4084("ꢶ\udec7풇ﾞ꣩\udee9풄ￎ꣬\udecf풃ﾌꣶ\udefe").intern()).b(str);
    }

    public static String i(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str.charAt(0));
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        try {
            MessageDigest instance = MessageDigest.getInstance(m4084("꣗\udee2풮ￒꢵ").intern());
            instance.update(sb2.getBytes());
            for (byte b2 : instance.digest()) {
                sb3.append(Integer.toHexString(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT));
            }
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
        }
        return sb3.toString().substring(24);
    }

    private static String j(String str) {
        if (str == null) {
            return null;
        }
        try {
            int indexOf = str.indexOf(m4084("ꢸ\uded9풌ﾍ꣭\udeda풛").intern());
            if (indexOf <= 0) {
                return null;
            }
            return new c(m4084("ꣷ\udece풉ￍ꣣\udec5풫ﾪ\ua8cb\udece풅ﾊ꣩\udec5품ﾊ").intern(), b.FILTER_TYPE_DUPLICATE_MERGE, m4084("ꢶ\udecd풇ﾓ꣩\udee9풃ￎ꣬\udec8풃ﾌꣵ\udefe").intern()).a(str.substring(0, indexOf));
        } catch (Exception e2) {
            a.UseHttps = true;
            o0.c(m4084("꣖\udecf풟ﾞ꣭\uded8풫ﾚ꣧\uded8풖ﾏ꣰\udef9풛ﾍ꣭\udec4품").intern(), str);
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[Catch: Exception -> 0x0038, TryCatch #0 {Exception -> 0x0038, blocks: (B:4:0x000d, B:6:0x0014, B:12:0x002a, B:14:0x0030), top: B:20:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String k(java.lang.String r4) {
        /*
            java.lang.String r0 = "ꢸ\uded9풌ﾍ꣭\udeda풛"
            java.lang.String r0 = m4084(r0)
            java.lang.String r0 = r0.intern()
            r1 = 0
            if (r4 == 0) goto L_0x003c
            boolean r2 = r4.startsWith(r0)     // Catch: Exception -> 0x0038
            r3 = 0
            if (r2 != 0) goto L_0x0027
            java.lang.String r2 = "ꣷ\udec9풝ﾖꣴ\udede퓑"
            java.lang.String r2 = m4084(r2)     // Catch: Exception -> 0x0038
            java.lang.String r2 = r2.intern()     // Catch: Exception -> 0x0038
            boolean r2 = r4.endsWith(r2)     // Catch: Exception -> 0x0038
            if (r2 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r2 = 0
            goto L_0x0028
        L_0x0027:
            r2 = 1
        L_0x0028:
            if (r2 == 0) goto L_0x0036
            int r0 = r4.indexOf(r0)     // Catch: Exception -> 0x0038
            if (r0 <= 0) goto L_0x0035
            java.lang.String r4 = r4.substring(r3, r0)     // Catch: Exception -> 0x0038
            goto L_0x0036
        L_0x0035:
            r4 = r1
        L_0x0036:
            r1 = r4
            goto L_0x003c
        L_0x0038:
            r4 = move-exception
            r4.printStackTrace()
        L_0x003c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.s0.c.k(java.lang.String):java.lang.String");
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍََََُُّْٖٖٟٜٖٕٟ٘ٙٓٗٚٞٞٚٚٞٙٔ٘ٓٝٛ  reason: not valid java name and contains not printable characters */
    private static int m4083(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-892961524);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍِّْْْْْٖٖٜٟٖٞٛٗٝٗٛٝٛٔٙٛ٘ٝٓٞٛٝٔٛٔٝ  reason: not valid java name and contains not printable characters */
    private static String m4084(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43140));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57002));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54511));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String b(String str) {
        try {
            return b(str.getBytes(m4084("꣑\udefe풩ￒꢼ").intern()));
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    public c(String str, int i2) {
        this(str, i2, null);
    }

    public c(String str, int i2, String str2) {
        String intern = m4084("\ua8c5\udeef풼").intern();
        String intern2 = m4084("\ua8c9\udeee퓚").intern();
        if (i2 == 256) {
            this.f4990a = new SecretKeySpec(a(m4084("꣗\udee2풮ￒꢶ\ude9f퓙").intern(), str), intern);
        } else {
            this.f4990a = new SecretKeySpec(a(intern2, str), intern);
        }
        if (str2 != null) {
            this.f4991b = new IvParameterSpec(a(intern2, str2));
        } else {
            this.f4991b = f4987d;
        }
        a();
    }

    private static byte[] a(String str, byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return instance.digest();
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    public String b(byte[] bArr) {
        try {
            this.f4992c.init(1, this.f4990a, this.f4991b);
            return new String(Base64.encode(this.f4992c.doFinal(bArr), 0), m4084("꣑\udefe풩ￒꢼ").intern());
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    private void a() {
        try {
            this.f4992c = Cipher.getInstance(m4084("\ua8c5\udeef풼\uffd0\ua8c7\udee8풬\uffd0꣔\udee1풬ﾬꢱ\udefa풎ﾛ꣠\udec3풁ﾘ").intern());
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    public String a(String str) {
        try {
            return a(Base64.decode(str, 0));
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    public String a(byte[] bArr) {
        try {
            this.f4992c.init(2, this.f4990a, this.f4991b);
            return new String(this.f4992c.doFinal(bArr), m4084("꣑\udefe풩ￒꢼ").intern());
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }
}
