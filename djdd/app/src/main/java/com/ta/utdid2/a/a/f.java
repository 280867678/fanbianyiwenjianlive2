package com.ta.utdid2.a.a;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class f {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.a.a.f$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًًٌٍٍٍٍََِِْْٜٕٖٕٟٟٕٔٛٚٗٔٚٝٚٙٚٝٓٙٔٙٞٝٝ٘  reason: not valid java name and contains not printable characters */
        private static int m5175(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 741761880;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍٍَََِْْْٟٕٖٟٖٖٖٜٕٕٕٟٗٞٝٔ٘ٚٚ٘ٙٛٚٓٞ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m5176(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39232));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40030));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28963));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static byte[] a(byte[] bArr) {
        a a2;
        if (bArr == null || (a2 = a(m5174("렁\u19cd䯎ﾘ려ᦇ䯄ﾸ렉᧶䮵ﾫ롥ᦍ䯙ﾦ롥᧾䯭ﾗ려ᧇ䯨ﾳ렪\u19dd䮻ﾚ렷\u19cf䯅ﾑ롣᧕䮶ﾵ렕᧳䯊ￇ렘ᦉ䯴ﾋ렑᧼䯡ﾪ렾᧥䮶ﾜ렳ᦌ䯢ﾦ렄\u19cc䯗ﾭ렲᧒䯨ﾾ렻᧭䯉ﾚ렉\u19dd䯷ﾇ롩ᦍ䯏ﾯ렒᧨䯮\uffc8렾᧽䯌ￆ렅᧶䯯\uffc8렩ᦊ䯪ￊ렝᧮䯍ﾒ렅᧥䯍ﾙ롥᧮䯆ﾱ력\u19cd䯑ￊ려᧸䯺ﾐ롧ᧆ䯉ￍ렗ᦏ䯎ﾽ렺᧨䯵ﾆ롦᧖䯂ﾋ렼᧾䯡ﾞ렳᧴䯓ￏ렃ᧈ䯌ﾪ렵᧪䯔ﾇ롥\u19db䯰ﾽ렴ᧆ䯫ﾇ렱ᦈ䯊ﾛ롡᧾䯓ﾋ렩\u19dd䯐ﾛ렔᧘䯪ﾜ렒᧻䯶ﾱ렺᧶䮳ﾒ렼᧥䯅ﾪ렪᧥䯐ﾬ롩\u19db䯮ﾱ롨᧓䯁ﾻ론᧨䯗ﾩ렟᧲䯹ￏ렠᧭䯙ﾝ렂ᦌ䯠ﾆ렣᧐䯮ﾭ레᧰䯌ￎ렷᧗䯲ﾕ렚\u19db䯗ﾜ렩᧻䯊ﾇ렪\u19cf䯍ﾾ렕\u19cc䯹ﾱ롨᧭䯎ﾸ렺\u19cd䯹ﾆ렅ᦈ䯋ﾕ렲᧒䯴ﾖ롦᧦䯍ﾴ").intern())) == null) {
            return null;
        }
        return a(bArr, a2);
    }

    /* renamed from: ًًًًٍٍََُُِّّّّّٜٜٖٟٜٕٕٜٟٖ٘٘ٚ٘ٝٞٓٝٝٞٓٚٝٙ  reason: not valid java name and contains not printable characters */
    private static int m5173(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1181352832;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍَََُُِِِْْٟٜٟٖٕٗٙ٘ٛٗٓٝٞٓٓٗٓٙ٘ٗٙٓٔ  reason: not valid java name and contains not printable characters */
    private static String m5174(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47184));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6591));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19331));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        public int[] f6066d;
        public int x;
        public int y;

        private a() {
            this.f6066d = new int[256];
        }

        /* renamed from: ٌٌٌٍٍٍٍٍٍَُُِِِٟٖٕٖٟٜٜٖٜٟٕٟٓٚٗٔٓٔٞٛ٘ٚٚٙٝ  reason: not valid java name and contains not printable characters */
        private static String m5177(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17989));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16414));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38794));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍَََُُُِِّّْٕٜٖٕٖٕٖٜٝٔٓٚٝ٘ٞ٘ٗٚٙٓٛٓٓ٘  reason: not valid java name and contains not printable characters */
        private static int m5178(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1974073319);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }
    }

    private static a a(String str) {
        if (str == null) {
            return null;
        }
        a aVar = new a(null);
        for (int i2 = 0; i2 < 256; i2++) {
            aVar.f6066d[i2] = i2;
        }
        aVar.x = 0;
        aVar.y = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < 256; i5++) {
            try {
                i4 = ((str.charAt(i3) + aVar.f6066d[i5]) + i4) % 256;
                int i6 = aVar.f6066d[i5];
                aVar.f6066d[i5] = aVar.f6066d[i4];
                aVar.f6066d[i4] = i6;
                i3 = (i3 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    private static byte[] a(byte[] bArr, a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i2 = aVar.x;
        int i3 = aVar.y;
        for (int i4 = 0; i4 < bArr.length; i4++) {
            i2 = (i2 + 1) % 256;
            int[] iArr = aVar.f6066d;
            i3 = (iArr[i2] + i3) % 256;
            int i5 = iArr[i2];
            iArr[i2] = iArr[i3];
            iArr[i3] = i5;
            bArr[i4] = (byte) (iArr[(iArr[i2] + iArr[i3]) % 256] ^ bArr[i4]);
        }
        aVar.x = i2;
        aVar.y = i3;
        return bArr;
    }
}
