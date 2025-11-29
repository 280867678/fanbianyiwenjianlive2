package com.github.mjdev.libaums.e.i;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collection;
import java.util.Locale;

/* compiled from: ShortNameGenerator.java */
/* loaded from: classes.dex */
class l {
    l() {
    }

    private static boolean a(char c2) {
        if (c2 < '0' || c2 > '9') {
            return (c2 >= 'A' && c2 <= 'Z') || c2 == '$' || c2 == '%' || c2 == '\'' || c2 == '-' || c2 == '_' || c2 == '@' || c2 == '~' || c2 == '`' || c2 == '!' || c2 == '(' || c2 == ')' || c2 == '{' || c2 == '}' || c2 == '^' || c2 == '#' || c2 == '&';
        }
        return true;
    }

    private static boolean a(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!a(str.charAt(i2))) {
                return true;
            }
        }
        return false;
    }

    private static String b(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (a(charAt)) {
                sb.append(charAt);
            } else {
                sb.append(m4287("풫").intern());
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٍٍُُُِّّْْٜٕٜٖٖٕٜٖٔٔٓٞٝٛٞٙٛٗٓٓٛٗٗٝ  reason: not valid java name and contains not printable characters */
    private static String m4287(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54516));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1240));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57545));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍََُُِّّّّْْْْٟٜٜٟٕٟٖٟٞٙٗ٘ٔٞٛٗٙٚٙٓٚ  reason: not valid java name and contains not printable characters */
    private static int m4288(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2129086363);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    static String a(String str, int i2) {
        String hexString = Long.toHexString(Long.parseLong(str, 16) + 1);
        if (hexString.length() > i2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2 - hexString.length(); i3++) {
            sb.append(m4287("퓄").intern());
        }
        return sb.toString() + hexString;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k a(String str, Collection<k> collection) {
        String str2;
        String str3;
        String trim = str.toUpperCase(Locale.ROOT).trim();
        int i2 = 0;
        while (i2 < trim.length() && trim.charAt(i2) == '.') {
            i2++;
        }
        String replace = trim.substring(i2).replace(m4287("퓔").intern(), "");
        int lastIndexOf = replace.lastIndexOf(m4287("퓚").intern());
        if (lastIndexOf == -1) {
            str3 = replace;
            str2 = "";
        } else {
            str3 = replace.substring(0, lastIndexOf);
            str2 = replace.substring(lastIndexOf + 1);
            if (str2.length() > 3) {
                str2 = str2.substring(0, 3);
            }
        }
        if (a(str3)) {
            str3 = b(str3);
        }
        if (a(str2)) {
            str2 = b(str2);
        }
        if (str3.length() == 0) {
            str3 = m4287("풫҇").intern();
        } else if (str3.length() == 1) {
            str3 = str3 + m4287("풫").intern();
        } else if (str3.length() != 2 && str3.length() > 2) {
            str3 = str3.substring(0, 2);
        }
        if (str2.length() == 0) {
            str2 = m4287("퓄Ө\ue0f9").intern();
        } else if (str2.length() == 1) {
            str2 = str2 + m4287("퓄Ө").intern();
        } else if (str2.length() == 2) {
            str2 = str2 + m4287("퓄").intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        String intern = m4287("퓄Ө\ue0f9ￏ").intern();
        sb.append(intern);
        String intern2 = m4287("풊").intern();
        sb.append(intern2);
        sb.append(0);
        k kVar = new k(sb.toString(), str2);
        String str4 = intern;
        int i3 = 0;
        while (a(collection, kVar)) {
            if (a(str4, 4) == null) {
                i3++;
                if (i3 >= 10) {
                    break;
                }
                str4 = intern;
            } else {
                str4 = a(str4, 4);
            }
            kVar = new k(str3 + str4 + intern2 + i3, str2);
        }
        return kVar;
    }

    public static boolean a(Collection<k> collection, k kVar) {
        for (k kVar2 : collection) {
            if (kVar2.b().equalsIgnoreCase(kVar.b())) {
                return true;
            }
        }
        return false;
    }
}
