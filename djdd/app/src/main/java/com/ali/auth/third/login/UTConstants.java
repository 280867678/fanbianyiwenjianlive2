package com.ali.auth.third.login;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class UTConstants {
    public static final String E_COOOPERATION_BIND = "COOPERATION_TB_BIND";
    public static final String E_COOOPERATION_ERROR = "COOPERATION_SYSTEM_ERROR";
    public static final String E_COOOPERATION_LOGIN = "COOPERATION_TB_LOGIN";
    public static final String E_COOOPERATION_TRUST = "COOPERATION_TRUST_LOGIN";
    public static final String E_GENERATE_TAOBAO_SIGN = "GENERATE_TOPAPPLINK_TOKEN";
    public static final String E_SSO_TOKEN_LOGIN = "SSO_TOKEN_LOGIN";
    public static final String E_TOP_TOKEN_LOGIN = "TOP_TOKEN_LOGIN";
    public static final String E_H5_OPERATION_BIND_FAILURE = m256("\uf03d뽰쓱ﾝ\uf03c뼫쓊ﾠ\uf033뼤쓇ﾓ\uf020뼷쓋").intern().toUpperCase();
    public static final String E_H5_LOGIN_SUCCESS = m256("\uf03d뽰쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼶쓛ﾜ\uf036뼠쓝ﾌ").intern().toUpperCase();
    public static final String E_H5_LOGIN_FAILURE = m256("\uf03d뽰쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼣쓏ﾖ\uf039뼰쓜ﾚ").intern().toUpperCase();
    public static final String E_IV_LOGIN_FAILURE = m256("\uf03c뼳쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼣쓏ﾖ\uf039뼰쓜ﾚ").intern().toUpperCase();
    public static final String E_TB_LOGIN_SUCCESS = m256("\uf021뼧쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼶쓛ﾜ\uf036뼠쓝ﾌ").intern().toUpperCase();
    public static final String E_TB_LOGIN_FAILURE = m256("\uf021뼧쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼣쓏ﾖ\uf039뼰쓜ﾚ").intern().toUpperCase();
    public static final String E_AUTO_LOGIN_SUCCESS = m256("\uf034뼰쓚ﾐ\uf00a뼩쓁ﾘ\uf03c뼫쓱ﾌ\uf020뼦쓍ﾚ\uf026뼶").intern().toUpperCase();
    public static final String E_AUTO_LOGIN_FAILURE = m256("\uf034뼰쓚ﾐ\uf00a뼩쓁ﾘ\uf03c뼫쓱ﾙ\uf034뼬쓂ﾊ\uf027뼠").intern().toUpperCase();
    public static final String E_H5_LOGIN_CANCEL = m256("\uf03d뽰쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼦쓏ﾑ\uf036뼠쓂").intern().toUpperCase();
    public static final String E_TB_LOGIN_CANCEL = m256("\uf021뼧쓱ﾓ\uf03a뼢쓇ﾑ\uf00a뼦쓏ﾑ\uf036뼠쓂").intern().toUpperCase();

    /* renamed from: ًًٌٌٍٍََُِّْْْٖٜٖٜٖٖٕٝٔٚٙ٘ٞٛٔٚٙٓٗٙٛٓ٘ٔٞٛ  reason: not valid java name and contains not printable characters */
    private static String m256(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61525));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48965));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50350));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَََُُِّّْٕٖٕٖٖٜٖٜٟ٘ٗٞٛٝٚ٘ٙ٘ٛٔٛٞ٘ٛٝٛ  reason: not valid java name and contains not printable characters */
    private static int m257(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1843210853;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
