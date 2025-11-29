package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class AccountContract {

    /* renamed from: a  reason: collision with root package name */
    String f958a;

    /* renamed from: b  reason: collision with root package name */
    String f959b;

    /* renamed from: c  reason: collision with root package name */
    String f960c;

    /* renamed from: d  reason: collision with root package name */
    String f961d;

    /* renamed from: e  reason: collision with root package name */
    String f962e;

    public AccountContract(String str, String str2, String str3, String str4) {
        this.f958a = str3;
        this.f961d = str2;
        this.f959b = str4;
        this.f960c = str;
    }

    /* renamed from: ًٍٍٍُِِِِّّّّّْْٜٖٖٟٖٜٕٚٚٙٙٚٗٝٗٓٔٝٗٛٓٗٝٝ  reason: not valid java name and contains not printable characters */
    private static int m64(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 280607219;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍَُُِِّْْْْٟٟٖٕٖٖٟٜٗ٘ٙٛ٘ٙٔٝٓ٘ٛٗٚٞٔٔ  reason: not valid java name and contains not printable characters */
    private static String m65(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43450));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41445));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30615));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String getHash() {
        return this.f960c;
    }

    public String getHash_key() {
        return this.f962e;
    }

    public String getNick() {
        return this.f959b;
    }

    public String getOpenid() {
        return this.f961d;
    }

    public String getUserid() {
        return this.f958a;
    }

    public void setHash(String str) {
        this.f960c = str;
    }

    public void setHash_key(String str) {
        this.f962e = str;
    }

    public void setNick(String str) {
        this.f959b = str;
    }

    public void setOpenid(String str) {
        this.f961d = str;
    }

    public void setUserid(String str) {
        this.f958a = str;
    }
}
