package com.duoduo.util;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.PrintStream;
import java.util.HashSet;
import java.util.Set;

/* compiled from: EmojiFilter.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4856a = "EmojiFilter";

    /* renamed from: b  reason: collision with root package name */
    private static Set<String> f4857b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private static Set<a> f4858c = new HashSet();

    /* compiled from: EmojiFilter.java */
    /* loaded from: classes.dex */
    private class a {

        /* renamed from: a  reason: collision with root package name */
        int f4859a;

        /* renamed from: b  reason: collision with root package name */
        int f4860b;

        private a() {
        }

        /* renamed from: ًًًٌٌٌََِِّّّّّْْٜٟٟٖٕٟٖٟٜٕٟٗٛ٘ٔٓ٘ٙ٘ٔٚٙٗ  reason: not valid java name and contains not printable characters */
        private static String m3963(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1782));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29174));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42897));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍٍٍُُِْْْْٟٜٕٜٖٜٓٓٝٗٓٞٓ٘ٛٚٓ٘ٛٔٚٙ٘ٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3964(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 244314018;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (aVar.f4859a == this.f4859a && aVar.f4860b == this.f4860b) {
                    return true;
                }
            }
            return super.equals(obj);
        }
    }

    static {
        a(f4857b, 128513, 128591);
        a(f4857b, 9986, 10160);
        a(f4857b, 128640, 128704);
        a(f4857b, 9410);
        a(f4857b, 127344, 127569);
        a(f4857b, 128512, 128566);
        a(f4857b, 128641, 128709);
        a(f4857b, 127757, 128359);
        a(f4857b, 126980);
        a(f4857b, 127183);
        a(f4857b, 127744, 127757);
        a(f4857b, 128507, 128511);
        a(f4857b, 169);
        a(f4857b, 174);
        a(f4857b, 35);
        a(f4857b, 8252);
        a(f4857b, 8265);
        a(f4857b, 8419);
        a(f4857b, 8482);
        a(f4857b, 8505);
        a(f4857b, 8596, 8601);
        a(f4857b, 8617, 8618);
        a(f4857b, 8986, 8987);
        a(f4857b, 9193, 9196);
        a(f4857b, 9200);
        a(f4857b, 9203);
        a(f4857b, 9642, 9643);
        a(f4857b, 9723, 9726);
        a(f4857b, 9728, 9982);
        a(f4857b, 10548, 10549);
        a(f4857b, 11013, 11015);
        a(f4857b, 11035, 11036);
        a(f4857b, 11088);
        a(f4857b, 11093);
        a(f4857b, 12336);
        a(f4857b, 12349);
        a(f4857b, 12951);
        a(f4857b, 12953);
    }

    private static void a(Set<String> set, int i2, int i3) {
        if (set != null && i2 <= i3) {
            while (i2 <= i3) {
                f4857b.add(new String(new int[]{i2}, 0, 1));
                i2++;
            }
        }
    }

    private static boolean a(char c2) {
        return (c2 == 0 || c2 == '\t' || c2 == '\n' || c2 == '\r' || (c2 >= ' ' && c2 <= 55295) || ((c2 >= 57344 && c2 <= 65533) || (c2 >= 0 && c2 <= 65535))) ? false : true;
    }

    public static String b(String str) {
        if (!a(str)) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        PrintStream printStream = System.out;
        printStream.println(m3961("쀭⼠፧ﾋ쀮⼻ጫﾍ쀾⼧፥ﾖ쀥⼮ጫﾓ쀮⼧ጫￂ쁫").intern() + length);
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (!a(charAt)) {
                sb.append(String.valueOf(charAt));
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍَََََُّّْْْٜٕٟٖٕٖٟٟٖٙٗ٘٘ٗٔٗٞٚٔٔٝٗٝٓٓ  reason: not valid java name and contains not printable characters */
    private static String m3961(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49227));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12105));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4875));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍٍٍَََُُُُّّّْْْْْْٟٟٜٟٖٕٟٖٕٗٓٝٗٞٓٛٙٙ  reason: not valid java name and contains not printable characters */
    private static int m3962(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2047145534);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static void a(Set<String> set, int i2) {
        if (set != null) {
            f4857b.add(new String(new int[]{i2}, 0, 1));
        }
    }

    public CharSequence a(CharSequence charSequence) {
        String intern;
        int i2 = 0;
        while (true) {
            int length = charSequence.length();
            intern = m3961("쀎⼤፤ﾕ쀢⼏።ﾓ쀿⼬፹").intern();
            if (i2 >= length) {
                break;
            }
            com.duoduo.util.v0.a.b(intern, Integer.toHexString(charSequence.charAt(i2)));
            i2++;
        }
        com.duoduo.util.v0.a.b(intern, charSequence.toString() + m3961("쁫⼥፮ﾑ쀬⼽፣å쁫").intern() + charSequence.toString().length() + m3961("쁫큒፩ﾆ쀿⼬፸\uffdf쀧⼬፥ﾘ쀿⼡\uec11\uffdf").intern() + charSequence.toString().getBytes().length);
        return f4857b.contains(charSequence.toString()) ? "" : charSequence;
    }

    private static boolean a(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (a(str.charAt(i2))) {
                return true;
            }
        }
        return false;
    }
}
