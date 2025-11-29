package com.ali.auth.third.core.cookies;

import android.text.format.Time;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f936a = Pattern.compile(m42("⪾䔿\uef3eￒ⪯䔹\uef75ￎ⪺䕖\uef73ￖ⫍䕉\uef2eﾢ⪾䔿\uef4fￒ⫌䔅\uef23ﾅ⫋䔟\uef3dￓ⪯䔙\uef27ﾤ⪻䕄\uef53ￗ⫍䕔\uef23ￆ⫋䔟\uef3cￓ⪢䔙\uef27ﾤ⪶䔹\uef26ﾤ⪦䕉\uef37ﾢ⫭䕕\uef22ￍ⫫䕞\uef55ￏ⪻䕝\uef53ﾤ⪦䕉\uef37ﾢ⪬䔿\uef3eￒ⪯䔹\uef55ￏ⪻䕝\uef53ￖ").intern());

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f937b = Pattern.compile(m42("⫍䕄\uef53ￗ⫍䔥\uef23ﾥ⫷䕉\uef74ﾢ⫭䕗\uef22ￆ⫫䕍\uef55\uffdf⫋䕏\uef26ﾤ⪦䕉\uef37ﾢ⫭䕕\uef22ￍ⫫䕍\uef55\uffdf⫋䕌\uef55ￏ⪻䕝\uef53ﾄ⪧䕈\uef3cﾂ⪬䔿\uef3eￒ⪯䔹\uef55ￏ⪻䕝\uef53ￅ⫍䕔\uef23ￆ⫋䔿\uef3eￒ⪯䔹\uef27ﾤ⪶䔹\uef26ﾤ⪦䕉\uef37ﾢ⫭䕖\uef22ￋ⫫䕍").intern());

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f938a;

        /* renamed from: b  reason: collision with root package name */
        int f939b;

        /* renamed from: c  reason: collision with root package name */
        int f940c;

        a(int i2, int i3, int i4) {
            this.f938a = i2;
            this.f939b = i3;
            this.f940c = i4;
        }

        /* renamed from: ًًًًٌٌٌٍٍٍََُُُّْْْٕٟٖٕٟٜٟٟٜٚٝٚٙ٘ٛٓٞٔ٘ٞٙ  reason: not valid java name and contains not printable characters */
        private static int m44(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-34025238);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍَََََُِّْٜٖٕٟٖٟٜٗ٘ٓٛٔٚٞ٘ٞٞٙ٘ٛٝٔٛٛٚ  reason: not valid java name and contains not printable characters */
        private static String m45(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27156));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60002));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36193));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static long a(String str) throws IllegalArgumentException {
        int i2;
        a aVar;
        int i3;
        int i4;
        int i5;
        Matcher matcher = f936a.matcher(str);
        if (matcher.find()) {
            i5 = b(matcher.group(1));
            i4 = c(matcher.group(2));
            i2 = d(matcher.group(3));
            aVar = e(matcher.group(4));
        } else {
            Matcher matcher2 = f937b.matcher(str);
            if (matcher2.find()) {
                i4 = c(matcher2.group(1));
                i5 = b(matcher2.group(2));
                aVar = e(matcher2.group(3));
                i2 = d(matcher2.group(4));
            } else {
                throw new IllegalArgumentException();
            }
        }
        if (i2 >= 2038) {
            i5 = 1;
            i4 = 0;
            i3 = 2038;
        } else {
            i3 = i2;
        }
        Time time = new Time(m42("⫃䔰\uef4d").intern());
        time.set(aVar.f940c, aVar.f939b, aVar.f938a, i5, i4, i3);
        return time.toMillis(false);
    }

    private static int b(String str) {
        return str.length() == 2 ? ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0') : str.charAt(0) - '0';
    }

    private static int c(String str) {
        int lowerCase = ((Character.toLowerCase(str.charAt(0)) + Character.toLowerCase(str.charAt(1))) + Character.toLowerCase(str.charAt(2))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case 35:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    private static int d(String str) {
        if (str.length() == 2) {
            int charAt = ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
            return charAt >= 70 ? charAt + 1900 : charAt + 2000;
        } else if (str.length() == 3) {
            return ((str.charAt(0) - '0') * 100) + ((str.charAt(1) - '0') * 10) + (str.charAt(2) - '0') + 1900;
        } else {
            if (str.length() == 4) {
                return ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
            }
            return 1970;
        }
    }

    private static a e(String str) {
        int i2;
        int i3;
        int i4;
        int charAt = str.charAt(0) - '0';
        if (str.charAt(1) != ':') {
            i2 = 2;
            charAt = (charAt * 10) + (str.charAt(1) - '0');
        } else {
            i2 = 1;
        }
        int i5 = i2 + 1 + 1 + 1 + 1;
        return new a(charAt, ((str.charAt(i3) - '0') * 10) + (str.charAt(i4) - '0'), ((str.charAt(i5) - '0') * 10) + (str.charAt(i5 + 1) - '0'));
    }

    /* renamed from: ًٌٌٌٌٍٍٍََُّْْْْٟٟٖٕٕٕٖٟ٘ٚٚ٘ٔ٘ٗٗٞ٘ٗٞٝ٘ٓٓ  reason: not valid java name and contains not printable characters */
    private static String m42(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10902));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17764));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61198));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍُُِِِِِِِِّّّْْْْٜٟٖٟٕٖٖٟٕٕٞٓٛٗ٘ٓٔ٘ٛٓ٘  reason: not valid java name and contains not printable characters */
    private static int m43(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1435977657);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
