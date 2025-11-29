package com.duoduo.util;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: StringCodec.java */
/* loaded from: classes.dex */
public class j0 {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f4842c = {-17, -69, -65};

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f4843d = {-2, -1};

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f4844e = {-1, -2};

    /* renamed from: f  reason: collision with root package name */
    protected static Map<String, byte[]> f4845f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private boolean f4846a = false;

    /* renamed from: b  reason: collision with root package name */
    private String f4847b;

    static {
        f4845f.put(m3951("ቜ뼶ᄁￒሱ").intern(), f4842c);
        f4845f.put(m3951("ቜ뼶ᄁￇ").intern(), f4842c);
        f4845f.put(m3951("ቜ뼶ᄁￒሸ뽔ᄅﾺ").intern(), f4843d);
        f4845f.put(m3951("ቜ뼶ᄁￒሸ뽔ᄋﾺ").intern(), f4844e);
    }

    /* renamed from: ًًًًٌٌٍٍَُُُُِّّْْْْْٖٖٟٖٖٜٕٟٛٞٞٓٗٞٚٔٝٙٚ  reason: not valid java name and contains not printable characters */
    private static String m3951(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4617));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48994));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4423));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍَُُُُُِّّٕٜٕٖٜٜٔٝٔ٘ٔٝٚٓٓٙٗ٘ٞٔٝٗٛٛٙٙٛٞٙ  reason: not valid java name and contains not printable characters */
    private static int m3952(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1857654806;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(boolean z) {
        this.f4846a = z;
    }

    public boolean b() {
        return this.f4846a;
    }

    public static boolean b(byte[] bArr) {
        return b(bArr, 0, bArr.length);
    }

    public byte[] a(String str, String str2) throws UnsupportedEncodingException {
        byte[] bArr;
        if (str2 == null) {
            str2 = System.getProperty(m3951("ቯ뼋ᄫﾚሧ뼇ᄩﾜቦ뼆ᄮﾑቮ").intern());
        }
        byte[] bytes = str.getBytes(str2);
        this.f4847b = str2;
        if (!this.f4846a || (bArr = f4845f.get(str2)) == null) {
            return bytes;
        }
        byte[] bArr2 = new byte[bArr.length + bytes.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bytes, 0, bArr2, bArr.length, bytes.length);
        return bArr2;
    }

    public static boolean b(byte[] bArr, int i2, int i3) {
        if (a(bArr, i2, f4842c)) {
            return true;
        }
        boolean z = false;
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            if ((bArr[i4] & 192) == 192) {
                int i5 = 2;
                while (i5 < 8 && ((1 << (7 - i5)) & bArr[i4]) != 0) {
                    i5++;
                }
                for (int i6 = 1; i6 < i5; i6++) {
                    int i7 = i4 + i6;
                    if (i7 >= i3 || (bArr[i7] & 192) != 128) {
                        return false;
                    }
                }
                z = true;
            }
        }
        return z;
    }

    public static boolean b(String str, String str2) throws UnsupportedEncodingException {
        j0 j0Var = new j0();
        return j0Var.a(j0Var.a(str, str2), str2).equals(str);
    }

    public byte[] a(String str) throws UnsupportedEncodingException {
        return a(str, (String) null);
    }

    public String a(byte[] bArr) throws UnsupportedEncodingException {
        return a(bArr, 0, bArr.length, null);
    }

    public String a(byte[] bArr, String str) throws UnsupportedEncodingException {
        return a(bArr, 0, bArr.length, str);
    }

    public String a(byte[] bArr, int i2, int i3) throws UnsupportedEncodingException {
        return a(bArr, i2, i3, null);
    }

    public String a(byte[] bArr, int i2, int i3, String str) throws UnsupportedEncodingException {
        if (str == null) {
            str = System.getProperty(m3951("ቯ뼋ᄫﾚሧ뼇ᄩﾜቦ뼆ᄮﾑቮ").intern());
        }
        this.f4847b = null;
        for (Map.Entry<String, byte[]> entry : f4845f.entrySet()) {
            byte[] value = entry.getValue();
            if (a(bArr, i2, value)) {
                this.f4847b = entry.getKey();
                return new String(bArr, value.length + i2, i3 - value.length, this.f4847b);
            }
        }
        if (!b(bArr, i2, i3)) {
            return new String(bArr, 0, i3, str);
        }
        this.f4847b = m3951("ቜ뼶ᄁￒሱ").intern();
        return new String(bArr, i2, i3, this.f4847b);
    }

    public String a() {
        return this.f4847b;
    }

    private static boolean a(byte[] bArr, int i2, byte[] bArr2) {
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            int i4 = i3 + i2;
            if (i4 == bArr.length || bArr[i4] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }
}
