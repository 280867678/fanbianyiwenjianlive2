package com.ta.utdid2.a.a;

import com.pgl.sys.ces.out.ISdkLite;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class a {
    public static String a(String str) {
        byte[] bArr;
        try {
            bArr = a(a(), str.getBytes());
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr != null) {
            return a(bArr);
        }
        return null;
    }

    public static String b(String str) {
        try {
            return new String(b(a(), m5158a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ًًًًًًٍَََُِِِّّّّْْٜٟٕٓٞٗٓٓٞٔٔٙٝٚٛٓٞٝٔٗ  reason: not valid java name and contains not printable characters */
    private static String m5156(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14633));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48422));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64920));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍََُِّْْٜٟٕٜٕٜٟٙٔٞ٘ٛٔٚٝٝٚٝٛٛٙٛٗٝ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m5157(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2069867305;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static byte[] a() throws Exception {
        return f.a(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    private static byte[] b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, m5156("㥨뵣\ufdcb").intern());
        Cipher instance = Cipher.getInstance(m5156("㥨뵣\ufdcb\uffd0㥪뵤\ufddb\uffd0㥹뵭\ufddbﾬ㤜뵶ﷹﾛ㥍뵏ﷶﾘ").intern());
        instance.init(2, secretKeySpec, new IvParameterSpec(b()));
        return instance.doFinal(bArr2);
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, m5156("㥨뵣\ufdcb").intern());
        Cipher instance = Cipher.getInstance(m5156("㥨뵣\ufdcb\uffd0㥪뵤\ufddb\uffd0㥹뵭\ufddbﾬ㤜뵶ﷹﾛ㥍뵏ﷶﾘ").intern());
        instance.init(1, secretKeySpec, new IvParameterSpec(b()));
        return instance.doFinal(bArr2);
    }

    private static byte[] b() {
        try {
            byte[] decode = b.decode(m5156("㥠뵳\ufdc9ﾬ㥟뵣ﶮﾍ㤘뵲\ufdfeﾹ㥹뵂\ufdc8ﾺ㥃뵀ﷳﾓ㥥뵑ﶥￂ").intern().getBytes(m5156("㥼뵲\ufddeￒ㤑").intern()), 2);
            if (decode != null) {
                return f.a(decode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }

    /* renamed from: a  reason: collision with other method in class */
    private static byte[] m5158a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = Integer.valueOf(str.substring(i3, i3 + 2), 16).byteValue();
        }
        return bArr;
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            a(stringBuffer, b2);
        }
        return stringBuffer.toString();
    }

    private static void a(StringBuffer stringBuffer, byte b2) {
        String intern = m5156("㤙봗ﶪￌ㤝봓ﶮ\uffc8㤑봟\ufdd9ﾽ㥪뵢\ufdddﾹ").intern();
        stringBuffer.append(intern.charAt((b2 >> 4) & 15));
        stringBuffer.append(intern.charAt(b2 & 15));
    }
}
