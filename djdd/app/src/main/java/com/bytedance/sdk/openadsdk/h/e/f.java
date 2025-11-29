package com.bytedance.sdk.openadsdk.h.e;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* compiled from: VideoRequest.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public int f3254a;

    /* renamed from: b  reason: collision with root package name */
    public String f3255b;

    /* renamed from: c  reason: collision with root package name */
    public long f3256c = -1;

    /* renamed from: d  reason: collision with root package name */
    public long f3257d = -1;

    /* renamed from: e  reason: collision with root package name */
    public Map<String, String> f3258e;

    /* renamed from: ًًٌٍٍُِِِِِِّٕٜٕٟٖٟٕٖٕٝٔٗٗٝ٘ٛٔٞٙٛٔ٘ٙٝٚ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m2207(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1848058479;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍُِِّّّْْْٜٟٕٟٟٖٛٝٛٓٛٞٛ٘ٚٞٝٞ٘ٞٝٔٝٙٚٛ  reason: not valid java name and contains not printable characters */
    private static String m2208(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21419));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55550));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17591));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
