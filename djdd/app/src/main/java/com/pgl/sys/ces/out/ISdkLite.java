package com.pgl.sys.ces.out;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public interface ISdkLite {
    public static final int REGION_INTERNEL = 0;
    public static final int REGION_SINGAPOER = 2;
    public static final int REGION_UNSET = 255;
    public static final int REGION_USA_EAST = 3;

    /* renamed from: ٌٍََُِِِّّّّّّّْٜٖٝٙٙٞٛٝٛٗٓٙٙٓٙٗٝٛٓٚٔٚٙٔ  reason: not valid java name and contains not printable characters */
    private static String m4615(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25043));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12959));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56764));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍََََََُِِّْْْْٖٜٞٝٙٓٝٔٞٛٙٚ٘ٝٝٓٙٔٝٚٛ  reason: not valid java name and contains not printable characters */
    private static int m4616(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & REGION_UNSET;
        iArr[2] = (i2 >> 16) & REGION_UNSET;
        iArr[1] = (i2 >> 8) & REGION_UNSET;
        iArr[0] = i2 & REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1190981866;
        }
        return (iArr[0] & REGION_UNSET) | ((iArr[1] & REGION_UNSET) << 8) | ((iArr[2] & REGION_UNSET) << 16) | ((iArr[3] & REGION_UNSET) << 24);
    }

    void SetRegionType(int i2);

    String debugEntry(Context context, int i2);

    String onEvent();

    String pullSg();

    String pullVer(String str);

    void reportNow(String str);

    void setCustomInfo(HashMap<String, Object> hashMap);

    void setEfficientDebug(boolean z);

    void setParams(String str, String str2);
}
