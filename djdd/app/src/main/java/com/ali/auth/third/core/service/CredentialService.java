package com.ali.auth.third.core.service;

import com.ali.auth.third.core.model.AccountContract;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.Session;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface CredentialService {
    /* renamed from: ًًٍَََََُُِِِّّٕٖٜٕٜٕٜٕٕٔٛٝٔٓٙٝٞٚٗٗٗٗٙٞٝ  reason: not valid java name and contains not printable characters */
    private static int m138(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1260226779);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَُُُِّّْْْْٕٜٕٜٕٖ٘ٞٔٔٔٚٙٛٛٗ٘ٞٙٔٓٙ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m139(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25123));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 324));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7753));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    Session getSession();

    boolean isSessionValid();

    ResultCode logout();

    void refreshWhenLogin(LoginReturnData loginReturnData);

    void refreshWhenOfflineLogin(AccountContract accountContract);
}
