package com.bytedance.sdk.openadsdk.h.f;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.Serializable;

/* compiled from: VideoUrlModel.java */
/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public String f3292a;

    /* renamed from: b  reason: collision with root package name */
    public int f3293b = 204800;

    /* renamed from: c  reason: collision with root package name */
    public String f3294c;

    /* renamed from: ًًٌٌٍََََُِّّْْٕٜٜٕٕٕٖٟٞٔٚٔٝٔٙٛٚٔٝٝٞٚٝٝٗ  reason: not valid java name and contains not printable characters */
    private static String m2229(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38862));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12582));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19965));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍََُُُُِِّّْٕٕٜٜٟٖٞٞٝٔٚٚٓٗٞٞٓٔٔٗٓٚ  reason: not valid java name and contains not printable characters */
    private static int m2230(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 322332198;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public b a(String str) {
        this.f3292a = str;
        return this;
    }

    public b b(String str) {
        this.f3294c = str;
        return this;
    }

    public String toString() {
        return m2229("鞘ㅏ䶙ﾚ鞡ㅳ䶏ﾓ鞃ㅉ䶙ﾚ鞢ㅝ䶈ﾍ鞢ㄛ䷚").intern() + this.f3292a + '\'' + m2229("韢ㄆ䶐ﾞ鞶ㅶ䶏ﾚ鞢ㅉ䶜ﾛ鞝ㅏ䶇ﾚ音").intern() + this.f3293b + m2229("韢ㄆ䶛ﾖ鞢ㅃ䶳ﾞ鞣ㅃ\u4db6ﾚ鞷ㄛ䷚").intern() + this.f3294c + "'}";
    }

    public b a(int i2) {
        if (i2 > 0) {
            this.f3293b = i2;
        }
        return this;
    }
}
