package com.ali.auth.third.core.service;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.TreeMap;

/* loaded from: classes.dex */
public interface StorageService {
    /* renamed from: ًًًٌٌٌٌٌٍٍُُِِّْْْْٖٟٜٜٕٓٓٔٓٛٚٔٔٓٗٔٔٚٔٝ٘  reason: not valid java name and contains not printable characters */
    private static String m144(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3056));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45565));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33206));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍٍٍٍَََُِِِِّٜٟٟٕٜٖٟٛٛ٘ٛٓٙٝٓٛ٘ٓٔٙٛٗٗٝٝٔ  reason: not valid java name and contains not printable characters */
    private static int m145(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1145325688;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    String decrypt(String str);

    String encode(String str);

    String getAppKey();

    String getDDpExValue(String str);

    String getUmid();

    String getValue(String str, boolean z);

    void putDDpExValue(String str, String str2);

    void putValue(String str, String str2, boolean z);

    void removeDDpExValue(String str);

    void removeSafeToken(String str);

    void removeValue(String str, boolean z);

    boolean saveSafeToken(String str, String str2);

    void setUmid(String str);

    String signMap(String str, TreeMap<String, String> treeMap);

    String symDecrypt(String str, String str2);

    String symEncrypt(String str, String str2);
}
