package com.ali.auth.third.core.rpc.a;

import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.Base64;
import com.ali.auth.third.core.util.Base64URLSafe;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static ThreadLocal<a> f977a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f978b = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: c  reason: collision with root package name */
    private IvParameterSpec f979c = null;

    /* renamed from: d  reason: collision with root package name */
    private Cipher f980d = null;

    private a() {
        b();
    }

    public static a a() {
        if (f977a.get() == null) {
            f977a.set(new a());
        }
        return f977a.get();
    }

    private void b() {
        String intern = m126("쀢㉮糲ￅ쀄㉎糏ﾚ쀑㉊糕ﾚ쀠㉂糑ﾗ쀆㉙粛ﾘ쀆㉅糄ﾍ쀂㉟糄\uffdf쀀㉂糑ﾗ쀆㉙粁ﾚ쀑㉙糎ﾍ").intern();
        String intern2 = m126("쀂㉞糕ﾗ쁍㉪糤ﾬ쀠㉙糘ﾏ쀗㉄").intern();
        if (this.f980d == null) {
            try {
                this.f980d = Cipher.getInstance(m126("쀢㉮糲\uffd0쀠㉩糢\uffd0쀳㉠糢ﾬ쁖㉻糀ﾛ쀇㉂糏ﾘ").intern());
                this.f979c = new IvParameterSpec(f978b);
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
                SDKLogger.e(intern2, intern, e2);
            }
        }
    }

    /* renamed from: ًٌٌٍٍٍِِِِّّْٖٟٜٜٜٖٕٕٞٙٞٙٔٔٚٛٚٓٔٞٛٝ٘٘ٞ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m126(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49251));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12843));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31905));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍََََُِّّٖٜٕٜٕٖٖٖٝٓ٘ٗٓٞٗٛٓٓٔ٘ٛٝ٘ٞٔ٘ٔٝ  reason: not valid java name and contains not printable characters */
    private static int m127(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2080230715);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a(String str, String str2) {
        String intern = m126("쀶㉿糧ￒ쁛").intern();
        if (!(str == null || str2 == null)) {
            try {
                byte[] a2 = a(str.getBytes(intern), str2.getBytes(intern));
                if (a2 != null) {
                    return Base64.encode(a2);
                }
            } catch (UnsupportedEncodingException e2) {
                SDKLogger.e(m126("쀂㉞糕ﾗ쁍㉪糤ﾬ쀠㉙糘ﾏ쀗㉄").intern(), m126("쀢㉮糲ￅ쀆㉅糂ﾍ쀚㉛糕ￅ").intern() + str + m126("쁙㉸糕ﾍ쀊㉅糆\uffdf쀗㉄粁ﾽ쀚㉟糄\uffdf쀢㉙糓ﾞ쀚㈋糤ﾍ쀑㉄糓").intern(), e2);
            }
        }
        return null;
    }

    public byte[] a(byte[] bArr, byte[] bArr2) {
        Throwable e2;
        StringBuilder sb;
        String intern = m126("쁙㉎糏ﾜ쀑㉒糑ﾋ쁃㉏糀ﾋ쀂㈋糄ﾍ쀑㉄糓").intern();
        String intern2 = m126("쀢㉮糲ￅ쀆㉅糂ﾍ쀚㉛糕ￅ").intern();
        String intern3 = m126("쀂㉞糕ﾗ쁍㉪糤ﾬ쀠㉙糘ﾏ쀗㉄").intern();
        if (!(bArr == null || bArr2 == null)) {
            try {
                this.f980d.init(1, new SecretKeySpec(bArr2, m126("쀢㉮糲").intern()), this.f979c);
                return this.f980d.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e3) {
                e2 = e3;
                sb = new StringBuilder();
                sb.append(intern2);
                sb.append(bArr);
                sb.append(intern);
                SDKLogger.e(intern3, sb.toString(), e2);
                return null;
            } catch (InvalidKeyException e4) {
                e2 = e4;
                sb = new StringBuilder();
                sb.append(intern2);
                sb.append(bArr);
                sb.append(intern);
                SDKLogger.e(intern3, sb.toString(), e2);
                return null;
            } catch (BadPaddingException e5) {
                e2 = e5;
                sb = new StringBuilder();
                sb.append(intern2);
                sb.append(bArr);
                sb.append(intern);
                SDKLogger.e(intern3, sb.toString(), e2);
                return null;
            } catch (IllegalBlockSizeException e6) {
                e2 = e6;
                sb = new StringBuilder();
                sb.append(intern2);
                sb.append(bArr);
                sb.append(intern);
                SDKLogger.e(intern3, sb.toString(), e2);
                return null;
            }
        }
        return null;
    }

    public String b(String str, String str2) {
        StringBuilder sb;
        String intern;
        String trim = str.trim();
        int intValue = Integer.valueOf(trim.substring(0, 8), 16).intValue();
        String substring = intValue == trim.length() - 8 ? trim.substring(8) : trim.substring(8, intValue + 8);
        int length = substring.length() % 4;
        if (length == 1) {
            sb = new StringBuilder();
            sb.append(substring);
            intern = m126("쁞㈖粜").intern();
        } else if (length == 2) {
            sb = new StringBuilder();
            sb.append(substring);
            intern = m126("쁞㈖").intern();
        } else {
            if (length == 3) {
                sb = new StringBuilder();
                sb.append(substring);
                intern = m126("쁞").intern();
            }
            return c(substring, str2);
        }
        sb.append(intern);
        substring = sb.toString();
        return c(substring, str2);
    }

    public byte[] b(byte[] bArr, byte[] bArr2) {
        Throwable e2;
        StringBuilder sb;
        String intern = m126("쁙㉏糄ﾜ쀑㉒糑ﾋ쁃㉏糀ﾋ쀂㈋糄ﾍ쀑㉄糓").intern();
        String intern2 = m126("쀢㉮糲ￅ쀇㉎糂ﾍ쀚㉛糕ￅ").intern();
        String intern3 = m126("쀂㉞糕ﾗ쁍㉪糤ﾬ쀠㉙糘ﾏ쀗㉄").intern();
        if (bArr == null) {
            return null;
        }
        try {
            this.f980d.init(2, new SecretKeySpec(bArr2, m126("쀢㉮糲").intern()), this.f979c);
            return this.f980d.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e3) {
            e2 = e3;
            sb = new StringBuilder();
            sb.append(intern2);
            sb.append(bArr);
            sb.append(intern);
            SDKLogger.e(intern3, sb.toString(), e2);
            return null;
        } catch (InvalidKeyException e4) {
            e2 = e4;
            sb = new StringBuilder();
            sb.append(intern2);
            sb.append(bArr);
            sb.append(intern);
            SDKLogger.e(intern3, sb.toString(), e2);
            return null;
        } catch (BadPaddingException e5) {
            e2 = e5;
            sb = new StringBuilder();
            sb.append(intern2);
            sb.append(bArr);
            sb.append(intern);
            SDKLogger.e(intern3, sb.toString(), e2);
            return null;
        } catch (IllegalBlockSizeException e6) {
            e2 = e6;
            sb = new StringBuilder();
            sb.append(intern2);
            sb.append(bArr);
            sb.append(intern);
            SDKLogger.e(intern3, sb.toString(), e2);
            return null;
        }
    }

    public String c(String str, String str2) {
        String intern = m126("쀶㉿糧ￒ쁛").intern();
        if (!(str == null || str2 == null)) {
            try {
                byte[] b2 = b(Base64URLSafe.decode(str), str2.getBytes(intern));
                if (b2 != null) {
                    return new String(b2, intern);
                }
            } catch (UnsupportedEncodingException e2) {
                SDKLogger.e(m126("쀂㉞糕ﾗ쁍㉪糤ﾬ쀠㉙糘ﾏ쀗㉄").intern(), m126("쀢㉮糲ￅ쀇㉎糂ﾍ쀚㉛糕ￅ").intern() + str + m126("쁙㉸糕ﾍ쀊㉅糆\uffdf쀗㉄粁ﾽ쀚㉟糄\uffdf쀢㉙糓ﾞ쀚㈋糤ﾍ쀑㉄糓").intern(), e2);
            }
        }
        return null;
    }
}
