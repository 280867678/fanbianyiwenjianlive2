package com.jg.bh.e;

import android.util.Base64;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static String f5415a = m4446("뮗⬷舝ﾛ뮓⬳舙ﾗ뮟⬿舕ﾓ뮛⬻舑ﾏ뮇⬧舍ﾋ뮃⬣舉ﾇ뮏⬯舿ﾽ뮵⬑舻ﾹ뮱⬝舷ﾵ뮽⬙舳ﾱ뮹⬅舯ﾭ뮥⬁舫ﾩ뮡⬍舧ﾥ믆\u2b64艌ￌ믂\u2b60艈\uffc8믎\u2b6c").intern();

    /* renamed from: ٌٌٌٌٌُِِّّّّْْْٜٜٟٕٕٟٖٖٛٛٓٙٞٚٚٞٔٓٔٙٗٞٔٔٞ  reason: not valid java name and contains not printable characters */
    private static int m4445(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1506650551);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌَََُُِّْٟٕٖٕٟٜٕٟٖٕٕٜٝٝ٘ٞٛٛٓٞٔٓٛٙٞٚٛٚٚٗ  reason: not valid java name and contains not printable characters */
    private static String m4446(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48118));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11093));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33406));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    static {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static String a(int i2) {
        Random random = new Random(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        while (i2 > 0) {
            sb.append(f5415a.charAt(random.nextInt(f5415a.length())));
            i2--;
        }
        return sb.toString();
    }

    public static String a(String str, String str2) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance(m4446("뮤⬆舿").intern()).generatePublic(new X509EncodedKeySpec(Base64.decode(str2.getBytes(), 0)));
            Cipher instance = Cipher.getInstance(m4446("뮤⬆舿\uffd0뮳⬖舼\uffd0뮸⬺舮ﾞ뮒⬱舗ﾑ뮑").intern());
            instance.init(1, generatePublic);
            return a(a(instance.doFinal(str.getBytes())));
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static byte[] a(String str, byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3 = null;
        if (str == null || bArr == null) {
            return null;
        }
        try {
            bArr2 = str.getBytes(m4446("뮣⬁舸ￒ믎").intern());
        } catch (Exception e2) {
            bArr2 = null;
        }
        byte[] bArr4 = new byte[256];
        for (int i2 = 0; i2 < 256; i2++) {
            bArr4[i2] = (byte) i2;
        }
        if (!(bArr == null || bArr.length == 0)) {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < 256; i5++) {
                i3 = (i3 + (bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) + (bArr4[i5] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT)) & ISdkLite.REGION_UNSET;
                byte b2 = bArr4[i5];
                bArr4[i5] = bArr4[i3];
                bArr4[i3] = b2;
                i4 = (i4 + 1) % bArr.length;
            }
            bArr3 = bArr4;
        }
        byte[] bArr5 = new byte[bArr2.length];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < bArr2.length) {
            i8 = (i8 + 1) & ISdkLite.REGION_UNSET;
            int i9 = ((bArr3[i8] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) + i7) & ISdkLite.REGION_UNSET;
            byte b3 = bArr3[i8];
            bArr3[i8] = bArr3[i9];
            bArr3[i9] = b3;
            bArr5[i6] = (byte) (bArr3[((bArr3[i8] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) + (bArr3[i9] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT)) & ISdkLite.REGION_UNSET] ^ bArr2[i6]);
            i6++;
            i7 = i9;
        }
        return bArr5;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b2 : bArr) {
            stringBuffer.append((char) b2);
        }
        return stringBuffer.toString();
    }

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        String str2 = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            String hexString = Integer.toHexString(str.charAt(i2) & 255);
            if (hexString.length() == 1) {
                hexString = m4446("믆").intern() + hexString;
            }
            str2 = str2 + hexString;
        }
        return str2;
    }
}
