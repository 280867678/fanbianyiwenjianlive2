package com.heytap.mcssdk.o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5385a = "0";

    /* renamed from: b  reason: collision with root package name */
    private static final int f5386b = 21;

    public static String a() {
        return Build.VERSION.RELEASE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String a(Context context) {
        char c2;
        String lowerCase = b(context).toLowerCase();
        switch (lowerCase.hashCode()) {
            case -42227884:
                if (lowerCase.equals(m4406("輐\ud8e0롱ﾑ輒\ud8a8롶ﾚ輇").intern())) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 278980793:
                if (lowerCase.equals(m4406("輐\ud8e0롱ﾑ輒\ud8e5롷ﾝ輚\ud8e4롽").intern())) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 394699659:
                if (lowerCase.equals(m4406("輐\ud8e0롱ﾑ輒\ud8a8롵ﾐ輑\ud8e1롴ﾚ").intern())) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 507293352:
                if (lowerCase.equals(m4406("輐\ud8e0롱ﾑ輒\ud8fd롶ﾖ輐\ud8e7롵").intern())) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 618558396:
                if (lowerCase.equals(m4406("셞蹵촭뀞").intern())) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 618596989:
                if (lowerCase.equals(m4406("셞蹵쇣굗").intern())) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 618663094:
                if (lowerCase.equals(m4406("셞蹵㡌濥").intern())) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 623012218:
                if (lowerCase.equals(m4406("輐\ud8e0롱ﾑ輒\ud8a8롭ﾑ輚\ud8eb롷ﾒ").intern())) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1661280486:
                if (lowerCase.equals(m4406("輐\ud8e0롱ﾑ輒\ud8e6롽ﾋ").intern())) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
                return m4406("輰\ud8e0롱ﾑ輒\ud8a8롕ﾐ輑\ud8e1롴ﾚ").intern();
            case 3:
            case 4:
            case 5:
                return m4406("輰\ud8e0롱ﾑ輒\ud8a8롍ﾑ輚\ud8eb롷ﾒ").intern();
            case 6:
            case 7:
            case '\b':
                return m4406("輰\ud8e0롱ﾑ輒\ud8a8롖ﾚ輇").intern();
            default:
                return m4406("輝\ud8e7롶ﾚ").intern();
        }
    }

    private static boolean a(String str) {
        return TextUtils.isEmpty(str) || m4406("輝\ud8fd롴ﾓ").intern().equals(str);
    }

    public static String b() {
        if (!a(Build.MODEL)) {
            return Build.MODEL.toUpperCase();
        }
        e.g(m4406("輽\ud8e7렸ﾲ輼\ud8cc록ﾳ轝").intern());
        return m4406("轃").intern();
    }

    public static String b(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m4406("較\ud8e0롷ﾑ輖").intern());
            return telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
        } catch (Exception e2) {
            e.a(e2);
            return "";
        }
    }

    public static String c() {
        return SystemProperties.get(m4406("輁\ud8e7렶ﾝ輆\ud8e1롴ﾛ轝\ud8ec롱ﾌ較\ud8e4롹ﾆ轝\ud8e1롼").intern(), "");
    }

    /* renamed from: ًًًًًَََُِّّٕٟٕٜٟٕٚٙٚٚٓٙٚٚ٘ٔٔٛٙ٘ٙٞٚٚٔٞٗٚ  reason: not valid java name and contains not printable characters */
    private static int m4405(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 941227809;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍََََُُِْٟٖٖٟٟٟ٘ٗٝٓ٘ٞ٘ٞٞٔ٘ٓٔٗٗٞٙٗٙ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m4406(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36723));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55432));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47128));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
