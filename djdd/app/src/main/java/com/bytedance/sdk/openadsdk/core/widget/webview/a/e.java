package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.net.Uri;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: UrlUtils.java */
/* loaded from: classes.dex */
public class e {

    /* compiled from: UrlUtils.java */
    /* loaded from: classes.dex */
    public enum a {
        f2867a(m1890("䝫ୀ竢ﾋ䜰୍竮ﾒ䝳").intern()),
        f2868b(m1890("䝫ୀ竢ﾋ䜰\u0b46竩ﾌ").intern()),
        f2869c(m1890("䝾\u0b55竪ﾓ䝶\u0b46竻ﾋ䝶\u0b4a竴\uffd0䝧ଈ竰ﾞ䝩ୄ竩ﾜ䝭ୌ竪ﾋ").intern()),
        f2870d(m1890("䝶ୈ竻ﾘ䝺ଊ窰").intern());
        

        /* renamed from: e  reason: collision with root package name */
        private String f2872e;

        a(String str) {
            this.f2872e = str;
        }

        /* renamed from: ًٍٍَََُُُُِِّّْْٕٟٖٖٓٔٔٙٞٞٙٞٝٓٙٗٛٓٓ٘ٓٞٞ٘  reason: not valid java name and contains not printable characters */
        private static int m1889(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2112737756;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍٍٍٍُُِّّّّْْٟٟٜٟٕٕٕٜٞٙٔٞٛٓٞٚٞٓٙٝٚٛٗٛٝ  reason: not valid java name and contains not printable characters */
        private static String m1890(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18207));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2853));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31386));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public String a() {
            return this.f2872e;
        }
    }

    public static a a(String str) {
        a aVar = a.f2867a;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(m1888("延鄫ꛯﾌ").intern())) {
                        aVar = a.f2868b;
                    } else if (path.endsWith(m1888("延鄢ꛯ").intern())) {
                        aVar = a.f2869c;
                    } else if (path.endsWith(m1888("延鄢ꛬﾘ").intern()) || path.endsWith(m1888("延鄯꛵ﾙ").intern()) || path.endsWith(m1888("延鄸꛲ﾘ").intern()) || path.endsWith(m1888("延鄢ꛬﾚ庿").intern()) || path.endsWith(m1888("延鄿\ua6f9ﾝ庨").intern()) || path.endsWith(m1888("延鄪꛱ﾏ").intern())) {
                        aVar = a.f2870d;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return aVar;
    }

    /* renamed from: ًٌٌٌٍٍٍٍََُِِّْٜٟٕٕٖٜٔٙٝٔٝٙٝٙٚٞٚٛٗٚٝٗٓٗٔ  reason: not valid java name and contains not printable characters */
    private static int m1887(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 783663403;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍُُِِِّّّٕٜٕٕٕٟٜٖٜٕٕٙٚٗٚ٘ٙٞٔٞٚٗٓٗٛٞ  reason: not valid java name and contains not printable characters */
    private static String m1888(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24280));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37192));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42652));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
